package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class l34 extends k14 {
    public boolean b;

    public l34(p54 p54Var) {
        super(p54Var);
        this.a.i();
    }

    public final void i() {
        if (m()) {
            return;
        }
        xu.a("Not initialized");
    }

    public final void j() {
        if (this.b) {
            xu.a("Can't initialize twice");
        } else {
            if (n()) {
                return;
            }
            this.a.g();
            this.b = true;
        }
    }

    public final void k() {
        if (this.b) {
            xu.a("Can't initialize twice");
            return;
        }
        l();
        this.a.g();
        this.b = true;
    }

    public final boolean m() {
        return this.b;
    }

    public abstract boolean n();

    public void l() {
    }
}
