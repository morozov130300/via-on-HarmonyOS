package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class he4 extends ge4 {
    public boolean c;

    public he4(if4 if4Var) {
        super(if4Var);
        this.b.r();
    }

    public final void i() {
        if (k()) {
            return;
        }
        xu.a("Not initialized");
    }

    public final void j() {
        if (this.c) {
            xu.a("Can't initialize twice");
            return;
        }
        l();
        this.b.m();
        this.c = true;
    }

    public final boolean k() {
        return this.c;
    }

    public abstract boolean l();
}
