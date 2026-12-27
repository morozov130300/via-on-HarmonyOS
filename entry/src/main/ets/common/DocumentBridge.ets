import { webview } from '@kit.ArkWeb'
import { util } from '@kit.ArkTS'

// 标识跟随文档生命周期，往返缓存恢复时重新注册，不重复安装用户脚本。
export const DOCUMENT_BRIDGE_JS: string = `;(function(){
  if(window.__uiaDocument||!window.uia)return;
  const topFrame=window===window.top;
  const from=location.href;
  const bytes=new Uint32Array(4);
  crypto.getRandomValues(bytes);
  const id=Array.from(bytes).join('-');
  const deliver=window.uia.send.bind(window.uia);
  const call=window.uia.call.bind(window.uia);
  function send(action,fields){
    try{deliver(JSON.stringify(Object.assign({},fields,{action,document:id,top:topFrame,from})))}
    catch(e){}
  }
  Object.defineProperty(window,'__uiaDocument',{value:Object.freeze({id,send})});
  const blobs=new Set();
  const videoIds=new WeakMap();
  function reportVideo(video){
    let target=videoIds.get(video);
    if(!target){target=Array.from(crypto.getRandomValues(new Uint32Array(3))).join('-');videoIds.set(video,target)}
    const rect=video.getBoundingClientRect();
    const area=Math.max(0,Math.min(innerWidth,rect.right)-Math.max(0,rect.left))*
      Math.max(0,Math.min(innerHeight,rect.bottom)-Math.max(0,rect.top));
    const fullscreen=!!(video.ownerDocument.fullscreenElement&&video.ownerDocument.fullscreenElement.contains(video));
    send('videoState',{target,area,duration:video.duration,rate:video.playbackRate,width:video.videoWidth,
      height:video.videoHeight,paused:video.paused,currentTime:video.currentTime,priority:fullscreen?3:(video.paused?1:2),
      active:fullscreen&&area>0,locked:video.__uiaLocked===true});
  }
  function watchVideos(root){
    root.querySelectorAll('video').forEach(video=>{
      if(video.__uiaWatched)return;
      video.__uiaWatched=true;
      ['loadedmetadata','play','pause','ratechange','timeupdate','enterpictureinpicture','leavepictureinpicture'].forEach(name=>
        video.addEventListener(name,()=>reportVideo(video)));
      reportVideo(video);
    });
  }
  function request(action,fields){
    try{return JSON.parse(call(JSON.stringify(Object.assign({},fields,{action,document:id,top:topFrame,from}))))}
    catch(e){return null}
  }
  function register(){
    request('startDocument');
    blobs.forEach(url=>send('blobUrl',{url}));
  }
  register();
  const markerSupported=/^https?:$/.test(location.protocol)&&window.origin!=='null';
  let markerSession='',markerPaused=false,markerPreview=false,markerSelector='';
  let markerCurrent=null,markerSelected=null,markerStyle=null,markerHiddenStyle=null;
  const markerChildren=[];
  function markerApply(selector,hidden){
    if(!document.head)return;
    if(!markerStyle&&!selector)return;
    if(!markerStyle||!markerStyle.isConnected){markerStyle=document.createElement('style');markerStyle.id='__uia_marker__';document.head.appendChild(markerStyle)}
    const text=selector?(selector+(hidden?'{display:none!important;}':'{outline:3px solid red!important;outline-offset:-3px!important;}')):'';
    if(markerStyle.textContent!==text)markerStyle.textContent=text;
  }
  function markerSelectorFor(element,trail){
    if(!element||trail.length>=3)return trail;
    if(element.nodeName==='BODY'){trail.push('body');return trail}
    const elementId=element.getAttribute&&element.getAttribute('id');
    if(elementId&&document.getElementById(elementId)===element){trail.push('#'+CSS.escape(elementId));return trail}
    let best='',count=Infinity;
    for(const name of element.classList){
      const n=document.getElementsByClassName(name).length;
      if(n>0&&n<count){best=name;count=n;if(n===1)break}
    }
    if(best){trail.push('.'+CSS.escape(best));return trail}
    let piece=CSS.escape(element.localName);
    const parent=element.parentElement;
    if(parent){
      let same=[];try{same=Array.from(parent.children).filter(item=>item.localName===element.localName)}catch(e){}
      if(same.length>1){const index=same.indexOf(element);if(index>=0)piece+=':nth-of-type('+(index+1)+')'}
    }
    trail.push(piece);
    return markerSelectorFor(parent,trail);
  }
  function markerUpdate(element){
    if(!element||element.nodeType!==1||!document.documentElement.contains(element))return;
    markerSelected=element;
    markerSelector=markerSelectorFor(element,[]).reverse().join('>');
    markerApply(markerSelector,markerPreview);
    send('selectFilter',{session:markerSession,filter:markerSelector});
  }
  function markerCapture(event){
    markerCurrent=event.target;
    if(!markerSession)return;
    if(!markerPaused&&(event.target!==markerSelected||event.type==='touchstart'||event.type==='touchend'||event.type==='click')){
      if(event.target!==markerSelected)markerChildren.length=0;
      markerUpdate(event.target);
    }
    if(event.cancelable)event.preventDefault();
    event.stopImmediatePropagation();
  }
  function markerClear(){markerPreview=false;markerSelector='';markerSelected=null;markerChildren.length=0;markerApply('',false)}
  function markerHide(){
    if(!markerSelector||!document.head)return;
    if(!markerHiddenStyle){markerHiddenStyle=document.createElement('style');markerHiddenStyle.id='__uia_marker_hidden__';document.head.appendChild(markerHiddenStyle)}
    markerHiddenStyle.textContent+=markerSelector+'{display:none!important;}';
  }
  function markerSetSession(session){
    if(!markerSupported)return;
    if(!!session!==!!markerSession){
      for(const name of ['touchstart','touchend','touchmove','touchcancel','click']){
        if(session)window.addEventListener(name,markerCapture,{capture:true,passive:false});
        else window.removeEventListener(name,markerCapture,true);
      }
    }
    markerSession=session;
    markerPaused=false;
    markerClear();
    if(session)markerUpdate(markerCurrent);
    markerCurrent=null;
  }
  function markerParent(){
    if(!markerSelected||markerSelected===document.body||!markerSelected.parentElement)return;
    markerChildren.push(markerSelected);
    markerUpdate(markerSelected.parentElement);
  }
  function markerChild(){
    if(!markerSelected)return;
    const child=markerChildren.pop();
    if(child&&child.parentElement===markerSelected)markerUpdate(child);
    else{markerChildren.length=0;markerUpdate(markerSelected.firstElementChild)}
  }
  if(markerSupported){
    for(const name of ['touchstart','click'])document.addEventListener(name,markerCapture,{capture:true,passive:true});
    send('markerReady',{});
  }
  window.addEventListener('pagehide',()=>{markerSetSession('');send('frameUnload')});
  window.addEventListener('pageshow',e=>{if(e.persisted){register();if(markerSupported)send('markerReady',{})}});
  window.addEventListener('message',event=>{
    const data=event.data;
    if((event.source===window.top||event.source===window)&&data&&typeof data.viaCommand==='string'&&
      data.viaCommand.indexOf('uia:command:')===0){
      if(typeof data.viaTarget==='string'&&data.viaTarget!==id)return;
      const command=request('takeCommand',{request:data.viaCommand,origin:location.origin});
      if(!command||typeof command.op!=='string')return;
      if(['mark','pauseMark','hide','clear','parent','child','preview'].indexOf(command.op)>=0){
        if(command.op==='mark')markerSetSession(command.value===true?command.request:'');
        else if(!markerSession)return;
        else if(command.op==='pauseMark')markerPaused=command.value===true;
        else if(command.op==='hide')markerHide();
        else if(command.op==='clear')markerClear();
        else if(command.op==='parent')markerParent();
        else if(command.op==='child')markerChild();
        else if(command.op==='preview'){markerPreview=command.value===true;markerApply(markerSelector,markerPreview)}
        return;
      }
      if(['state','toggle','rate','hold','release','seek','lock'].indexOf(command.op)>=0){
        watchVideos(document);
        let video=null;
        document.querySelectorAll('video').forEach(item=>{if(videoIds.get(item)===command.target)video=item});
        if(video){
          const previous=video.__uiaSavedRate;
          try{
            if(command.op==='state'){}
            else if(command.op==='lock'){video.__uiaLocked=command.value===true}
            else if(command.op==='toggle'){if(video.paused)video.play();else video.pause()}
            else if(command.op==='rate'&&Number.isFinite(command.value)&&command.value>0)video.playbackRate=command.value;
            else if(command.op==='hold'){if(previous===undefined)video.__uiaSavedRate=video.playbackRate;video.playbackRate=Number(command.value)||2}
            else if(command.op==='release'&&previous!==undefined){video.playbackRate=previous;delete video.__uiaSavedRate}
            else if(command.op==='seek'&&Number.isFinite(command.value)){video.currentTime=Math.max(0,Math.min(video.duration||Infinity,video.currentTime+command.value))}
          }catch(e){}
          reportVideo(video);
          if(command.request)send('videoState',{request:command.request,target:command.target,paused:video.paused,rate:video.playbackRate,currentTime:video.currentTime});
        }
      }
      window.dispatchEvent(new CustomEvent('uia-command',{detail:command}));
      return;
    }
    if(event.source!==window.top||!data||typeof data.uiaTextRequest!=='string'||!Number.isInteger(data.index))return;
    const reader=document.querySelector('.uia-reader-body');
    const text=(reader||document.body)?.innerText;
    const lines=text?text.split('\\n'):[];
    if(!reader)for(let i=0;i<window.length;i++)try{
      const child=window[i];
      if(!child.__uiaDocument&&child.document.body)lines.push(child.document.body.innerText);
    }catch(e){}
    send('pageText',{request:data.uiaTextRequest,index:data.index,lines});
  });
  watchVideos(document);
  new MutationObserver(()=>watchVideos(document)).observe(document,{childList:true,subtree:true});
  document.addEventListener('fullscreenchange',()=>{
    watchVideos(document);
    document.querySelectorAll('video').forEach(video=>reportVideo(video));
  });
  if(location.protocol!=='http:'&&location.protocol!=='https:')return;
  let pipVideo=null,pipButton=null;
  function scanPip(){
    if(!document.body||!document.pictureInPictureEnabled)return;
    let candidate=null,area=0;
    document.querySelectorAll('video').forEach(video=>{
      if(video.disablePictureInPicture||typeof video.requestPictureInPicture!=='function')return;
      const rect=video.getBoundingClientRect();
      const visible=Math.max(0,Math.min(innerWidth,rect.right)-Math.max(0,rect.left))*
        Math.max(0,Math.min(innerHeight,rect.bottom)-Math.max(0,rect.top));
      if(visible>area&&(!video.paused||!candidate)){candidate=video;area=visible}
    });
    if(!candidate||area===0){if(pipButton)pipButton.style.display='none';pipVideo=null;return}
    pipVideo=candidate;
    if(!pipButton){
      pipButton=document.createElement('button');
      pipButton.type='button';
      pipButton.textContent='画中画';
      pipButton.setAttribute('aria-label','画中画');
      pipButton.style.cssText='position:fixed;z-index:2147483647;padding:6px 10px;border:0;border-radius:4px;background:rgba(0,0,0,.72);color:#fff;font:14px sans-serif;cursor:pointer';
      pipButton.addEventListener('click',async event=>{
        event.preventDefault();event.stopPropagation();
        const video=pipVideo;if(!video)return;
        try{
          if(document.pictureInPictureElement===video)await document.exitPictureInPicture();
          else await video.requestPictureInPicture();
        }catch(error){send('pictureInPictureError',{message:String(error&&error.message||error)})}
      });
      document.body.appendChild(pipButton);
    }
    const rect=candidate.getBoundingClientRect();
    pipButton.style.top=(Math.max(0,rect.top)+8)+'px';
    pipButton.style.left=(Math.min(innerWidth,rect.right)-pipButton.offsetWidth-8)+'px';
    pipButton.style.display='block';
    if(!candidate.__uiaPipEvents){
      candidate.__uiaPipEvents=true;
      candidate.addEventListener('enterpictureinpicture',()=>send('pictureInPicture',{active:true}));
      candidate.addEventListener('leavepictureinpicture',()=>send('pictureInPicture',{active:false}));
    }
  }
  scanPip();
  new MutationObserver(records=>{
    if(records.some(record=>record.target!==pipButton))scanPip();
  }).observe(document,{childList:true,subtree:true,attributes:true,attributeFilter:['style','class','src']});
  window.addEventListener('DOMContentLoaded',scanPip,{once:true});
  window.addEventListener('resize',scanPip);
  window.addEventListener('scroll',scanPip,true);
  const seen=new WeakSet();
  function filename(event){
    if(seen.has(event))return;
    const link=event.target&&event.target.closest&&event.target.closest('a[download]');
    if(!link)return;
    const name=link.getAttribute('download'),url=link.href;
    if(name&&name!=='undefined'&&name!=='null'&&url&&url.length<=1048576){
      seen.add(event);
      send('updateDownloadFilename',{url,name});
    }
  }
  document.addEventListener('click',filename,true);
  const createElement=document.createElement;
  document.createElement=function(...args){
    const el=createElement.apply(this,args);
    if(el.tagName==='A')el.addEventListener('click',filename);
    return el;
  };
  if(URL.createObjectURL&&URL.revokeObjectURL){
    const create=URL.createObjectURL.bind(URL),revoke=URL.revokeObjectURL.bind(URL);
    URL.createObjectURL=function(value){
      const url=create(value);
      if(value instanceof Blob){blobs.add(url);send('blobUrl',{url})}
      return url;
    };
    URL.revokeObjectURL=function(value){
      const result=revoke(value);
      if(blobs.delete(String(value)))send('blobUrl',{url:String(value),remove:true});
      return result;
    };
  }
  function run(runAt){
    let blocked=false;
    try{(0,eval)('0')}catch(error){blocked=true}
    const response=request('getScripts',{url:location.href,stage:runAt,main:topFrame,blocked});
    if(!Array.isArray(response)||!Array.isArray(response[0]))return;
    const failed=[];
    for(let i=0;i<response[0].length;i++){
      try{(0,eval)(response[0][i])}catch(error){failed.push(i)}
    }
    const injected=Array.isArray(response[1])?response[1]:[];
    const injectFailed=[];
    for(let i=0;i<injected.length;i++){
      let node=null;
      try{
        node=document.createElement('script');
        const nonce=document.querySelector('script[nonce]');
        if(nonce)node.nonce=nonce.nonce;
        node.textContent='document.currentScript.__uiaStarted=true;\\n'+injected[i];
        (document.head||document.documentElement).appendChild(node);
      }catch(error){}
      if(!node||!node.__uiaStarted)injectFailed.push(i);
      else node.remove();
    }
    const retry=request('finishUsers',{stage:runAt,failed:injectFailed});
    if(Array.isArray(retry))for(let i=0;i<retry.length;i++){
      try{(0,eval)(retry[i])}catch(error){}
    }
  }
  run(1);
  if(document.readyState==='loading')document.addEventListener('DOMContentLoaded',()=>run(2),{once:true});
  else run(2);
  if(document.readyState==='complete')run(4);
  else window.addEventListener('load',()=>run(4),{once:true});
})();`

