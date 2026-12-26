package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class v64 extends t64 {
    public boolean b;

    public v64(p54 p54Var) {
        super(p54Var);
        this.a.i();
    }

    public abstract boolean j();

    public final void k() {
        if (n()) {
            return;
        }
        xu.a("Not initialized");
    }

    public final void l() {
        if (this.b) {
            xu.a("Can't initialize twice");
        } else {
            if (j()) {
                return;
            }
            this.a.g();
            this.b = true;
        }
    }

    public final void m() {
        if (this.b) {
            xu.a("Can't initialize twice");
            return;
        }
        i();
        this.a.g();
        this.b = true;
    }

    public final boolean n() {
        return this.b;
    }

    public void i() {
    }
}
