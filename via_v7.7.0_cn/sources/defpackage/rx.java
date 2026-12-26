package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class rx {
    public final int a;
    public final px b;
    public final String c;
    public final Throwable d;

    public rx(int i, px pxVar, String str, Throwable th) {
        this.a = i;
        this.b = pxVar;
        this.c = str;
        this.d = th;
    }

    public static rx a(int i, Throwable th) {
        return new rx(i, null, null, th);
    }

    public static rx b(px pxVar, String str, Throwable th) {
        return new rx(100, pxVar, str, th);
    }

    public static rx c(Throwable th) {
        return new rx(100, null, null, th);
    }

    public static rx k(px pxVar, String str) {
        return new rx(1, pxVar, str, null);
    }

    public static rx l(px pxVar) {
        return new rx(0, pxVar, null, null);
    }

    public px d() {
        return this.b;
    }

    public String e() {
        return this.c;
    }

    public int f() {
        return this.a;
    }

    public Throwable g() {
        return this.d;
    }

    public boolean h() {
        return (i() || j()) ? false : true;
    }

    public boolean i() {
        return this.a == 1;
    }

    public boolean j() {
        return this.a == 0;
    }

    public String toString() {
        return "ChatStreamResponse{status=" + this.a + ", chatMessage=" + this.b + ", finishReason='" + this.c + "', throwable=" + this.d + '}';
    }
}
