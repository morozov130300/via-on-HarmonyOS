package defpackage;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class j20 {
    public static final Charset a;
    public static final String b;
    public static final String c;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        a = charsetForName;
        b = charsetForName.name();
        c = gx.d() ? "https://m.baidu.com/?tn=&from=1022560v" : "https://www.google.com/";
    }
}
