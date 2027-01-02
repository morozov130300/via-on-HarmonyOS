import { CrxExtension, RegisteredScript } from './CrxExtension'
import { requireCrx } from './CrxArchive'

// 仅在扩展同步创建的拖拽层上转发单指操作，保留页面原有的滚动、缩放和鼠标输入。
const CRX_DRAG = `
  const adapted=new WeakSet();
  function adapt(node){
    if(node.nodeType!==1||adapted.has(node))return;
    if(node.onmousedown&&node.onmousemove&&node.onmouseup&&!node.ontouchstart&&!node.onpointerdown){
      adapted.add(node);
      node.style.touchAction='none';
      let finger=null;
      function mouse(type,t,button=0){
        node.dispatchEvent(new MouseEvent(type,{bubbles:true,cancelable:true,view:window,
          clientX:t.clientX,clientY:t.clientY,button,buttons:type==='mouseup'?0:1}));
      }
      node.addEventListener('touchstart',e=>{
        if(e.touches.length!==1||finger!==null)return;
        e.preventDefault();
        finger=e.touches[0].identifier;
        mouse('mousedown',e.touches[0]);
      },{passive:false});
      function move(e){
        if(finger===null)return;
        const t=Array.from(e.changedTouches).find(t=>t.identifier===finger);
        if(!t)return;
        if(e.cancelable)e.preventDefault();
        if(e.type==='touchmove')mouse('mousemove',t);
        else{finger=null;mouse('mouseup',t,e.type==='touchcancel'?2:0)}
      }
      for(const type of ['touchmove','touchend','touchcancel'])node.addEventListener(type,move,{passive:false});
      return;
    }
    for(const child of node.children)adapt(child);
  }
  function runContent(fn){
    if(kind!=='content'||!document.documentElement)return fn();
    const changes=new MutationObserver(()=>{});
    changes.observe(document.documentElement,{childList:true,subtree:true});
    try{return fn()}finally{
      const records=changes.takeRecords();
      changes.disconnect();
      for(const record of records)for(const node of record.addedNodes)adapt(node);
    }
  }`

