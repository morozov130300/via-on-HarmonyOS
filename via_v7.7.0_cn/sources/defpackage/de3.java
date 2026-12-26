package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class de3 {
    public String a;
    public String[] b;
    public String[] c;

    public de3(String str, String str2, String str3) {
        this(str, str2 == null ? null : new String[]{str2}, str3 != null ? new String[]{str3} : null);
    }

    public String[] a() {
        return this.c;
    }

    public String[] b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public de3(String str) {
        this(str, (String[]) null, (String[]) null);
    }

    public de3(String str, String str2, String[] strArr) {
        this(str, str2 == null ? null : new String[]{str2}, strArr);
    }

    public de3(String str, String[] strArr, String[] strArr2) {
        this.a = str;
        this.b = strArr;
        this.c = strArr2;
    }
}
