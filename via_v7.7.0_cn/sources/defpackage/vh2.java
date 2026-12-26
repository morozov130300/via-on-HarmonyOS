package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class vh2 {
    public static Object a(int i, Object obj, i71 i71Var, xh2 xh2Var) {
        Object objApply;
        if (i < 1) {
            return i71Var.apply(obj);
        }
        do {
            objApply = i71Var.apply(obj);
            obj = xh2Var.a(obj, objApply);
            if (obj == null) {
                break;
            }
            i--;
        } while (i >= 1);
        return objApply;
    }
}
