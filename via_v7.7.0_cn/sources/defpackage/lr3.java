package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class lr3 {
    public static lr3 b = new lr3();
    public p12 a = null;

    public static p12 a(Context context) {
        return b.b(context);
    }

    public final synchronized p12 b(Context context) {
        p12 p12Var;
        try {
            p12Var = this.a;
            if (p12Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                p12Var = new p12(context);
                this.a = p12Var;
            }
        } catch (Throwable th) {
            throw th;
        }
        return p12Var;
    }
}
