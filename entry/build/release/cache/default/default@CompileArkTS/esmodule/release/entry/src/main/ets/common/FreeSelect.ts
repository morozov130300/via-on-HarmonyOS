// v7.5.0 对齐（原版 mark/via/browser/u8.c + FreeSelectController）：
// 自由复制模式——无视页面 user-select:none，在用户点按处选中所在文本块。
// 原版交互：长按点 → caretRangeFromPoint 定位 → 邻近文本块全选 → 强制 user-select:text
// → selectionchange 经 postMessage(action 111) 回传；本工程等价实现：
// 菜单「自由复制」进入模式 → 下一次点按选中所在块 → window.uia 桥(action 121)回传全文
// → 底部面板（FreeSelectPanel，对齐 7.5.0 t.xml：标题 + 可选中文本区 + 文字按钮）。
// 进入自由复制模式：一次性 touchend 捕获，选中点按处所在块级元素的文本并回传
export function freeSelectArmJs(): string {
    return '(function(){' +
        'if(window.__uiaFreeSelect){document.removeEventListener("touchend",window.__uiaFreeSelect,true);}' +
        'function pick(x,y){' +
        'var r=null;' +
        'try{if(document.caretRangeFromPoint){r=document.caretRangeFromPoint(x,y);}' +
        'else if(document.caretPositionFromPoint){var p=document.caretPositionFromPoint(x,y);' +
        'if(p){r=document.createRange();r.setStart(p.offsetNode,p.offset);r.collapse(true);}}}catch(e){}' +
        'if(!r){done();return;}' +
        'var el=r.startContainer.parentElement;if(!el){done();return;}' +
        'var block=el;' +
        'while(block&&block!==document.body&&block!==document.documentElement){' +
        'var d="";try{d=window.getComputedStyle(block).display}catch(e){break;}' +
        'if(d!=="inline"&&d!=="contents")break;' +
        'block=block.parentElement;}' +
        'if(!block||block===document.body||block===document.documentElement){block=el;}' +
        'try{block.style.setProperty("user-select","text","important");' +
        'block.style.setProperty("-webkit-user-select","text","important");' +
        'block.style.setProperty("-webkit-touch-callout","default","important");}catch(e){}' +
        'var text="";' +
        'try{var sel=window.getSelection();sel.removeAllRanges();' +
        'var rng=document.createRange();rng.selectNodeContents(block);sel.addRange(rng);text=String(sel);}catch(e){}' +
        'if(text===""){try{text=block.innerText||block.textContent||""}catch(e){}}' +
        'try{window.uia.postMessage(JSON.stringify({action:121,text:text}))}catch(e){}' +
        'done();}' +
        'function done(){' +
        'if(window.__uiaFreeSelect){document.removeEventListener("touchend",window.__uiaFreeSelect,true);window.__uiaFreeSelect=null;}}' +
        'function onTouch(e){' +
        'var t=e.changedTouches?e.changedTouches[0]:e;' +
        'try{e.preventDefault();e.stopPropagation();}catch(err){}' +
        'pick(t.clientX,t.clientY);}' +
        'window.__uiaFreeSelect=onTouch;' +
        'document.addEventListener("touchend",onTouch,{capture:true,passive:false});' +
        '})();';
}
// 退出自由复制模式（面板关闭/页面切换时调用，若模式仍在待选状态则解除监听）
export function freeSelectCancelJs(): string {
    return '(function(){' +
        'if(window.__uiaFreeSelect){' +
        'document.removeEventListener("touchend",window.__uiaFreeSelect,true);' +
        'window.__uiaFreeSelect=null;}' +
        '})();';
}