// 只在发起请求的文档执行；已卸载或不可访问的子帧不能回退到主页面。
export function inDocument(id: string, code: string, top: boolean): string {
  if (id === '') {
    return code
  }
  const key = JSON.stringify(id)
  if (top) {
    return `if(window.__uiaDocument && window.__uiaDocument.id===${key}){\n${code}\n}`
  }
  return `(function visit(w){
    try{
      if(w.__uiaDocument && w.__uiaDocument.id===${key}){
        w.eval(${JSON.stringify(code)});
        return true;
      }
    }catch(e){}
    for(let i=0;i<w.length;i++){try{if(visit(w[i]))return true}catch(e){}}
    return false;
  })(window)`
}

export class DocumentRegistry {
  private frames: Map<string, string> = new Map<string, string>()
  private stages: Map<string, number> = new Map<string, number>()
  private main: string = ''

  clear(): void {
    this.frames.clear()
    this.stages.clear()
    this.main = ''
  }

  register(id: string, from: string, top: boolean): void {
    if (top && this.main !== id) {
      this.clear()
      this.main = id
    }
    this.frames.set(id, from)
  }

  accepts(id: string, from: string, top: boolean): boolean {
    return this.frames.get(id) === from && (this.main === id) === top
  }

  unload(id: string): void {
    this.frames.delete(id)
    this.stages.delete(id)
    if (id === this.main) {
      this.clear()
    }
  }

