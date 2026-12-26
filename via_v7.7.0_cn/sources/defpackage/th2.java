package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class th2 {
    public final float a;
    public final float b;

    public th2(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(th2 th2Var, th2 th2Var2, th2 th2Var3) {
        float f = th2Var2.a;
        float f2 = th2Var2.b;
        return ((th2Var3.a - f) * (th2Var.b - f2)) - ((th2Var3.b - f2) * (th2Var.a - f));
    }

    public static float b(th2 th2Var, th2 th2Var2) {
        return mr1.a(th2Var.a, th2Var.b, th2Var2.a, th2Var2.b);
    }

    public static void e(th2[] th2VarArr) {
        th2 th2Var;
        th2 th2Var2;
        th2 th2Var3;
        float fB = b(th2VarArr[0], th2VarArr[1]);
        float fB2 = b(th2VarArr[1], th2VarArr[2]);
        float fB3 = b(th2VarArr[0], th2VarArr[2]);
        if (fB2 >= fB && fB2 >= fB3) {
            th2Var = th2VarArr[0];
            th2Var2 = th2VarArr[1];
            th2Var3 = th2VarArr[2];
        } else if (fB3 < fB2 || fB3 < fB) {
            th2Var = th2VarArr[2];
            th2Var2 = th2VarArr[0];
            th2Var3 = th2VarArr[1];
        } else {
            th2Var = th2VarArr[1];
            th2Var2 = th2VarArr[0];
            th2Var3 = th2VarArr[2];
        }
        if (a(th2Var2, th2Var, th2Var3) < 0.0f) {
            th2 th2Var4 = th2Var3;
            th2Var3 = th2Var2;
            th2Var2 = th2Var4;
        }
        th2VarArr[0] = th2Var2;
        th2VarArr[1] = th2Var;
        th2VarArr[2] = th2Var3;
    }

    public final float c() {
        return this.a;
    }

    public final float d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof th2) {
            th2 th2Var = (th2) obj;
            if (this.a == th2Var.a && this.b == th2Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.a) * 31) + Float.floatToIntBits(this.b);
    }

    public final String toString() {
        return "(" + this.a + ',' + this.b + ')';
    }
}
