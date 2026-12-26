package defpackage;

import android.content.Context;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class r12 {
    public static String a(Context context, List list, boolean z) {
        String string;
        System.currentTimeMillis();
        File file = new File(context.getFilesDir(), z ? "res.html" : "log.html");
        try {
            FileWriter fileWriter = new FileWriter(file);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
            bufferedWriter.write(to3.f(context.getString(z ? dc2.Bb : dc2.u8)));
            bufferedWriter.write(to3.h(to3.a(context)));
            bufferedWriter.write("<body><div class='frosted-glass' id='gesture-indicator'></div><div id=\"content\">");
            StringBuilder sb = new StringBuilder();
            if (!list.isEmpty()) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    hp1 hp1Var = (hp1) it.next();
                    sb.append(to3.b(hp1Var.c(), hp1Var.b(), hp1Var.d(), simpleDateFormat.format(Long.valueOf(hp1Var.a()))));
                }
                string = z ? context.getString(dc2.tb) : context.getString(dc2.N7, t11.o(context));
            } else if (z) {
                string = context.getString(dc2.L8) + context.getString(dc2.Cb).replace("\n", "<br>");
            } else {
                string = context.getString(dc2.i4);
            }
            bufferedWriter.write(to3.d(string));
            if (!z && !list.isEmpty()) {
                bufferedWriter.write("<div id=\"filter-box\"><select id=\"filter\" onchange=\"filterChange()\"><option value=\"\">All</option><option value=\"js\">JS</option><option value=\"css\">CSS</option><option value=\"ico|png|jpg|gif|jpeg|webp|svg|avif\">Image</option><option value=\"block\">Blocked</option><option value=\"~js|css|ico|png|jpg|gif|jpeg|webp|svg|avif|block\">Other</option></select></div>");
            }
            bufferedWriter.write(sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("function getDomain(n){var e=n.split(\"/\"),t=\"\";return n.indexOf(\"://\")>-0&&e.length>2&&\"\"!=e[2]&&(t=e[2]),t}function boldDomain(){var n,e,t,i=document.getElementsByClassName(\"url\");for(t=i.length-1;t>=0;t--)\"\"!=(e=getDomain(n=i[t].innerHTML))&&(i[t].innerHTML=n.replace(e,\"<b>\"+e+\"</b>\"))}boldDomain();");
            sb2.append(z ? "" : "function filterChange(){var filter=document.getElementById(\"filter\");var filterValue=filter.options[filter.selectedIndex].value;var inverted=filterValue.length>0&&filterValue.charAt(0)==\"~\";if(inverted){filterValue=filterValue.substring(1)}var rules=filterValue.split(\"|\");var es=document.getElementsByClassName(\"box\");var temp;var show;for(var i=0,size=es.length;i<size;i++){temp=es[i].getElementsByClassName(\"title\")[0].innerHTML;show=rules.length<1;for(var j=0,jsize=rules.length;j<jsize;j++){if(temp.indexOf(rules[j])>=0){show=true;break}}es[i].style.display=inverted!=show?\"block\":\"none\"}filter.blur()}");
            bufferedWriter.write(to3.e(sb2.toString()));
            bufferedWriter.write("</div></body></html>");
            bufferedWriter.close();
            fileWriter.close();
        } catch (Exception unused) {
        }
        return "file://" + file.getPath();
    }

    public static String b(Context context, String str, List list) {
        String str2;
        File file = new File(context.getFilesDir(), "images.html");
        try {
            FileWriter fileWriter = new FileWriter(file);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
            bufferedWriter.write("<!DOCTYPE html><html><head>");
            bufferedWriter.write("<meta content=\"text/html; charset=utf-8\" http-equiv=\"Content-Type\"/>");
            bufferedWriter.write("<meta name=\"color-scheme\" content=\"light dark\">");
            bufferedWriter.write("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1, user-scalable=1, minimal-ui\">");
            bufferedWriter.write("<title>" + context.getString(dc2.Aa) + "</title>");
            bufferedWriter.write("<link href=\"https://fastly.jsdelivr.net/npm/viewerjs@1.15.2/dist/viewer.min.css\" rel=\"stylesheet\"><script src=\"https://fastly.jsdelivr.net/npm/viewerjs@1.15.2/dist/viewer.min.js\"></script><style type=\"text/css\">*{padding:0;margin:0}#images img{display:block;margin:auto;text-align:center;max-width:100%}.viewer-backdrop{background-color:rgba(0,0,0,.9)}.viewer-toolbar>ul>li{width:32px;height:32px;padding:4px;box-sizing:border-box}.viewer-download{content:\"Download\";background-color:transparent;background-image:url('data:image/svg+xml,%3Csvg xmlns=\"http://www.w3.org/2000/svg\" viewBox=\"-494 -494 1500 1500\"%3E%3Cpath fill=\"%23fff\" d=\"M288 32c0-17.7-14.3-32-32-32s-32 14.3-32 32l0 242.7-73.4-73.4c-12.5-12.5-32.8-12.5-45.3 0s-12.5 32.8 0 45.3l128 128c12.5 12.5 32.8 12.5 45.3 0l128-128c12.5-12.5 12.5-32.8 0-45.3s-32.8-12.5-45.3 0L288 274.7 288 32zM64 352c-35.3 0-64 28.7-64 64l0 32c0 35.3 28.7 64 64 64l384 0c35.3 0 64-28.7 64-64l0-32c0-35.3-28.7-64-64-64l-101.5 0-45.3 45.3c-25 25-65.5 25-90.5 0L165.5 352 64 352zm368 56a24 24 0 1 1 0 48 24 24 0 1 1 0-48z\"/%3E%3C/svg%3E');background-repeat:no-repeat;background-size:32px;color:transparent;display:block;font-size:0;line-height:0}</style><script></script>");
            bufferedWriter.write("</head>");
            bufferedWriter.write("<body><div><ul id=\"images\">");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                xc1 xc1Var = (xc1) it.next();
                StringBuilder sb = new StringBuilder();
                sb.append("<li><img src=\"");
                sb.append(xc1Var.g());
                sb.append("\"");
                if (xc1Var.e() != null) {
                    str2 = "alt=\"" + xc1Var.e() + "\"";
                } else {
                    str2 = "";
                }
                sb.append(str2);
                sb.append(" /></li>");
                bufferedWriter.write(sb.toString());
            }
            bufferedWriter.write("</ul></div>");
            bufferedWriter.write("<script>var viewer = new Viewer(document.getElementById(\"images\"), {toolbar: {zoomIn: true, zoomOut: true, oneToOne: true, reset: true, prev: true, next: true, rotateLeft: true, download: function () { try {window.via.send('" + str + "', JSON.stringify({action: 'download', url: viewer.image.src, name: viewer.image.alt}))} catch(e) {}},},});</script>");
            bufferedWriter.write("</body></html>");
            bufferedWriter.close();
            fileWriter.close();
        } catch (Exception unused) {
        }
        return "file://" + file.getPath();
    }
}
