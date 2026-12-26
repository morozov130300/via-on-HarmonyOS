package defpackage;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class v31 extends u82 {
    public static float e(float f) {
        return f < 1.0f ? 1.0f / f : f;
    }

    @Override // defpackage.u82
    public float c(v23 v23Var, v23 v23Var2) {
        int i = v23Var.c;
        if (i <= 0 || v23Var.e <= 0) {
            return 0.0f;
        }
        float fE = (1.0f / e((i * 1.0f) / v23Var2.c)) / e((v23Var.e * 1.0f) / v23Var2.e);
        float fE2 = e(((v23Var.c * 1.0f) / v23Var.e) / ((v23Var2.c * 1.0f) / v23Var2.e));
        return fE * (((1.0f / fE2) / fE2) / fE2);
    }

    @Override // defpackage.u82
    public Rect d(v23 v23Var, v23 v23Var2) {
        return new Rect(0, 0, v23Var2.c, v23Var2.e);
    }
}
