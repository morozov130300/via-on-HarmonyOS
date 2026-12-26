package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class nv0 implements ii0 {
    public final char a;

    public nv0(char c) {
        this.a = c;
    }

    @Override // defpackage.ii0
    public int a(ji0 ji0Var, ji0 ji0Var2) {
        if ((ji0Var.c() || ji0Var2.b()) && ji0Var2.a() % 3 != 0 && (ji0Var.a() + ji0Var2.a()) % 3 == 0) {
            return 0;
        }
        return (ji0Var.length() < 2 || ji0Var2.length() < 2) ? 1 : 2;
    }

    @Override // defpackage.ii0
    public void b(fc3 fc3Var, fc3 fc3Var2, int i) {
        qu1 b63Var;
        String strValueOf = String.valueOf(e());
        if (i == 1) {
            b63Var = new mv0(strValueOf);
        } else {
            b63Var = new b63(strValueOf + strValueOf);
        }
        qu1 qu1VarE = fc3Var.e();
        while (qu1VarE != null && qu1VarE != fc3Var2) {
            qu1 qu1VarE2 = qu1VarE.e();
            b63Var.b(qu1VarE);
            qu1VarE = qu1VarE2;
        }
        fc3Var.h(b63Var);
    }

    @Override // defpackage.ii0
    public char c() {
        return this.a;
    }

    @Override // defpackage.ii0
    public int d() {
        return 1;
    }

    @Override // defpackage.ii0
    public char e() {
        return this.a;
    }
}