  originOf(id: string): string {
    const url = this.frames.get(id) ?? ''
    const scheme = url.indexOf('://')
    if (scheme < 0) {
      return ''
    }
    const path = url.indexOf('/', scheme + 3)
    return path < 0 ? url : url.substring(0, path)
  }

  ids(): string[] {
    return Array.from(this.frames.keys())
  }

  beginStage(id: string, stage: number): boolean {
    const done = this.stages.get(id) ?? 0
    if (!this.frames.has(id) || ![1, 2, 4].includes(stage) || (done & stage) !== 0) {
      return false
    }
    this.stages.set(id, done | stage)
    return true
  }
}

export class DocumentCommandQueue {
  private commands: Map<string, DocumentCommand> = new Map<string, DocumentCommand>()
  private sequence: number = 0

  issue(document: string, origin: string, op: string, value: Object, target: string = '', videoTarget: string = ''): string {
    const request = `uia:command:${Date.now().toString(36)}:${(++this.sequence).toString(36)}:${util.generateRandomUUID(false)}`
    const command = new DocumentCommand(document, origin, target, videoTarget, op, value, Date.now() + 3000)
    this.commands.set(request, command)
    setTimeout((): void => {
      const current = this.commands.get(request)
      if (current === command) {
        this.commands.delete(request)
      }
    }, 3000)
    return request
  }