// 在页面脚本之前捕获桥和序列化方法。网页脚本仅在自己的闭包内获得 API，扩展页单独提供全局 API。
const CRX_API = `(function(id,session,base,locale,kind,storageAllowed){
  if(kind==='tab'&&window!==window.top&&location.href.startsWith(base)){
    try{
      if(window.top.location.origin===location.origin&&window.top.browser?.runtime?.id===id){
        window.browser=window.top.browser;
        Object.assign(window.chrome||(window.chrome={}),window.browser);
      }
    }catch(e){}
    return;
  }
  const bridge=window.uia;
  if(!bridge||(kind!=='content'&&(window!==window.top||!location.href.startsWith(base))))return;
  if(kind==='content'&&!/^(https?|file):$/.test(location.protocol))return;
  const send=bridge.call.bind(bridge),encode=JSON.stringify,decode=JSON.parse;
  const random=()=>Array.from(crypto.getRandomValues(new Uint32Array(4))).join('_');
  const port='__crx_'+random(),key=random();
  function call(op,data){
    const result=decode(send('crx:'+encode({__proto__:null,id,session,port,key,op,data,top:window===window.top})));
    if(result===null)throw Error('Extension context unavailable');
    return result;
  }
  function report(e){
    try{call('error',{error:String(e).slice(0,500)})}catch(_){}
  }
  let connected;
  try{connected=call('connect')}catch(e){return}
  if(!connected.manifest)return;
  const manifest=connected.manifest,messages=connected.messages;
  function event(action){
    const listeners=new Set();
    function notify(){
      if(action&&window===window.top)call('listen',{action,listening:listeners.size>0});
    }
    return {addListener(f){if(typeof f==='function'&&!listeners.has(f)){listeners.add(f);if(listeners.size===1)notify()}},
      removeListener(f){if(listeners.delete(f)&&!listeners.size)notify()},
      hasListener:f=>listeners.has(f),hasListeners:()=>listeners.size>0,
      fire(...args){return Array.from(listeners).map(f=>{try{return f(...args)}catch(e){report(e);return undefined}})}};
  }
  const pending=new Map(),onMessage=event('message'),changed=event(),onConnect=event('port'),channels=new Map();
  let sequence=0;
  function result(promise,cb){
    if(typeof cb!=='function')return promise;
    promise.then(v=>cb(v),err=>{
      runtime.lastError={message:String(err)};
      try{cb()}finally{delete runtime.lastError}
    });
  }
  function requestAsync(op,data,cb){
    const request=port+':'+(++sequence);
    return result(new Promise((resolve,reject)=>{
      const timer=setTimeout(()=>{pending.delete(request);reject(Error('Extension request timed out'))},30000);
      let receivers=0;
      pending.set(request,(value,error,ignored)=>{
        if(ignored&&--receivers>0)return;
        clearTimeout(timer);pending.delete(request);
        if(error)reject(Error(error));else resolve(value);
      });
      try{
        if(op==='message'&&data.tab!==-1){
          const raw=encode(data.payload);
          if(raw&&raw.length>262144){
            for(let i=0;i<raw.length;i+=262144)call('part',{request,part:raw.slice(i,i+262144)});
            data={tab:data.tab,parts:true};
          }
        }
        receivers=call(op,{...data,request});
        if(!receivers){
          clearTimeout(timer);pending.delete(request);reject(Error('No receiving end'));
        }
      }catch(e){clearTimeout(timer);pending.delete(request);reject(e)}
    }),cb);
  }
  function message(payload,tab,cb){return requestAsync('message',{payload,tab},cb)}
  function openPort(request,name,sender){
    const channel={name,sender,onDisconnect:event(),onMessage:event(),
      postMessage(payload){
        if(!channels.has(request)||!call('portMessage',{request,payload}))throw Error('Port disconnected');
      },
      disconnect(){
        if(channels.delete(request))call('portClose',{request});
      }};
    channels.set(request,channel);
    return channel;
  }
  function connect(tab,options){
    const request=port+':'+(++sequence),name=String(options?.name||'');
    const channel=openPort(request,name);
    if(!call('portOpen',{tab,name,request})){
      queueMicrotask(()=>{
        if(!channels.delete(request))return;
        runtime.lastError={message:'No receiving end'};
        try{channel.onDisconnect.fire(channel)}finally{delete runtime.lastError}
      });
    }
    return channel;
  }
  ${CRX_DRAG}
  const styles=new Map(),parts=new Map();
  function receive(secret,packet,run){
    if(secret!==key)return false;
    if(packet.type==='part'){
      const text=(parts.get(packet.request)||'')+packet.part;
      if(!packet.last){parts.set(packet.request,text);return}
      parts.delete(packet.request);
      packet=decode(text);
    }
    if(packet.type==='inject'&&kind==='content'){
      const request=packet.request;
      Promise.resolve().then(()=>{
        if(run)return runContent(()=>run(api,api));
        for(const text of packet.styles){
          if(packet.remove){styles.get(text)?.remove();styles.delete(text)}
          else if(!styles.get(text)?.isConnected){
            const style=document.createElement('style');
            style.textContent=text;
            document.documentElement.appendChild(style);
            styles.set(text,style);
          }
        }
      }).then(value=>call('reply',{request,payload:run?[{frameId:0,result:value}]:undefined}))
        .catch(()=>call('reply',{request,error:'Injection failed'}));
      return true;
    }
    if(packet.type==='reply'){pending.get(packet.request)?.(packet.payload,packet.error,packet.ignored);return}
    if(packet.type==='portOpen'){
      if(!onConnect.hasListeners()){call('portClose',{request:packet.request});return}
      onConnect.fire(openPort(packet.request,packet.name,packet.sender));
      return;
    }
    if(packet.type==='portMessage'||packet.type==='portClose'){
      const channel=channels.get(packet.request);
      if(!channel)return;
      if(packet.type==='portMessage')channel.onMessage.fire(packet.payload,channel);
      else{channels.delete(packet.request);channel.onDisconnect.fire(channel)}
      return;
    }
    if(packet.type==='changed'){
      const area=api.storage?.[packet.area];
      if(area){area.onChanged.fire(packet.payload);changed.fire(packet.payload,packet.area)}
      return;
    }
    if(packet.type==='clicked'){api.action.onClicked.fire({id:packet.payload,active:true,windowId:1});return}
    if(packet.type==='alarm'){api.alarms?.onAlarm.fire(packet.payload);return}
    if(packet.type==='tabRemoved'){api.tabs.onRemoved.fire(packet.payload,{windowId:1,isWindowClosing:false});return}
    function ignore(){call('reply',{request:packet.request,ignored:true})}
    if(!onMessage.hasListeners()){ignore();return}
    let done=false;
    function respond(payload){
      if(done)return;
      done=true;
      call('reply',{request:packet.request,payload});
    }
    const replies=runContent(()=>onMessage.fire(packet.payload,packet.sender,respond));
    let async=false;
    for(const r of replies){
      if(r===true)async=true;
      if(r&&typeof r.then==='function'){async=true;r.then(respond,()=>respond())}
    }
    if(!async&&!done)ignore();
  }
  Object.defineProperty(window,port,{value:receive});
  const runtime={id,onMessage,onConnect,getManifest:()=>decode(encode(manifest)),getVersion:()=>manifest.version,
    connect(target,options){
      if(typeof target==='string'&&target!==id)throw Error('External extension unavailable');
      return connect(-1,typeof target==='string'?options:target);
    },
    getURL:path=>new URL(String(path).replace(/^[/]+/,''),base).href,
    sendMessage(...args){
      const cb=typeof args[args.length-1]==='function'?args.pop():undefined;
      if(args.length>1&&args[0]===id)args.shift();
      else if(args.length>1&&typeof args[0]==='string'&&/^[a-p]{32}$/.test(args[0]))
        return result(Promise.reject(Error('External extension unavailable')),cb);
      return message(args[0],-1,cb);
    }};
  const uiLanguage=locale.replace(/_/g,'-'),rtl=/^(ar|fa|he|ur)(-|$)/i.test(uiLanguage);
  const api={runtime,i18n:{
    getUILanguage:()=>uiLanguage,
    detectLanguage:(text,cb)=>result(Promise.resolve().then(async()=>{
      const unknown={isReliable:false,languages:[]};
      if(!text||!window.LanguageDetector||await LanguageDetector.availability()!=='available')return unknown;
      const detector=await LanguageDetector.create();
      try{
        const scores=await detector.detect(String(text));
        return {isReliable:scores[0]?.confidence>=0.7,languages:scores.filter(s=>s.confidence>=0.01)
          .map(s=>({language:s.detectedLanguage,percentage:Math.round(s.confidence*100)}))};
      }finally{detector.destroy()}
    }).catch(()=>({isReliable:false,languages:[]})),cb),
    getAcceptLanguages:cb=>result(Promise.resolve(Array.from(new Set([uiLanguage,...navigator.languages]))),cb),
    getMessage(key,values){
      const name=String(key).toLowerCase();
      if(name==='@@extension_id')return id;
      if(name==='@@ui_locale')return locale;
      if(name==='@@bidi_dir')return rtl?'rtl':'ltr';
      if(name==='@@bidi_reversed_dir')return rtl?'ltr':'rtl';
      if(name==='@@bidi_start_edge')return rtl?'right':'left';
      if(name==='@@bidi_end_edge')return rtl?'left':'right';
      const row=messages[name];if(!row||typeof row.message!=='string')return '';
      const args=Array.isArray(values)?values:[values];
      const defs=row.placeholders||{};
      return row.message.replace(/\\$([a-z0-9_]+)\\$/gi,(_,k)=>{
        const found=Object.keys(defs).find(x=>x.toLowerCase()===k.toLowerCase());
        return found?defs[found].content:'';
      }).replace(/\\$([1-9])/g,(_,n)=>args[Number(n)-1]??'').replace(/\\$\\$/g,'$');
    }
  }};
  if(storageAllowed){
    function access(area,op,keys,cb){
      return result(Promise.resolve().then(()=>{
        const data=area==='managed'?{}:call('read',{area}),all=keys==null;
        if(op==='keys')return Object.keys(data);
        const names=all?Object.keys(data):typeof keys==='string'?[keys]:Array.isArray(keys)?keys:Object.keys(keys);
        const out=Object.create(null),changes=Object.create(null);
        for(const key of names){
          if(typeof key!=='string'||key==='__proto__')continue;
          const present=Object.prototype.hasOwnProperty.call(data,key);
          if(op==='get'||op==='bytes'){
            if(present)out[key]=data[key];
            else if(keys&&typeof keys==='object'&&!Array.isArray(keys))out[key]=keys[key];
          }else{
            const oldValue=present?data[key]:undefined;
            const newValue=op==='set'?keys[key]:undefined;
            if(encode(oldValue)===encode(newValue))continue;
            changes[key]={oldValue,newValue};
            if(op==='set')data[key]=newValue;else delete data[key];
          }
        }
        if(op==='bytes'){
          const encoder=new TextEncoder();
          return Object.keys(out).reduce((n,k)=>n+encoder.encode(k+encode(out[k])).length,0);
        }
        if(op==='get')return out;
        if(area==='managed')throw Error('Managed storage is read-only');
        if(Object.keys(changes).length)call('write',{area,values:data,changes});
      }),cb);
    }
    function storageArea(area){
      return {
        getKeys:cb=>access(area,'keys',null,cb),
        getBytesInUse:(keys,cb)=>typeof keys==='function'?access(area,'bytes',null,keys):access(area,'bytes',keys,cb),
        get:(keys,cb)=>typeof keys==='function'?access(area,'get',null,keys):access(area,'get',keys,cb),
        set:(values,cb)=>access(area,'set',values,cb),remove:(keys,cb)=>access(area,'remove',keys,cb),
        clear:cb=>access(area,'clear',null,cb),onChanged:event()
      };
    }
    api.storage={onChanged:changed,local:storageArea('local'),sync:storageArea('sync'),managed:storageArea('managed')};
    if(kind!=='content')api.storage.session=storageArea('session');
  }
  api.extension={inIncognitoContext:connected.privateMode,
    isAllowedIncognitoAccess:cb=>result(Promise.resolve(connected.privateAllowed),cb),
    isAllowedFileSchemeAccess:cb=>result(Promise.resolve(connected.files),cb)};
  if(kind!=='content'){
    window.addEventListener('unhandledrejection',e=>report(e.reason));
    api.action=api.browserAction={onClicked:event()};
    if(connected.users){
      const read=()=>call('users',{});
      const save=scripts=>{call('users',{scripts})};
      api.userScripts={
        async getScripts(filter){return read().filter(s=>!filter?.ids||filter.ids.includes(s.id))},
        async register(items){
          const scripts=read();
          for(const s of items){
            if(!s.id||scripts.some(x=>x.id===s.id))throw Error('Invalid or duplicate script ID');
            scripts.push(s)
          }
          save(scripts)
        },
        async update(items){
          const scripts=read();
          for(const s of items){
            const i=scripts.findIndex(x=>x.id===s.id);
            if(i<0)throw Error('Unknown script ID');
            scripts[i]={...scripts[i],...s}
          }
          save(scripts)
        },
        async unregister(filter){save(read().filter(s=>filter?.ids&&!filter.ids.includes(s.id)))}
      }
    }
    if(kind==='tab'&&manifest.permissions?.includes('fileSystem.write')&&window.showSaveFilePicker){
      const pick=window.showSaveFilePicker.bind(window);
      window.showSaveFilePicker=async options=>{
        const handle=await pick(options),token=call('saveTarget');
        if(!token||handle.createWriter)return handle;
        // 按 FileEntry 交付写入器。分片确认后再继续，最终回调等待宿主落盘。
        handle.createWriter=ready=>{
          const writer={readyState:0,position:0,length:0,error:null,
            truncate(size){run(async()=>{
              if(size!==0)throw new DOMException('Unsupported length','NotSupportedError');
              writer.position=writer.length=0;
            })},
            write(file){run(async()=>{
              if(!file?.size)throw new DOMException('Empty document','InvalidStateError');
              const step=384*1024;
              for(let offset=0;offset<file.size;offset+=step){
                const part=await new Promise((resolve,reject)=>{
                  const reader=new FileReader();
                  reader.onload=()=>resolve(reader.result.split(',')[1]);
                  reader.onerror=()=>reject(reader.error);
                  reader.readAsDataURL(file.slice(offset,offset+step));
                });
                await requestAsync('writeFile',{token,offset,size:file.size,part});
              }
              writer.position=writer.length=file.size;
            })}
          };
          function run(action){
            if(writer.readyState===1)throw new DOMException('Write pending','InvalidStateError');
            writer.readyState=1;
            action().then(()=>{
              writer.readyState=2;writer.onwrite?.({currentTarget:writer});
            },error=>{
              writer.readyState=2;writer.error=error;writer.onerror?.({currentTarget:writer});
            });
          }
          queueMicrotask(()=>ready(writer));
        };
        return handle;
      };
    }
    if(kind==='tab'&&manifest.mime_types_handler){
      api.mimeHandlerPrivate={
        getStreamInfo:cb=>result(Promise.resolve().then(()=>{
          const stream=call('stream');
          if(!stream)throw Error('No stream for this tab');
          return stream;
        }),cb),
        abortStream:cb=>result(Promise.resolve().then(()=>call('abortStream')),cb)
      };
    }
    if(kind==='tab'&&manifest.permissions?.includes('downloads')){
      const names=event();
      api.downloads={onDeterminingFilename:names,download:(options,cb)=>result(Promise.resolve().then(()=>{
        const url=options.url;
        let name=options.filename||'';
        names.fire({url,filename:name},suggestion=>{if(suggestion?.filename)name=suggestion.filename});
        if(!call('download',{url,name}))throw Error('Download unavailable');
      }),cb)};
    }
    if(kind==='popup'||kind==='tab')window.close=()=>{send('crx:close')};
    if(manifest.permissions?.includes('identity')){
      api.identity={getProfileUserInfo:(options,cb)=>result(Promise.resolve({id:'',email:''}),
        typeof options==='function'?options:cb)};
    }
    runtime.getContexts=(filters={},cb)=>result(Promise.resolve().then(()=>call('contexts').filter(c=>
      (filters.incognito==null||filters.incognito===c.incognito)&&
      ['contextId','contextType','documentUrl','tabId','windowId','frameId'].every(k=>
        filters[k+'s']==null||filters[k+'s'].includes(c[k])))),cb);
    const grants=connected.permissions.filter(p=>['storage','alarms','declarativeNetRequest','activeTab'].includes(p)||
      p==='userScripts'&&connected.users||
      p==='scripting'&&connected.permissions.includes('activeTab'));
    const contains=(query,cb)=>result(Promise.resolve().then(()=>
      (query.origins||[]).every(p=>connected.origins.includes(p))&&
      (query.permissions||[]).every(p=>grants.includes(p))),cb);
    api.permissions={contains,getAll:cb=>result(Promise.resolve({permissions:[...grants],origins:[...connected.origins]}),cb),
      request:contains,remove:(query,cb)=>result(Promise.resolve(false),cb)};
    const current={id:1,type:'normal',incognito:connected.privateMode,focused:true};
    function windowInfo(id,options,cb,all=false){
      return result(Promise.resolve().then(()=>{
        if(![current.id,-2].includes(id)||options?.windowTypes&&!options.windowTypes.includes('normal')){
          if(all)return [];
          throw Error('Unknown window');
        }
        const win={...current};
        if(options?.populate)win.tabs=listTabs();
        return all?[win]:win;
      }),typeof options==='function'?options:cb);
    }
    const getCurrent=(options,cb)=>windowInfo(current.id,options,cb);
    api.windows={WINDOW_ID_CURRENT:-2,WINDOW_ID_NONE:-1,getCurrent,getLastFocused:getCurrent,
      get:(id,options,cb)=>windowInfo(id,options,cb),getAll:(options,cb)=>windowInfo(current.id,options,cb,true)};
    function glob(value,pattern){
      if(typeof value!=='string')return false;
      if(pattern==='<all_urls>')return true;
      const chunks=String(pattern).split('*');
      if(!value.startsWith(chunks[0]))return false;
      if(chunks.length===1)return value===pattern;
      let offset=chunks[0].length;
      for(const text of chunks.slice(1,-1)){
        const at=value.indexOf(text,offset);
        if(at===-1)return false;
        offset=at+text.length;
      }
      const tail=chunks[chunks.length-1];
      return value.length-offset>=tail.length&&value.endsWith(tail);
    }
    function listTabs(){return call('active').concat(call('tabs')).sort((a,b)=>a.index-b.index)}
    api.tabs={TAB_ID_NONE:-1,onRemoved:event(),query:(query={},cb)=>result(Promise.resolve().then(()=>{
        if(query.currentWindow===false||query.lastFocusedWindow===false||
          (query.windowType&&query.windowType!=='normal')||
          (query.windowId!=null&&![current.id,-2].includes(query.windowId)))return [];
        return listTabs().filter(t=>['active','index','status','highlighted','pinned','discarded']
          .every(k=>query[k]==null||t[k]===query[k])&&(query.title==null||glob(t.title,query.title))&&
          (query.url==null||[].concat(query.url).some(pattern=>glob(t.url,pattern))));
      }),cb),
      getCurrent:cb=>result(Promise.resolve().then(()=>kind==='tab'?call('currentTab')||undefined:undefined),cb),
      get:(tab,cb)=>result(Promise.resolve().then(()=>{
        const record=listTabs().find(t=>t.id===tab);
        if(!record)throw Error('Tab unavailable');
        return record;
      }),cb),
      connect:(tab,opts)=>connect(tab,opts),
      create:(options,cb)=>navigate('create',undefined,options,cb),
      update:(tab,options,cb)=>typeof tab==='object'?navigate('update',undefined,tab,options):
        navigate('update',tab,options,cb),
      duplicate:(tab,cb)=>navigate('duplicate',tab,{},cb),
      sendMessage:(tab,data,...args)=>message(data,tab,args[args.length-1]),
      captureVisibleTab(...args){
        const cb=typeof args[args.length-1]==='function'?args.pop():undefined;
        const win=typeof args[0]==='number'?args.shift():current.id,opts=args[0]||{};
        return requestAsync('capture',{win,format:opts.format??'jpeg',quality:opts.quality??92},cb);
      }};
    function navigate(action,tab,options,cb){
      return result(Promise.resolve().then(()=>{
        const opts=options||{};
        if(opts.windowId!=null&&![1,-2].includes(opts.windowId)||opts.pinned||opts.openerTabId!=null||
          opts.index!=null||opts.bypassCache||action==='update'&&opts.active===false)
          throw Error('Unsupported tab options');
        const own='chrome-extension://'+id+'/';
        const url=opts.url?new URL(opts.url.startsWith(own)?opts.url.slice(own.length):opts.url,base).href:undefined;
        return requestAsync('navigate',{action,tab,url,active:opts.active!==false});
      }).then(value=>['create','update','duplicate'].includes(action)?value:undefined),cb);
    }
    for(const [name,action] of [['reload','reload'],['goBack','back'],['goForward','forward']]){
      api.tabs[name]=(...args)=>{
        const cb=typeof args[args.length-1]==='function'?args.pop():undefined;
        const tab=typeof args[0]==='number'?args.shift():undefined;
        return navigate(action,tab,args[0],cb);
      };
    }
    function inject(action,details,cb,legacyCode){
      const target=details?.target;
      if(!target||target.allFrames||target.documentIds||target.frameIds&&
        (target.frameIds.length!==1||target.frameIds[0]!==0)||details.world&&details.world!=='ISOLATED'||
        details.origin&&details.origin!=='AUTHOR')return result(Promise.reject(Error('Unsupported injection target')),cb);
      const func=legacyCode===undefined?details.func&&Function.prototype.toString.call(details.func):
        'function(){'+legacyCode+'\\n}';
      return requestAsync('inject',{tab:target.tabId,action,files:details.files,func,args:details.args,css:details.css},cb);
    }
    if(grants.includes('scripting'))api.scripting={
      executeScript:(details,cb)=>inject('js',details,cb),
      insertCSS:(details,cb)=>inject('css',details,cb),
      removeCSS:(details,cb)=>inject('remove',details,cb)
    };
    if(manifest.manifest_version===2&&grants.includes('activeTab')){
      for(const [method,action] of [['executeScript','js'],['insertCSS','css'],['removeCSS','remove']]){
        api.tabs[method]=function(tab,opts,cb){
          if(typeof tab==='object'){cb=opts;opts=tab;tab=undefined}
          return result(Promise.resolve().then(async()=>{
            const target={tabId:tab??call('active')[0]?.id,allFrames:opts.allFrames,
              frameIds:opts.frameId==null?undefined:[opts.frameId]};
            const input=opts.file?{files:[opts.file]}:action==='js'?{}:{css:opts.code};
            const values=await inject(action,{target,...input},undefined,action==='js'?opts.code:undefined);
            if(values)return values.map(v=>v.result);
          }),cb);
        };
      }
    }
    runtime.onInstalled=event();
    if(kind==='background'){
      document.addEventListener('DOMContentLoaded',()=>{
        const info=call('installed');
        if(info)runtime.onInstalled.fire(info);
      },{once:true});
    }
    api.commands={onCommand:event(),getAll:cb=>result(Promise.resolve().then(()=>
      Object.entries(manifest.commands||{}).map(([name,item])=>{
        const description=(item.description||'').replace(/^__MSG_(.+)__$/,(_,key)=>api.i18n.getMessage(key));
        return {name,description,shortcut:''};
      })),cb)};
    if(grants.includes('alarms')){
      function alarmCall(action,alarm,cb){
        return result(Promise.resolve().then(()=>{
          const value=call('alarm',{action,alarm});
          return action==='create'||(action==='get'&&value===false)?undefined:value;
        }),cb);
      }
      function named(action,name,cb){
        return alarmCall(action,{name:typeof name==='string'?name:''},typeof name==='function'?name:cb);
      }
      api.alarms={onAlarm:event(),create(name,info,cb){
          if(typeof name!=='string'){cb=info;info=name;name=''}
          return alarmCall('create',{...info,name},cb);
        },
        get:(name,cb)=>named('get',name,cb),clear:(name,cb)=>named('clear',name,cb),
        getAll:cb=>alarmCall('getAll',{},cb),clearAll:cb=>alarmCall('clearAll',{},cb)};
    }
    const target=window.chrome||{};
    Object.assign(target,api);
    if(!window.chrome)window.chrome=target;
    window.browser=api;
  }
  return {api,scripts:connected.scripts,report,alive:()=>{try{return call('alive')}catch(e){return false}}};
})`

