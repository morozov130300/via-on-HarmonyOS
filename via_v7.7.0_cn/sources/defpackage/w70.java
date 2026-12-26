package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class w70 {
    public static volatile w70 b;
    public mx0 a;

    public static w70 b() {
        if (b == null) {
            synchronized (w70.class) {
                try {
                    if (b == null) {
                        b = new w70();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public mx0 a() {
        mx0 hf0Var;
        mx0 mx0Var = this.a;
        if (mx0Var != null) {
            return mx0Var;
        }
        synchronized (we0.class) {
            try {
                hf0Var = this.a;
                if (hf0Var == null) {
                    hf0Var = new hf0();
                    this.a = hf0Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hf0Var;
    }
}