  take(request: string, document: string, origin: string): string {
    const command = this.commands.get(request)
    if (command === undefined || command.expiresAt < Date.now()) {
      this.commands.delete(request)
      return 'null'
    }
    if ((command.document !== '' && command.document !== document) ||
      (command.target !== '' && command.target !== document) ||
      (command.origin !== '' && command.origin !== origin)) {
      return 'false'
    }
    this.commands.delete(request)
    return JSON.stringify({ request: request, target: command.videoTarget, op: command.op, value: command.value })
  }

  cancel(request: string): void {
    this.commands.delete(request)
  }

  clearDocument(document: string): void {
    const requests: string[] = []
    this.commands.forEach((command: DocumentCommand, request: string): void => {
      if (command.document === document || command.target === document) {
        requests.push(request)
      }
    })
    requests.forEach((request: string): void => {
      this.commands.delete(request)
    })
  }

  clear(): void {
    this.commands.clear()
  }
}

class DocumentCommand {
  document: string
  origin: string
  target: string
  videoTarget: string
  op: string
  value: Object
  expiresAt: number

  constructor(document: string, origin: string, target: string, videoTarget: string, op: string, value: Object, expiresAt: number) {
    this.document = document
    this.origin = origin
    this.target = target
    this.videoTarget = videoTarget
    this.op = op
    this.value = value
    this.expiresAt = expiresAt
  }
}

