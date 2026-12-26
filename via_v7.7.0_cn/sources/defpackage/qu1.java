package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class qu1 {
    public qu1 a = null;
    public qu1 b = null;
    public qu1 c = null;
    public qu1 d = null;
    public qu1 e = null;

    public abstract void a(vn3 vn3Var);

    public void b(qu1 qu1Var) {
        qu1Var.l();
        qu1Var.j(this);
        qu1 qu1Var2 = this.c;
        if (qu1Var2 == null) {
            this.b = qu1Var;
            this.c = qu1Var;
        } else {
            qu1Var2.e = qu1Var;
            qu1Var.d = qu1Var2;
            this.c = qu1Var;
        }
    }

    public qu1 c() {
        return this.b;
    }

    public qu1 d() {
        return this.c;
    }

    public qu1 e() {
        return this.e;
    }

    public qu1 f() {
        return this.a;
    }

    public qu1 g() {
        return this.d;
    }

    public void h(qu1 qu1Var) {
        qu1Var.l();
        qu1 qu1Var2 = this.e;
        qu1Var.e = qu1Var2;
        if (qu1Var2 != null) {
            qu1Var2.d = qu1Var;
        }
        qu1Var.d = this;
        this.e = qu1Var;
        qu1 qu1Var3 = this.a;
        qu1Var.a = qu1Var3;
        if (qu1Var.e == null) {
            qu1Var3.c = qu1Var;
        }
    }

    public void i(qu1 qu1Var) {
        qu1Var.l();
        qu1 qu1Var2 = this.d;
        qu1Var.d = qu1Var2;
        if (qu1Var2 != null) {
            qu1Var2.e = qu1Var;
        }
        qu1Var.e = this;
        this.d = qu1Var;
        qu1 qu1Var3 = this.a;
        qu1Var.a = qu1Var3;
        if (qu1Var.d == null) {
            qu1Var3.b = qu1Var;
        }
    }

    public void j(qu1 qu1Var) {
        this.a = qu1Var;
    }

    public String k() {
        return "";
    }

    public void l() {
        qu1 qu1Var = this.d;
        if (qu1Var != null) {
            qu1Var.e = this.e;
        } else {
            qu1 qu1Var2 = this.a;
            if (qu1Var2 != null) {
                qu1Var2.b = this.e;
            }
        }
        qu1 qu1Var3 = this.e;
        if (qu1Var3 != null) {
            qu1Var3.d = qu1Var;
        } else {
            qu1 qu1Var4 = this.a;
            if (qu1Var4 != null) {
                qu1Var4.c = qu1Var;
            }
        }
        this.a = null;
        this.e = null;
        this.d = null;
    }

    public String toString() {
        return getClass().getSimpleName() + "{" + k() + "}";
    }
}
