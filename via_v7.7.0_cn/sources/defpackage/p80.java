package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class p80 implements m80 {
    public static final cu1 c = new b();
    public final rh0 a;
    public final AtomicReference b = new AtomicReference(null);

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b implements cu1 {
        public b() {
        }

        @Override // defpackage.cu1
        public File a() {
            return null;
        }

        @Override // defpackage.cu1
        public File b() {
            return null;
        }

        @Override // defpackage.cu1
        public File c() {
            return null;
        }

        @Override // defpackage.cu1
        public s80.a d() {
            return null;
        }

        @Override // defpackage.cu1
        public File e() {
            return null;
        }

        @Override // defpackage.cu1
        public File f() {
            return null;
        }

        @Override // defpackage.cu1
        public File g() {
            return null;
        }
    }

    public p80(rh0 rh0Var) {
        this.a = rh0Var;
        rh0Var.a(new rh0.a() { // from class: n80
            @Override // rh0.a
            public final void a(q92 q92Var) {
                p80.f(this.a, q92Var);
            }
        });
    }

    public static /* synthetic */ void f(p80 p80Var, q92 q92Var) {
        p80Var.getClass();
        np1.f().b("Crashlytics native component now available.");
        p80Var.b.set((m80) q92Var.get());
    }

    @Override // defpackage.m80
    public cu1 a(String str) {
        m80 m80Var = (m80) this.b.get();
        return m80Var == null ? c : m80Var.a(str);
    }

    @Override // defpackage.m80
    public boolean b() {
        m80 m80Var = (m80) this.b.get();
        return m80Var != null && m80Var.b();
    }

    @Override // defpackage.m80
    public boolean c(String str) {
        m80 m80Var = (m80) this.b.get();
        return m80Var != null && m80Var.c(str);
    }

    @Override // defpackage.m80
    public void d(final String str, final String str2, final long j, final v43 v43Var) {
        np1.f().i("Deferring native open session: " + str);
        this.a.a(new rh0.a() { // from class: o80
            @Override // rh0.a
            public final void a(q92 q92Var) {
                ((m80) q92Var.get()).d(str, str2, j, v43Var);
            }
        });
    }
}
