package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class wg3 {
    public final String a;
    public final String b;
    public final StackTraceElement[] c;
    public final wg3 d;

    public wg3(Throwable th, o43 o43Var) {
        this.a = th.getLocalizedMessage();
        this.b = th.getClass().getName();
        this.c = o43Var.a(th.getStackTrace());
        Throwable cause = th.getCause();
        this.d = cause != null ? new wg3(cause, o43Var) : null;
    }
}
