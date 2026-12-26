package defpackage;

import android.content.Context;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class d22 {
    public final qt a;
    public final r82 b;
    public final jb3 c;
    public final String d;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public final Context a;
        public final boolean b;
        public final boolean c;
        public final boolean d;
        public final boolean e;
        public final boolean f;
        public final String g;
        public final String h;
        public final int i;
        public final boolean j;

        public a(Context context, String str, qt qtVar, r82 r82Var) {
            this.a = context.getApplicationContext();
            so3 so3VarF2 = r82Var.f2();
            this.g = sj3.a.f(str);
            this.i = qtVar.G0(str);
            this.j = so3VarF2.B();
            this.b = qtVar.Z0(str);
            this.c = so3VarF2.n();
            this.d = r82Var.t1() && r82Var.e();
            this.e = r82Var.V();
            this.f = qtVar.X0(str);
            this.h = r82Var.V0();
        }
    }

    public d22(qt qtVar, r82 r82Var, jb3 jb3Var, String str) {
        this.a = qtVar;
        this.b = r82Var;
        this.c = jb3Var;
        this.d = str;
    }

    public void a(a aVar, String str, String str2, int i, boolean z, String str3, jb3.a aVar2, jb3.a aVar3) {
        if (i == 1) {
            c(aVar, str, str2, z, str3, aVar2);
        }
        if (p13.a.b(str)) {
            return;
        }
        boolean zA = this.b.f2().A();
        if (zA && z && ((i == 1 || i == 2) && (str2.contains("greasyfork.org") || str2.contains("userscript.zone") || str2.contains("openuserjs.org") || str2.contains("sleazyfork.org")))) {
            aVar2.a(dl3.a.f(this.c.n()));
        }
        this.c.a(str, i, z, zA, aVar3);
    }

    public a b(Context context, String str) {
        return new a(context, str, this.a, this.b);
    }

    public final void c(a aVar, String str, String str2, boolean z, String str3, jb3.a aVar2) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            if (str3 != null) {
                sb.append(g4.a.c(str3));
            }
            sb.append("(function(){var i=\"via-fake-print\";if(!window[i])try{window[i]=!0;var n=window.print;\"function\"==typeof n&&/\\{\\s*\\[native code\\]\\s*\\}/.test(Function.prototype.toString.call(n))&&(window.print=function(){window.via.send(\"__SECRET__\",JSON.stringify({action:'print'}))})}catch(i){}})();".replace("__SECRET__", this.d));
            if (!"music.163.com".equals(str2) && !"taobao.com".equals(str2) && aVar.b) {
                sb.append(dk2.a(aVar.a, 1280));
            } else if (aVar.c) {
                sb.append(dk2.b(aVar.a));
            }
            if (aVar.d) {
                sb.append("(function(){if(!document.getElementById('via_inject_css_night')){var css=document.createElement('style');css.id='via_inject_css_night';css.type='text/css';css.rel=\"stylesheet\";var textNode=document.createTextNode('html{background-color:#000!important}*{color:#999!important;box-shadow:none!important;background-color:transparent!important;border-color:#444!important;border-top-color:#444!important;border-bottom-color:#444!important;border-left-color:#444!important;border-right-color:#444!important}body{background-color:transparent!important}:after,:before{background-color:transparent!important;border-color:#444!important}a,a *{color:#409B9B!important;text-decoration:none!important}.link:hover,.link:hover *,[role=button]:hover *,[role=link]:hover,[role=link]:hover *,[role=menuitem]:hover,[role=menuitem]:hover *,a:hover,a:hover *,a:visited:hover,a:visited:hover *,div[onclick]:hover,span[onclick]:hover{color:#F0F0F0!important}a:visited,a:visited *{color:#607069!important}.selected,.selected *,[href=\"#\"],a.active,a.active *,a.highlight,a.highlight *{color:#DDD!important;font-weight:700!important}[class*=header],[class*=header] td,[class*=headline],[id*=header],[id*=headline],h1,h1 *,h2,h2 *,h3,h3 *,h4,h5,h6,strong{color:#DDD!important}[class*=alert],[class*=error],code,div[onclick],span[onclick]{color:#900!important}::-moz-selection{background-color:#377!important;color:#000!important}::selection{background-color:#377!important;color:#000!important}:focus{outline:0!important}div[role=navigation],div[style=\"display: block;\"]{background-color:rgba(0,0,0,.5)!important}table{background-color:rgba(40,30,30,.6)!important;border-radius:6px!important}table>tbody>tr:nth-child(even),table>tbody>tr>td:nth-child(even){background-color:rgba(0,0,0,.2)!important}#ghostery-purple-bubble,#translator-popup,.hovercard,.menu,.tooltip,.vbmenu_popup,[class*=dropdown],[class*=nav] ul,[class*=popup],[class=title],[id*=Menu],[id*=menu],[id*=nav] ul,a[id*=ghosteryfirefox],a[onclick][style*=display],div[role=dialog],div[role=menu],div[style*=\"position:\"][style*=\"left:\"][style*=visible],div[style*=\"z-index:\"][style*=\"left:\"][style*=visible],div[style*=\"-moz-user-select\"],embed,iframe,label [onclick],nav,nav ul,span[class*=script] div,ul[class*=menu],ul[style*=\"display:\"],ul[style*=\"visibility:\"] ul{background-color:rgba(5,5,5,.9)!important;border-radius:5px;box-shadow:1px 1px 5px #000!important}#footer,#header,footer,header{background-color:rgba(19,19,19,.9)!important;box-shadow:0 0 5px #000!important}body>#dialog,body>.xenOverlay{background-color:rgba(19,19,19,.96)!important;background-clip:padding-box!important;box-shadow:0 0 15px #000,inset 0 0 0 1px rgba(200,200,200,.5),inset 0 0 5px #111!important}[id*=lightbox],[id*=overlay],blockquote{background-color:rgba(35,35,35,.9)!important;border-radius:5px}.Message code,dl,pre{background-color:rgba(5,5,5,.5)!important}.install[onclick],[role=button],a.BigButton,a.TabLink,a.button,a.submit,button,input,select{-moz-appearance:none!important;-webkit-appearance:none!important;transition:border-color .3s!important;background-color:#060606!important;color:#BBB!important;box-shadow:0 0 2px rgba(0,0,0,.9)!important}a[class*=button]:not(:empty),a[href=\"javascript:;\"],a[id*=Button]:not(:empty),a[id*=button]:not(:empty),div[class*=button][onclick]{transition:border-color .3s!important;background-color:#060606!important;color:#BBB!important;border-color:#333!important;box-shadow:0 0 2px rgba(0,0,0,.9)!important}a[class*=button]:not(:empty):hover,a[href=\"javascript:;\"]:hover,a[id*=Button]:not(:empty):hover,a[id*=button]:hover,div[class*=button][onclick]:hover{background-color:#151515!important;color:#FFF!important}a.button *,a.submit *,button *,input *,select *{color:#BBB!important}[role=button]:hover,a.BigButton:hover,a.TabLink:hover,a.button:hover,a.submit:hover,button:hover,input:hover,input[type=button]:hover,select:hover{border-top-color:#555!important;border-bottom-color:#555!important;border-left-color:#555!important;border-right-color:#555!important}input:focus,select:focus{box-shadow:0 0 5px #077!important}input :hover *{color:#F0F0F0!important}button[disabled],button[disabled]:focus,button[disabled]:hover,input[disabled],input[disabled]:focus,input[disabled]:hover,select[disabled],select[disabled]:focus,select[disabled]:hover{opacity:.5!important;border-color:#333!important}input[type=checkbox]{border-radius:1px!important}input[type=radio],input[type=radio]:focus{border-radius:100%!important}input[type=checkbox],input[type=radio]{min-width:12px;min-height:12px}input[type=checkbox]:checked,input[type=radio]:checked{border-color:#077!important;box-shadow:0 0 5px #077!important}select{padding-right:15px!important;background-color:#060606!important;transition:border-color .3s,background-position .3s!important}.Active .TabLink,a.BigButton:active,a.TabLink:active,a.button:active,a.submit:active,a[class*=button]:not(:empty):active,button:active,input[type=button]:active,input[type=submit]:active{background-color:#292929!important;color:#FFF!important}textarea{-moz-appearance:none!important;-webkit-appearance:none!important;background-color:rgba(0,0,0,.3)!important;border-radius:3px!important;box-shadow:inset 0 0 8px #000!important;transition:border-color,background,.3s!important}textarea,textarea *{color:#C8C8C8!important}textarea:focus:hover,textarea:hover{border-color:#333!important}textarea:focus{background-color:rgba(0,0,0,.5)!important;border-color:#222!important}textarea:focus,textarea:focus>*{box-shadow:none!important}optgroup,option{-moz-appearance:none!important;-webkit-appearance:none!important;background-color:0 0!important;color:#666!important}optgroup{background-color:#222!important;color:#DDD!important}option:checked,option:focus,option:not([disabled]):hover{background-color:linear-gradient(#333,#292929)!important;color:#DDD!important}img{opacity:.7!important;transition:opacity .2s}#mpiv-popup,a:hover img,img:hover{opacity:1!important}.read-whole-mask .exp-mask,.se-head-tabcover,.wgt-exp-content .exp-img-mask{background-image:none!important}.s_card{background:0 0!important}');css.appendChild(textNode);(document.head||document.documentElement).appendChild(css);};})();");
            } else if (aVar.e) {
                sb.append(ki1.d(str2));
            }
            sb.append("(function(){var i=\"via-fake-notification\";if(!window[i])try{window[i]=!0;window.Notification=function(i,n){};window.Notification.permission=\"denied\";window.Notification.requestPermission=function(i){\"function\"==typeof i&&i(\"denied\");return Promise.resolve(\"denied\")}}catch(i){}})();");
            if (Build.VERSION.SDK_INT < 28) {
                sb.append(ug1.a.a());
            }
        }
        String str4 = aVar.h;
        if (str4 != null && !str4.isEmpty()) {
            sb.append(g41.a(aVar.a, "/".concat(str4)));
        }
        if (sb.length() > 0) {
            aVar2.a(sb.toString());
        }
        if (aVar.f && sj3.a.u(str)) {
            String strF0 = this.a.F0(str2);
            if (!"challenges.cloudflare.com".equalsIgnoreCase(str2) && !str.contains("/cdn-cgi/")) {
                strF0 = ki1.b(str2) + strF0;
            }
            if (strF0.isEmpty()) {
                return;
            }
            aVar2.a(strF0);
        }
    }
}