// 同一标签只保留最新请求。回包可能早于帧总数，超时后按帧遍历顺序提交已有正文。
export class PageTextCollector {
  private request: string = ''
  private expected: number = -1
  private timer: number = -1
  private parts: Map<number, string[]> = new Map<number, string[]>()
  private callback: ((text: string) => void) | null = null

  cancel(): void {
    if (this.timer !== -1) {
      clearTimeout(this.timer)
    }
    this.timer = -1
    this.request = ''
    this.expected = -1
    this.callback = null
    this.parts.clear()
  }

  collect(controller: webview.WebviewController, callback: (text: string) => void): void {
    this.cancel()
    const id = util.generateRandomUUID(false)
    this.request = id
    this.callback = callback
    this.timer = setTimeout((): void => this.finish(id), 2000)
    const js = `(function(){
      const reader=document.querySelector('.uia-reader-body');
      if(!window.__uiaDocument)return 'fallback:'+JSON.stringify(((reader||document.body)?.innerText||'').split('\\n'));
      let count=0;
      function visit(w){
        try{
          w.postMessage({uiaTextRequest:${JSON.stringify(id)},index:count++},'*');
          if(!reader)for(let i=0;i<w.length;i++)visit(w[i]);
        }catch(e){}
      }
      visit(window);
      return count;
    })()`
    try {
      controller.runJavaScript(js).then((result: string) => {
        if (this.request !== id) {
          return
        }
        if (result.startsWith('fallback:')) {
          this.cancel()
          callback(result.substring(9))
          return
        }
        this.expected = Number(result)
        if (!Number.isInteger(this.expected) || this.expected <= this.parts.size) {
          this.finish(id)
        }
      }).catch(() => this.finish(id))
    } catch (error) {
      this.finish(id)
    }
  }

  receive(id: string, index: number, lines: string[]): void {
    if (!id || id !== this.request || !Number.isInteger(index) || index < 0 ||
      (this.expected >= 0 && index >= this.expected) || !Array.isArray(lines)) {
      return
    }
    this.parts.set(index, lines.filter((line: string): boolean => typeof line === 'string'))
    if (this.parts.size === this.expected) {
      this.finish(id)
    }
  }

  private finish(id: string): void {
    if (this.request !== id || this.callback === null) {
      return
    }
    const callback = this.callback
    const lines: string[] = []
    for (const key of Array.from(this.parts.keys()).sort((a: number, b: number): number => a - b)) {
      if (this.expected < 0 || key < this.expected) {
        for (const line of this.parts.get(key) ?? []) {
          lines.push(line)
        }
      }
    }
    this.cancel()
    callback(JSON.stringify(lines))
  }
}
