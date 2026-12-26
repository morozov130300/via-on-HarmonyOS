package defpackage;

import java.net.URI;
import java.time.Duration;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class uw0 {
    public static final Pattern h = Pattern.compile("^[\\d]+$");
    public final pw0 a;
    public final b20 b;
    public final mp1 c;
    public final URI d;
    public String f;
    public StringBuffer e = new StringBuffer();
    public String g = "message";

    public uw0(URI uri, pw0 pw0Var, b20 b20Var, mp1 mp1Var) {
        this.a = pw0Var;
        this.d = uri;
        this.b = b20Var;
        this.c = mp1Var;
    }

    public final void a() {
        if (this.e.length() == 0) {
            return;
        }
        String string = this.e.toString();
        if (string.endsWith("\n")) {
            string = string.substring(0, string.length() - 1);
        }
        is1 is1Var = new is1(string, this.f, this.d);
        this.b.b(this.f);
        try {
            this.c.a("Dispatching message: \"{}\", {}", this.g, is1Var);
            this.a.c(this.g, is1Var);
        } catch (Exception e) {
            this.c.d("Message handler threw an exception: " + e.toString());
            this.c.b("Stack trace: {}", new vk1(e));
            this.a.onError(e);
        }
        this.e = new StringBuffer();
        this.g = "message";
    }

    public final boolean b(String str) {
        return h.matcher(str).matches();
    }

    public void c(String str) {
        this.c.b("Parsing line: {}", str);
        if (str.trim().isEmpty()) {
            a();
            return;
        }
        if (str.startsWith(":")) {
            d(str.substring(1).trim());
            return;
        }
        int iIndexOf = str.indexOf(":");
        if (iIndexOf == -1) {
            e(str.trim(), "");
            return;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (!strSubstring2.isEmpty() && strSubstring2.charAt(0) == ' ') {
            strSubstring2 = strSubstring2.replaceFirst(" ", "");
        }
        e(strSubstring, strSubstring2);
    }

    public final void d(String str) {
        try {
            this.a.a(str);
        } catch (Exception e) {
            this.a.onError(e);
        }
    }

    public final void e(String str, String str2) {
        if ("data".equals(str)) {
            StringBuffer stringBuffer = this.e;
            stringBuffer.append(str2);
            stringBuffer.append("\n");
        } else {
            if ("id".equals(str)) {
                this.f = str2;
                return;
            }
            if ("event".equals(str)) {
                this.g = str2;
            } else if ("retry".equals(str) && b(str2)) {
                this.b.a(Duration.ofMillis(Long.parseLong(str2)));
            }
        }
    }
}
