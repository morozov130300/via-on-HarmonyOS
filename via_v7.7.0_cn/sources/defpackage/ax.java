package defpackage;

import android.graphics.Rect;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ax extends u82 {
    public static final String b = "ax";

    @Override // defpackage.u82
    public float c(v23 v23Var, v23 v23Var2) {
        if (v23Var.c <= 0 || v23Var.e <= 0) {
            return 0.0f;
        }
        v23 v23VarE = v23Var.e(v23Var2);
        float fPow = (v23VarE.c * 1.0f) / v23Var.c;
        if (fPow > 1.0f) {
            fPow = (float) Math.pow(1.0f / fPow, 1.1d);
        }
        float f = ((v23VarE.c * 1.0f) / v23Var2.c) + ((v23VarE.e * 1.0f) / v23Var2.e);
        return fPow * ((1.0f / f) / f);
    }

    @Override // defpackage.u82
    public Rect d(v23 v23Var, v23 v23Var2) {
        v23 v23VarE = v23Var.e(v23Var2);
        Log.i(b, "Preview: " + v23Var + "; Scaled: " + v23VarE + "; Want: " + v23Var2);
        int i = (v23VarE.c - v23Var2.c) / 2;
        int i2 = (v23VarE.e - v23Var2.e) / 2;
        return new Rect(-i, -i2, v23VarE.c - i, v23VarE.e - i2);
    }
}
