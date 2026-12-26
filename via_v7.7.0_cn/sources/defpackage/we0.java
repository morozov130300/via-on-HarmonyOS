package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class we0 implements j10 {
    public static volatile we0 e;
    public rn0 a;
    public pz1 b;
    public x01 c;
    public gu1 d;

    public static we0 f() {
        if (e == null) {
            synchronized (we0.class) {
                try {
                    if (e == null) {
                        e = new we0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e;
    }

    @Override // defpackage.j10
    public rn0 a() {
        if (this.a == null) {
            h();
        }
        return this.a;
    }

    @Override // defpackage.j10
    public x01 b() {
        if (this.c == null) {
            h();
        }
        return this.c;
    }

    @Override // defpackage.j10
    public pz1 c() {
        pz1 wf0Var;
        pz1 pz1Var = this.b;
        if (pz1Var != null) {
            return pz1Var;
        }
        synchronized (we0.class) {
            try {
                wf0Var = this.b;
                if (wf0Var == null) {
                    wf0Var = new wf0(e(), this.a);
                    this.b = wf0Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return wf0Var;
    }

    @Override // defpackage.j10
    public gu1 d() {
        if (this.d == null) {
            h();
        }
        return this.d;
    }

    @Override // defpackage.j10
    public mx0 e() {
        return w70.b().a();
    }

    public void g(Context context) {
        this.a = new ff0(new dn1(context));
        this.c = new pj2(context);
        this.d = new sf0(context);
    }

    public final void h() {
        throw new NullPointerException("You have to call ComponmentHolder::init");
    }
}