export function extensionApi(ext: CrxExtension, kind: string): string {
  return CRX_API + '(' + [JSON.stringify(ext.id), JSON.stringify(ext.session), JSON.stringify(ext.origin),
    JSON.stringify(ext.locale), JSON.stringify(kind),
    JSON.stringify(ext.storage)].join(',') + ')'
}

function cssText(ext: CrxExtension, path: string): string {
  const root = path.substring(0, path.lastIndexOf('/') + 1)
  return ext.archive.text(path).replace(/url\(\s*(['"]?)([^'")]+)\1\s*\)/gi,
    (full: string, quote: string, src: string): string => {
      if (/^([a-z]+:|#|\/\/)/i.test(src)) {
        return full
      }
      return 'url("' + ext.origin + (src.startsWith('/') ? src.substring(1) : root + src) + '")'
    })
}

export interface CrxInjection {
  action: string
  files?: string[]
  func?: string
  args?: Object[]
  css?: string
}

// 动态执行只接受扩展自身的包内文件或扩展页传来的函数，不能引用远程脚本。
export function injectionArguments(ext: CrxExtension, data: CrxInjection, request: string): string {
  const js = data.action === 'js'
  requireCrx(js || data.action === 'css' || data.action === 'remove')
  const files = data.files
  const sources: string[] = []
  if (files !== undefined) {
    requireCrx(Array.isArray(files) && files.length > 0 && files.length <= 128 &&
      data.func === undefined && data.css === undefined && data.args === undefined)
    let total = 0
    for (const name of files) {
      const path = name.replace(/^\/+/, '')
      const bytes = ext.archive.files.get(path)
      requireCrx(!!bytes)
      total += bytes?.length ?? 0
      requireCrx(total <= 8 * 1024 * 1024)
      sources.push(js ? ext.archive.text(path) : cssText(ext, path))
    }
  } else if (!js) {
    requireCrx(typeof data.css === 'string')
    sources.push(data.css ?? '')
  }
  const header = '{type:"inject",request:' + JSON.stringify(request)
  if (!js) {
    return header + ',remove:' + (data.action === 'remove') + ',styles:' + JSON.stringify(sources) + '}'
  }
  if (!files) {
    requireCrx(typeof data.func === 'string' && !!data.func && (data.args === undefined || Array.isArray(data.args)))
    sources.push('return (' + data.func + ')(...JSON.parse(' + JSON.stringify(JSON.stringify(data.args ?? [])) + '))')
  }
  return header + '},function(chrome,browser){\n' + sources.join('\n;\n') + '\n}'
}

interface CrxPayload {
  source: string
  styles: string[]
  stage: string
}

interface CrxConnection {
  manifest: Object
  messages: Object
  scripts: CrxPayload[]
  users: boolean
  privateMode: boolean
  privateAllowed: boolean
  files: boolean
  permissions: string[]
  origins: string[]
}

export function crxConnection(ext: CrxExtension, indexes: number[], users: RegisteredScript[], privateMode: boolean): string {
  const scripts = indexes.map((index: number): CrxPayload => {
    const item = ext.scripts[index]
    return {
      source: (item.js ?? []).map((p: string): string => ext.archive.text(p)).join('\n;\n'),
      styles: (item.css ?? []).map((p: string): string => cssText(ext, p)),
      stage: item.run_at ?? 'document_idle'
    }
  })
  for (const item of users) {
    scripts.push({ source: item.js.map((part): string => part.code ?? ext.archive.text(part.file ?? '')).join('\n;\n'),
      styles: [], stage: item.runAt ?? 'document_idle' })
  }
  const data: CrxConnection = { manifest: ext.manifest, messages: ext.messages, scripts: scripts,
    users: ext.userAllowed(), origins: ext.grantedOrigins(), permissions: ext.permissions(), privateMode: privateMode,
    privateAllowed: ext.prefs.privateMode, files: ext.prefs.files }
  return JSON.stringify(data)
}

// 只有宿主核准当前框架后才返回脚本正文。正文单独编译，语法错误只影响所在的脚本组。
export function buildCrxInjection(ext: CrxExtension): string {
  if (!ext.scripts.length && !ext.scripting && !ext.userAllowed()) {
    return ''
  }
  return ';(function(){const ctx=' + extensionApi(ext, 'content') + `;
    if(!ctx)return;
    const compile=Function;
    for(const item of ctx.scripts){
      for(const text of item.styles){
        const style=document.createElement('style');
        style.textContent=text;document.documentElement.appendChild(style);
      }
      if(!item.source)continue;
      const run=()=>{
        if(!ctx.alive())return;
        try{compile('chrome','browser',item.source).call(window,ctx.api,ctx.api)}
        catch(e){ctx.report(e);console.error('CRX',e)}
      };
      if(item.stage==='document_start')run();
      else if(item.stage==='document_end')document.addEventListener('DOMContentLoaded',run,{once:true});
      else document.addEventListener('DOMContentLoaded',()=>{
        if(window.requestIdleCallback)requestIdleCallback(run,{timeout:1000});else setTimeout(run,0);
      },{once:true});
    }
  })();`
}
