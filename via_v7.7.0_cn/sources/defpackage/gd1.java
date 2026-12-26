package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class gd1 {
    public static final gd1 a = new gd1();

    public final void a(u11 u11Var, zc1 zc1Var, String str, String str2, List list, String str3, String str4, String str5) {
        u11Var.getClass();
        zc1Var.getClass();
        str.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        u11Var.b("");
        u11Var.a(j22.a.a(str3, "<link rel=\"stylesheet\" href=\"" + str + "\">"));
        u11Var.a("<body><div class='frosted-glass' id='gesture-indicator'></div><div id=\"content\">");
        u11Var.a("<div class=\"search_part\">");
        u11Var.a("<a class=\"logo\" href=\"via://bookmarks\" title=\"" + str4 + "\">");
        if (str2 == null || str2.length() == 0) {
            str2 = "<img class=\"smaller\" src=\"data:image/svg+xml;base64,PHN2ZyBmaWxsPSJub25lIiBoZWlnaHQ9IjkwIiB2aWV3Qm94PSIwIDAgMTI0IDkwIiB3aWR0aD0iMTI0IiB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciPjxwYXRoIGQ9Im0yMS43Mzg0IDI2LjY3MzljLjE5MzktMS42MTY1IDEuMzQ4My0yLjk1NDEgMi45MTktMy4zODI1bDExLjM3NTYtMy4xMDI0YzEuMjcyMy0uMzQ3IDIuNTI2Mi42MTA4IDIuNTI2MiAxLjkyOTV2MTcuODgxNWwtMjEuMDU5MiAyMnoiIGZpbGw9IiMwMGE1ZjYiLz48cGF0aCBkPSJtNjcgNy41IDMuNSAyMy0zMS43MTE0IDM3Ljg2NDRjLTEuMDc0OSAxLjI4MzQtMi44MzU0IDEuNzYxOC00LjQxMiAxLjE5ODdsLTE1LjUzNDktNS41NDgyYy0xLjM0ODQtLjQ4MTYtMS43Njg4LTIuMTgyNS0uOC0zLjIzNjd6IiBmaWxsPSIjZmYzZTAwIi8+PHBhdGggZD0ibTY2LjcyMTQgOC4yOTQzYy0uMTExNC0uNjUxMDkuNDI3OS0xLjIyOTM3IDEuMDg1Mi0xLjE2MzY0bDE3LjM5MjEgMS43MzkyMWMuNzkwNS4wNzkwNSAxLjQ1OTMuNjE4NTMgMS43MDM5IDEuMzc0NDNsMjAuOTEwNCA2NC42MzM1Yy4zNjcgMS4xMzI4LS4zMzEgMi4zMzI5LTEuNDk3IDIuNTc0MWwtMjIuNzYxIDQuNzA5MWMtMi4yMTY1LjQ1ODYtNC4zNzE2LTEuMDExNi00Ljc1MzItMy4yNDI2eiIgZmlsbD0iI2ZmYjcwMCIvPjwvc3ZnPg==\" />";
        }
        u11Var.a(str2);
        u11Var.a("</a>");
        u11Var.a("<div class=\"search_bar_wrapper\"><form onsubmit=\"return search()\" class=\"search_bar\" title=\"" + str5 + "\">");
        u11Var.a("<button onclick=\"search()\" id=\"search_submit\" value=\"\" aria-label=\"" + str5 + "\">");
        u11Var.a("<div class=\"search icon\"></div>");
        u11Var.a("</button><span>");
        u11Var.a("<input class=\"search\" onfocus=\"showButton()\" onblur=\"hideButton()\" type=\"text\" value=\"\" autocomplete=\"off\" id=\"search_input\" title=\"" + str5 + "\">");
        u11Var.a("</span></form>");
        u11Var.a("<button type=\"button\" id=\"search_bar_trigger\" aria-label=\"" + str5 + "\"></button></div></div>");
        if (list != null && !list.isEmpty()) {
            u11Var.a("<div id=\"bookmark_part\"><div id=\"box_container\">");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                u11Var.a(c((ad1) it.next(), zc1Var.d(), zc1Var.e()));
            }
            u11Var.a("</div></div>");
        }
        u11Var.a("<script type=\"text/javascript\">function showButton(){document.getElementById(\"search_submit\").style.display=\"block\"}\nfunction hideButton(){\"\"==document.getElementById(\"search_input\").value&&(document.getElementById(\"search_submit\").style.display=\"none\")}\nfunction search(){var a=document.getElementById(\"search_input\");if(\"\"!=a.value){try{location.href='via://search?q='+encodeURIComponent(a.value);}catch(b){}a.value=\"\";document.getElementById(\"search_submit\").style.display=\"none\";document.activeElement.blur()}return!1}\nfunction callNativeSearch(){location.href='via://search'}\nfunction initSearchBarTrigger(){var a=document.getElementById(\"search_bar_trigger\"),f=document.querySelector(\".search_bar\");if(!a||!f||\"none\"==window.getComputedStyle(a).display)return;f.inert=!0;f.setAttribute(\"aria-hidden\",\"true\");for(var e=f.querySelectorAll(\"input,button\"),i=0;i<e.length;i++)e[i].disabled=!0;a.addEventListener(\"click\",callNativeSearch,!1)}\nfunction initGesture(){var e,t,n=document.getElementById(\"content\");function a(a){var c=\"touchend\"===a.type&&t>88.2;if(null!=t){n.style.transition=\"\";n.style.transform=\"\";n.style.opacity=\"\"}e=null;t=null;c&&callNativeSearch()}document.body.addEventListener(\"touchstart\",function(t){a(t);var n=document.scrollingElement||document.documentElement;1===t.touches.length&&n.scrollTop<=0&&document.activeElement!==document.getElementById(\"search_input\")&&(e=t.touches[0])});document.body.addEventListener(\"touchmove\",function(a){if(e){var c=a.touches[0],l=c.screenY-e.screenY;if(null==t){var o=c.screenX-e.screenX;if(!o&&!l)return;Math.abs(o)>=Math.abs(l)&&a.cancelable&&a.preventDefault();if(l<=Math.abs(o)||!a.cancelable){e=null;return}n.style.transition=\"none\"}a.cancelable&&a.preventDefault();t=Math.max(0,Math.min(98,l));n.style.transform=\"translateY(\"+t+\"px)\";n.style.opacity=Math.max(.1,1-t/98)}},{passive:!1});document.body.addEventListener(\"touchend\",a);document.body.addEventListener(\"touchcancel\",a)}initSearchBarTrigger();initGesture();</script>");
        u11Var.a("<script type=\"text/javascript\">var OpenSuggestion=function(){function m(b){function a(c){c=c.target.value;try{window.via.send('',JSON.stringify({action:'requestSuggestions',text:c}))}catch(g){}}b.addEventListener(\"input\",a);b.addEventListener(\"focus\",a);document.addEventListener(\"click\",function(c){b.contains(c.target)||k()},!1)}function n(b){e.innerHTML=\"\";if(b&&0!==b.length){d.style.display=\"block\";f.classList.add(h);for(var a=0;a<b.length;a++){var c=document.createElement(\"tr\"),g=document.createElement(\"td\");g.appendChild(document.createTextNode(b[a].toString()));\nc.onclick=function(){l(this.getElementsByTagName(\"td\")[0].textContent)};c.className=\"sug-item\";c.appendChild(g);e.appendChild(c)}}else k()}function k(){\"none\"!==d.style.display&&(d.style.display=\"none\",f.classList.remove(h))}var f,d,e,l,h;return{bind:function(b,a,c){if(b=document.getElementById(b)){l=c;h=a.formActiveClassName||\"sug-form-active\";for(a=b;a&&\"FORM\"!==a.tagName;)a=a.parentElement;a&&(f=a,d||(d=document.createElement(\"div\"),d.className=\"opSug_wpr\",d.style.display=\"none\",a=document.createElement(\"table\"),\ne=document.createElement(\"tbody\"),e.id=\"sug_tbody\",a.appendChild(e),d.appendChild(a),f.parentNode.insertBefore(d,f.nextSibling)),m(b))}},pushSuggestions:function(b){n(b)}}}();</script>");
        u11Var.a("<script type=\"text/javascript\">function show(str){var searchbox = document.getElementById(\"search_input\"); searchbox.value = str; searchbox.blur(); search();}var params = {\"formActiveClassName\":'search_bar_active' }; OpenSuggestion.bind(\"search_input\",params,show); </script>");
        u11Var.a("</div></body></html>");
        u11Var.close();
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0131  */
    /* JADX WARN: Code duplicated, block: B:61:0x0146  */
    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    /* JADX WARN: Instruction removed from duplicated block: B:57:0x0131, please report this as an issue */
    public final void b(u11 u11Var, zc1 zc1Var) {
        boolean z;
        boolean z2;
        boolean z3;
        Object objValueOf;
        String string;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        u11Var.getClass();
        zc1Var.getClass();
        boolean zV = zc1Var.v();
        boolean zY = zc1Var.y();
        if (zc1Var.c() != null) {
            String strC = zc1Var.c();
            strC.getClass();
            if (strC.length() > 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        String str6 = "#1b1b1b";
        String str7 = !zV ? "#fafafa" : "#1b1b1b";
        String str8 = !zV ? "rgba(255,255,255,0.1)" : "rgba(0,0,0,0.1)";
        StringBuilder sb = new StringBuilder("rgba(");
        sb.append(!zV ? "255, 255, 255" : "0, 0, 0");
        sb.append(", ");
        sb.append(zc1Var.r());
        sb.append(')');
        String string2 = sb.toString();
        String str9 = "rgba(233, 233, 233, " + zc1Var.r() + ')';
        String str10 = "rgba(255, 255, 255, " + zc1Var.n() + ')';
        StringBuilder sb2 = !zV ? new StringBuilder("rgba(255, 255, 255, ") : new StringBuilder("rgba(0, 0, 0, ");
        sb2.append(zc1Var.n());
        sb2.append(')');
        String string3 = sb2.toString();
        String str11 = ((double) zc1Var.n()) < 0.5d ? str7 : "#1b1b1b";
        boolean z4 = !zV && ((double) zc1Var.n()) >= 0.5d;
        String str12 = z4 ? "#1b1b1b" : "#dedede";
        String str13 = z4 ? "inherit" : "#bcbcbc";
        if (zc1Var.u()) {
            z3 = zY;
            str = string3;
            str6 = str11;
            str2 = str12;
            string = str10;
        } else {
            if (zc1Var.u()) {
                z2 = zV;
                z3 = zY;
            } else {
                z2 = zV;
                z3 = zY;
                if (zc1Var.n() < 0.85d) {
                    objValueOf = Double.valueOf(0.85d);
                }
                StringBuilder sb3 = new StringBuilder("rgba(255, 255, 255, ");
                sb3.append(objValueOf);
                boolean z5 = z;
                sb3.append(')');
                string = sb3.toString();
                if (z2 && z5) {
                    str = "rgba(255, 255, 255, " + objValueOf + ')';
                } else {
                    str = "rgba(0, 0, 0, " + objValueOf + ')';
                }
                if (z2 && z5) {
                    str2 = "#1b1b1b";
                } else {
                    str2 = "#dedede";
                }
            }
            objValueOf = Float.valueOf(zc1Var.n());
            StringBuilder sb4 = new StringBuilder("rgba(255, 255, 255, ");
            sb4.append(objValueOf);
            boolean z6 = z;
            sb4.append(')');
            string = sb4.toString();
            if (z2) {
                str = "rgba(0, 0, 0, " + objValueOf + ')';
            } else {
                str = "rgba(0, 0, 0, " + objValueOf + ')';
            }
            if (z2) {
                str2 = "#dedede";
            } else {
                str2 = "#dedede";
            }
        }
        String str14 = z3 ? "#dedede" : str7;
        if (!z3) {
            str7 = "#dedede";
        }
        String str15 = z3 ? "rgba(255,255,255,0.1)" : str8;
        String str16 = z3 ? str8 : "rgba(255,255,255,0.1)";
        String str17 = z3 ? str9 : string2;
        if (!z3) {
            string2 = str9;
        }
        String str18 = z3 ? string3 : str10;
        if (!z3) {
            str10 = string3;
        }
        String str19 = z3 ? str12 : str11;
        if (!z3) {
            str11 = str12;
        }
        String str20 = z3 ? str : string;
        if (z3) {
            str = string;
        }
        String str21 = z3 ? str2 : str6;
        if (z3) {
            str2 = str6;
        }
        String str22 = zc1Var.u() ? "backdrop-filter: blur(10px);" : "";
        u11Var.b("");
        u11Var.a("* { padding:0; margin:0; box-sizing:border-box; user-drag:none; -webkit-user-drag:none; }");
        String str23 = str;
        u11Var.a("html { height:100%; overscroll-behavior-y:none; -webkit-focus-ring-color: transparent; -webkit-tap-highlight-color: " + str15 + "; -webkit-user-select: none; user-select: none; font-family: -apple-system,system-ui,sans-serif; }");
        u11Var.a("body { min-height:100%; max-width:100%; width:600px; margin: auto; text-align: center; }");
        u11Var.a("#gesture-indicator { height:100%; width:100%; max-width:600px; position:absolute; top:0; bottom:0; z-index:0; overflow:hidden; word-break:break-all; }");
        u11Var.a("#content { position: absolute; max-width: 600px; width: 100%; }");
        StringBuilder sb5 = new StringBuilder(".logo { position: relative; display: inline-block; max-width: 100%; vertical-align: middle; -webkit-tap-highlight-color: transparent; color: ");
        sb5.append(str14);
        sb5.append("; font-size: ");
        sb5.append(zc1Var.i());
        sb5.append("px; ");
        sb5.append(zc1Var.w() ? "font-weight: bold;" : "");
        sb5.append(' ');
        sb5.append(zc1Var.x() ? "font-style: italic;" : "");
        sb5.append(" white-space: normal; word-wrap: break-word; text-decoration: none; }");
        u11Var.a(sb5.toString());
        u11Var.a(".logo:active::after { content: ''; position: absolute; top: 0; right: 0; bottom: 0; left: 0; border-radius: 12px; background: currentColor; opacity: 0.12; pointer-events: none; }");
        if (zc1Var.k().length() > 0) {
            StringBuilder sb6 = new StringBuilder("img.smaller {");
            if (zc1Var.m() != 0) {
                str4 = "width: " + zc1Var.m() + "px;";
            } else {
                str4 = "";
            }
            sb6.append(str4);
            sb6.append(' ');
            if (zc1Var.j() != 0) {
                str5 = "height: " + zc1Var.j() + "px;";
            } else {
                str5 = "";
            }
            sb6.append(str5);
            sb6.append(" border-radius: ");
            sb6.append(zc1Var.l());
            sb6.append("px; object-fit: cover; }");
            u11Var.a(sb6.toString());
        } else {
            str10 = str10;
        }
        if (z3) {
            u11Var.a("img.smaller, .overlay, .title { -webkit-filter: brightness(75%); filter: brightness(75%); }");
        }
        u11Var.a("span { display:block; overflow:hidden; padding-left:5px; vertical-align:middle; }");
        u11Var.a(".search_part { display:table; vertical-align:middle; width:90%; max-width:600px; margin:0 auto 20px; padding:0; }");
        u11Var.a(".search.icon { width: 12px; height: 12px; border: solid 2px currentColor; border-radius: 100%; -webkit-transform: rotate(-45deg); transform: rotate(-45deg); text-align: center; margin: auto; }");
        u11Var.a(".search.icon:before { content: ''; position: absolute; top: 10px; left: 3px; height: 5px; width: 2px; background-color: currentColor; }");
        u11Var.a(".search_bar_wrapper { position: relative; display: table; width: 100%; margin: 15px auto 0; }");
        u11Var.a(".search_bar { position: relative; display: table; width: 100%; margin: 0; }");
        u11Var.a("input, button { font-family: inherit; }");
        u11Var.a("#search_input { -webkit-user-select: text; user-select: text; height: 46px; padding: 0 12px; width: 100%; outline: none; border: none; font-size: 15px; background-color: transparent; }");
        u11Var.a("#search_submit { display: none; outline: none; height: 46px; width: 56px; float: right; font-size: 15px; font-weight: bold; border: none; background-color: transparent; padding: 0 10px; }");
        u11Var.a("#search_bar_trigger { position: absolute; inset: 0; z-index: 1; width: 100%; height: 46px; padding: 0; border: 0; border-radius: " + zc1Var.q() + "px; background: transparent; color: inherit; }");
        u11Var.a("#search_bar_trigger:focus-visible { outline: 2px solid currentColor; outline-offset: 2px; }");
        StringBuilder sb7 = new StringBuilder(".search_bar {");
        sb7.append(zc1Var.p() ? "border-bottom" : "border");
        sb7.append(": ");
        sb7.append(zc1Var.s());
        sb7.append("px solid ");
        sb7.append(str17);
        sb7.append("; border-radius: ");
        sb7.append(zc1Var.q());
        sb7.append("px; background: ");
        sb7.append(str18);
        sb7.append("; ");
        sb7.append(str22);
        sb7.append(" }");
        u11Var.a(sb7.toString());
        u11Var.a(".search_bar { color: " + str19 + "; }");
        u11Var.a("#search_input, #search_submit, .search_bar_active .search.icon { color: inherit; }");
        StringBuilder sb8 = new StringBuilder(".search.icon { color: ");
        sb8.append(z3 ? str13 : "inherit");
        sb8.append("; }");
        u11Var.a(sb8.toString());
        String str24 = ".opSug_wpr { background: ";
        u11Var.a(".opSug_wpr { background: " + str20 + "; " + str22 + " border: " + zc1Var.s() + "px solid " + str17 + "; border-radius: 0 0 " + zc1Var.q() + "px " + zc1Var.q() + "px; overflow-y: scroll; line-height: normal; position: absolute; width: 100%; max-width: 600px; margin: -" + zc1Var.s() + "px 0 0; z-index: 9999; }");
        u11Var.a(".opSug_wpr::-webkit-scrollbar {width: 0;}");
        u11Var.a(".opSug_wpr table {background: none; padding: 0px; width: 100%; border-spacing: 0;}");
        u11Var.a(".opSug_wpr tr {padding: 0px; margin: 0px; display: table-row; vertical-align: inherit; border-color: inherit;}");
        u11Var.a(".opSug_wpr tr:hover {color: #FFF; background: #7B90E3;}");
        StringBuilder sb9 = new StringBuilder(".opSug_wpr td { color: ");
        sb9.append(str21);
        sb9.append("; font-size: 14px; padding: 10px 17px; background: none; text-align: left; vertical-align: middle; text-decoration: none; text-indent: 0px;}");
        u11Var.a(sb9.toString());
        StringBuilder sb10 = new StringBuilder(".search_bar_active {border-radius: ");
        sb10.append(zc1Var.q());
        sb10.append("px ");
        sb10.append(zc1Var.q());
        sb10.append("px 0 0; }");
        u11Var.a(sb10.toString());
        u11Var.a(".search_bar_active { color: " + str21 + "; background: " + str20 + "; }");
        u11Var.a("#bookmark_part { text-align: center; max-width:600px; background-color: transparent; margin: 0 auto; padding: 0; border-radius: 0px; }");
        u11Var.a("#box_container { text-align: left; margin: 0 auto; font-size: 0; }");
        u11Var.a(".box { vertical-align: top; margin: 4px 9px 4px; width: " + zc1Var.h() + "px; border: 0; position: relative; display: inline-block; text-align: center; }");
        u11Var.a(".box a { width: 100%; height: 100%; position: absolute; left: 0; top: 0; }");
        u11Var.a(".overlay { position: absolute; left: 0; top: 0; border-radius: " + zc1Var.g() + "px; width: " + zc1Var.h() + "px; height: " + zc1Var.f() + "px; }");
        StringBuilder sb11 = new StringBuilder(".title { border-radius: ");
        sb11.append(zc1Var.g());
        sb11.append("px; color: ");
        sb11.append(zc1Var.d() ? str14 : "#ffffff");
        sb11.append("; width: ");
        sb11.append(zc1Var.h());
        sb11.append("px; line-height: ");
        sb11.append(zc1Var.f());
        sb11.append("px; height: ");
        sb11.append(zc1Var.f());
        sb11.append("px; font-size: 15px; }");
        u11Var.a(sb11.toString());
        u11Var.a(".url { color: " + str14 + "; margin: 2px 0 0; width: " + zc1Var.h() + "px; height: 20px; line-height: 20px; white-space: normal; word-wrap: break-word; overflow: hidden; text-overflow: clip; ms-text-overflow: clip; font-size: 10px; }");
        int iH = zc1Var.h();
        int i = iH + 18;
        int i2 = 540 / i;
        boolean zO = zc1Var.o();
        int i3 = 1;
        if (1 <= i2) {
            while (true) {
                str3 = str24;
                u11Var.a("@media only screen and (min-width: " + ((i3 + (zO ? 1 : 0)) * i) + "px) { #box_container { width: " + (i * i3) + "px } }");
                if (i3 == i2) {
                    break;
                }
                i3++;
                str24 = str3;
            }
        } else {
            str3 = ".opSug_wpr { background: ";
        }
        u11Var.a("@supports (display: grid) {");
        u11Var.a("#bookmark_part { width:90%; padding: 0 12px; }");
        u11Var.a("#box_container { display:grid; grid-template-columns:repeat(auto-fill, " + iH + "px); justify-content:space-between; column-gap:18px; width:auto; }");
        u11Var.a(".box { margin:4px 0; }");
        u11Var.a("}");
        if (zc1Var.o()) {
            u11Var.a("#content { top: 25%; transition: 0.14s; }");
            u11Var.a("@media only screen and (min-height:250px) { #content { top: 62px } }");
            u11Var.a("@media only screen and (min-height:350px) { #content { top: 87px } }");
            u11Var.a("@media only screen and (min-height:450px) { #content { top: 135px } }");
            u11Var.a("@media only screen and (min-height:650px) { #content { top: 195px } }");
            u11Var.a("@media only screen and (min-height:850px) { #content { top: 255px } }");
        } else {
            u11Var.a("#content { top: 18px; transition: opacity .14s; } .search_part { display: none; }");
        }
        if (zc1Var.z()) {
            u11Var.a("html { direction: rtl; } #box_container { text-align: right; } #search_submit { float: left; }");
        }
        u11Var.a(".sort-ghost { opacity: 0.3; }");
        StringBuilder sb12 = new StringBuilder("@media (prefers-color-scheme:");
        sb12.append(z3 ? "light" : "dark");
        sb12.append("){");
        u11Var.a(sb12.toString());
        u11Var.a("html { -webkit-tap-highlight-color: " + str16 + "; }");
        u11Var.a(".logo { color: " + str7 + "; }");
        u11Var.a(".opSug_wpr td { color: " + str11 + "; }");
        StringBuilder sb13 = new StringBuilder(".title { color: ");
        sb13.append(zc1Var.d() ? str7 : "#ffffff");
        sb13.append("; }");
        u11Var.a(sb13.toString());
        u11Var.a(".url { color: " + str7 + "; }");
        StringBuilder sb14 = new StringBuilder(".search_bar { ");
        sb14.append(zc1Var.p() ? "border-bottom" : "border");
        sb14.append(": ");
        sb14.append(zc1Var.s());
        sb14.append("px solid ");
        sb14.append(string2);
        sb14.append("; background: ");
        sb14.append(str10);
        sb14.append("; }");
        u11Var.a(sb14.toString());
        u11Var.a(".search_bar { color: " + str11 + "; }");
        StringBuilder sb15 = new StringBuilder(".search.icon { color: ");
        sb15.append(z3 ? "inherit" : str13);
        sb15.append("; }");
        u11Var.a(sb15.toString());
        if (!z3) {
            u11Var.a("img.smaller, .overlay, .title { -webkit-filter: brightness(75%); filter: brightness(75%); }");
        }
        u11Var.a(str3 + str23 + "; border: " + zc1Var.s() + "px solid " + string2 + "; }");
        StringBuilder sb16 = new StringBuilder(".search_bar_active { color: ");
        String str25 = str2;
        sb16.append(str25);
        sb16.append("; background: ");
        sb16.append(str23);
        sb16.append("; }");
        u11Var.a(sb16.toString());
        u11Var.a(".opSug_wpr td { color: " + str25 + "; }");
        u11Var.a("}");
        if (zc1Var.t()) {
            u11Var.a("#search_bar_trigger { display: none; }");
        }
        String strB = zc1Var.b();
        if (strB != null) {
            u11Var.a(strB);
        }
        u11Var.close();
    }

    public final String c(ad1 ad1Var, boolean z, boolean z2) {
        String str;
        String strE = ad1Var.e();
        String str2 = "";
        if (strE == null) {
            strE = "";
        }
        String strF = ad1Var.f();
        if (strF == null) {
            strF = "";
        }
        String strB = ad1Var.b();
        boolean z3 = true;
        boolean z4 = strB == null || strB.length() == 0 || z;
        String strC = ad1Var.c();
        if (strC != null && strC.length() != 0 && !z2) {
            z3 = false;
        }
        String str3 = "background: url('" + ad1Var.c() + "') no-repeat;background-size: cover;background-position:center center;";
        StringBuilder sb = new StringBuilder("<div class=\"box\"><p class=\"title\" aria-hidden=\"true\" ");
        if (z4) {
            str = "";
        } else {
            str = " style=\"background:" + ad1Var.b() + ";\"";
        }
        sb.append(str);
        sb.append('>');
        String strD = ad1Var.d();
        if (strD == null) {
            strD = "";
        }
        sb.append(strD);
        sb.append("</p><div class=\"overlay\"");
        if (!z3) {
            str2 = " style=\"" + str3 + '\"';
        }
        sb.append(str2);
        sb.append("></div><p class=\"url\" aria-hidden=\"true\">");
        sb.append(strE);
        sb.append("</p><a href=\"");
        sb.append(strF);
        sb.append('\"');
        sb.append(gl1.a.b(ad1Var.a()));
        sb.append(" title=\"");
        sb.append(strE);
        sb.append("\"></a></div>");
        return sb.toString();
    }
}
