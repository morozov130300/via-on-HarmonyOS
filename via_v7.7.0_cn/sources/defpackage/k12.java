package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class k12 implements q92, rh0 {
    public static final rh0.a c = new rh0.a() { // from class: h12
        @Override // rh0.a
        public final void a(q92 q92Var) {
            k12.d(q92Var);
        }
    };
    public static final q92 d = new q92() { // from class: i12
        @Override // defpackage.q92
        public final Object get() {
            return k12.b();
        }
    };
    public rh0.a a;
    public volatile q92 b;

    public k12(rh0.a aVar, q92 q92Var) {
        this.a = aVar;
        this.b = q92Var;
    }

    public static /* synthetic */ Object b() {
        return null;
    }

    public static /* synthetic */ void c(rh0.a aVar, rh0.a aVar2, q92 q92Var) {
        aVar.a(q92Var);
        aVar2.a(q92Var);
    }

    public static k12 e() {
        return new k12(c, d);
    }

    public static k12 f(q92 q92Var) {
        return new k12(null, q92Var);
    }

    @Override // defpackage.rh0
    public void a(final rh0.a aVar) {
        q92 q92Var;
        q92 q92Var2;
        q92 q92Var3 = this.b;
        q92 q92Var4 = d;
        if (q92Var3 != q92Var4) {
            aVar.a(q92Var3);
            return;
        }
        synchronized (this) {
            q92Var = this.b;
            if (q92Var != q92Var4) {
                q92Var2 = q92Var;
            } else {
                final rh0.a aVar2 = this.a;
                this.a = new rh0.a() { // from class: j12
                    @Override // rh0.a
                    public final void a(q92 q92Var5) {
                        k12.c(aVar2, aVar, q92Var5);
                    }
                };
                q92Var2 = null;
            }
        }
        if (q92Var2 != null) {
            aVar.a(q92Var);
        }
    }

    public void g(q92 q92Var) {
        rh0.a aVar;
        if (this.b != d) {
            xu.a("provide() can be called only once.");
            return;
        }
        synchronized (this) {
            aVar = this.a;
            this.a = null;
            this.b = q92Var;
        }
        aVar.a(q92Var);
    }

    @Override // defpackage.q92
    public Object get() {
        return this.b.get();
    }

    public static /* synthetic */ void d(q92 q92Var) {
    }
}
