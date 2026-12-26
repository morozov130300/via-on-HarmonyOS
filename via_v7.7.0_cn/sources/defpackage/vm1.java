package defpackage;

import androidx.lifecycle.k;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class vm1 extends um1 {
    public final ql1 a;
    public final a b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a extends wm3 {
        public static final k.b f = new C0067a();
        public c43 d = new c43();
        public boolean e = false;

        /* JADX INFO: renamed from: vm1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public static class C0067a implements k.b {
            @Override // androidx.lifecycle.k.b
            public wm3 a(Class cls) {
                return new a();
            }

            @Override // androidx.lifecycle.k.b
            public /* synthetic */ wm3 b(Class cls, o90 o90Var) {
                return ym3.b(this, cls, o90Var);
            }
        }

        public static a k(cn3 cn3Var) {
            return (a) new k(cn3Var, f).a(a.class);
        }

        @Override // defpackage.wm3
        public void h() {
            super.h();
            int i = this.d.i();
            c43 c43Var = this.d;
            if (i <= 0) {
                c43Var.c();
            } else {
                su1.a(c43Var.j(0));
                throw null;
            }
        }

        public void j(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.d.i() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("    ");
                if (this.d.i() <= 0) {
                    return;
                }
                su1.a(this.d.j(0));
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(this.d.h(0));
                printWriter.print(": ");
                throw null;
            }
        }

        public void l() {
            if (this.d.i() <= 0) {
                return;
            }
            su1.a(this.d.j(0));
            throw null;
        }
    }

    public vm1(ql1 ql1Var, cn3 cn3Var) {
        this.a = ql1Var;
        this.b = a.k(cn3Var);
    }

    @Override // defpackage.um1
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.b.j(str, fileDescriptor, printWriter, strArr);
    }

    @Override // defpackage.um1
    public void c() {
        this.b.l();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        cd0.a(this.a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
