package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class st2 {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public st2 f;
    public st2 g;

    public st2() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    public final void a() {
        st2 st2Var = this.g;
        if (st2Var == this) {
            throw new IllegalStateException();
        }
        if (st2Var.e) {
            int i = this.c - this.b;
            if (i > (8192 - st2Var.c) + (st2Var.d ? 0 : st2Var.b)) {
                return;
            }
            f(st2Var, i);
            b();
            tt2.a(this);
        }
    }

    public final st2 b() {
        st2 st2Var = this.f;
        st2 st2Var2 = st2Var != this ? st2Var : null;
        st2 st2Var3 = this.g;
        st2Var3.f = st2Var;
        this.f.g = st2Var3;
        this.f = null;
        this.g = null;
        return st2Var2;
    }

    public final st2 c(st2 st2Var) {
        st2Var.g = this;
        st2Var.f = this.f;
        this.f.g = st2Var;
        this.f = st2Var;
        return st2Var;
    }

    public final st2 d() {
        this.d = true;
        return new st2(this.a, this.b, this.c, true, false);
    }

    public final st2 e(int i) {
        st2 st2VarB;
        if (i <= 0 || i > this.c - this.b) {
            throw new IllegalArgumentException();
        }
        if (i >= 1024) {
            st2VarB = d();
        } else {
            st2VarB = tt2.b();
            System.arraycopy(this.a, this.b, st2VarB.a, 0, i);
        }
        st2VarB.c = st2VarB.b + i;
        this.b += i;
        this.g.c(st2VarB);
        return st2VarB;
    }

    public final void f(st2 st2Var, int i) {
        if (!st2Var.e) {
            throw new IllegalArgumentException();
        }
        int i2 = st2Var.c;
        if (i2 + i > 8192) {
            if (st2Var.d) {
                throw new IllegalArgumentException();
            }
            int i3 = st2Var.b;
            if ((i2 + i) - i3 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = st2Var.a;
            System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
            i2 = st2Var.c - st2Var.b;
            st2Var.c = i2;
            st2Var.b = 0;
        }
        System.arraycopy(this.a, this.b, st2Var.a, i2, i);
        st2Var.c += i;
        this.b += i;
    }

    public st2(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }
}
