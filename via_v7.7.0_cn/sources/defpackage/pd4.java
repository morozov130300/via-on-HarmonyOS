package defpackage;

import com.google.android.gms.internal.measurement.d0;
import com.google.android.gms.internal.measurement.e0;
import com.google.android.gms.internal.measurement.f0;
import com.google.android.gms.internal.measurement.zzka;
import com.google.android.gms.internal.measurement.zzkg;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class pd4 implements ai4 {
    public final f0 a;

    public pd4(f0 f0Var) {
        Charset charset = nf4.a;
        this.a = f0Var;
        f0Var.a = this;
    }

    public static pd4 K(f0 f0Var) {
        pd4 pd4Var = f0Var.a;
        return pd4Var != null ? pd4Var : new pd4(f0Var);
    }

    @Override // defpackage.ai4
    public final void A(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.h(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.p(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        this.a.r(i3);
        while (i2 < list.size()) {
            this.a.i(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // defpackage.ai4
    public final void B(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.j(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        this.a.p(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        this.a.r(i3);
        while (i2 < list.size()) {
            this.a.k(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    @Override // defpackage.ai4
    public final void C(int i, Object obj, yg4 yg4Var) {
        f0 f0Var = this.a;
        f0Var.p(i, 3);
        yg4Var.i((qg4) obj, f0Var.a);
        f0Var.p(i, 4);
    }

    @Override // defpackage.ai4
    public final void D(int i, long j) {
        this.a.s(i, j);
    }

    @Override // defpackage.ai4
    public final void E(int i) {
        this.a.p(i, 3);
    }

    @Override // defpackage.ai4
    public final void F(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.h(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        this.a.p(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        this.a.r(i3);
        while (i2 < list.size()) {
            this.a.i(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    @Override // defpackage.ai4
    public final void G(int i, long j) {
        this.a.j(i, j);
    }

    @Override // defpackage.ai4
    public final void H(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                f0 f0Var = this.a;
                long jLongValue = ((Long) list.get(i2)).longValue();
                f0Var.s(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return;
        }
        this.a.p(i, 2);
        int iZ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iZ += f0.z((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        this.a.r(iZ);
        while (i2 < list.size()) {
            f0 f0Var2 = this.a;
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            f0Var2.t((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i2++;
        }
    }

    @Override // defpackage.ai4
    public final void I(int i, long j) {
        this.a.s(i, (j >> 63) ^ (j + j));
    }

    @Override // defpackage.ai4
    public final void J(int i) {
        this.a.p(i, 4);
    }

    @Override // defpackage.ai4
    public final void a(int i, int i2) {
        this.a.q(i, i2);
    }

    @Override // defpackage.ai4
    public final void b(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.j(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.p(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        this.a.r(i3);
        while (i2 < list.size()) {
            this.a.k(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // defpackage.ai4
    public final void c(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.g(i, (zzka) list.get(i2));
        }
    }

    @Override // defpackage.ai4
    public final void d(int i, Object obj, yg4 yg4Var) throws zzkg {
        qg4 qg4Var = (qg4) obj;
        e0 e0Var = (e0) this.a;
        e0Var.r((i << 3) | 2);
        e0Var.r(((d0) qg4Var).a(yg4Var));
        yg4Var.i(qg4Var, e0Var.a);
    }

    @Override // defpackage.ai4
    public final void e(int i, int i2) {
        this.a.h(i, i2);
    }

    @Override // defpackage.ai4
    public final void f(int i, boolean z) {
        this.a.f(i, z);
    }

    @Override // defpackage.ai4
    public final void g(int i, int i2) {
        this.a.q(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // defpackage.ai4
    public final void h(int i, String str) {
        this.a.o(i, str);
    }

    @Override // defpackage.ai4
    public final void i(int i, long j) {
        this.a.s(i, j);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.ai4
    public final void j(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.f(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        this.a.p(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        this.a.r(i3);
        while (i2 < list.size()) {
            this.a.e(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // defpackage.ai4
    public final void k(int i, long j) {
        this.a.j(i, j);
    }

    @Override // defpackage.ai4
    public final void l(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.q(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.p(i, 2);
        int iY = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iY += f0.y(((Integer) list.get(i3)).intValue());
        }
        this.a.r(iY);
        while (i2 < list.size()) {
            this.a.r(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // defpackage.ai4
    public final void m(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.h(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.p(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        this.a.r(i3);
        while (i2 < list.size()) {
            this.a.i(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // defpackage.ai4
    public final void n(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.l(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.p(i, 2);
        int iV = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iV += f0.v(((Integer) list.get(i3)).intValue());
        }
        this.a.r(iV);
        while (i2 < list.size()) {
            this.a.m(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // defpackage.ai4
    public final void o(int i, int i2) {
        this.a.l(i, i2);
    }

    @Override // defpackage.ai4
    public final void p(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.l(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.p(i, 2);
        int iV = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iV += f0.v(((Integer) list.get(i3)).intValue());
        }
        this.a.r(iV);
        while (i2 < list.size()) {
            this.a.m(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // defpackage.ai4
    public final void q(int i, int i2) {
        this.a.l(i, i2);
    }

    @Override // defpackage.ai4
    public final void r(int i, List list) {
        int i2 = 0;
        if (!(list instanceof uf4)) {
            while (i2 < list.size()) {
                this.a.o(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        uf4 uf4Var = (uf4) list;
        while (i2 < list.size()) {
            Object objM = uf4Var.m(i2);
            boolean z = objM instanceof String;
            f0 f0Var = this.a;
            if (z) {
                f0Var.o(i, (String) objM);
            } else {
                f0Var.g(i, (zzka) objM);
            }
            i2++;
        }
    }

    @Override // defpackage.ai4
    public final void s(int i, double d) {
        this.a.j(i, Double.doubleToRawLongBits(d));
    }

    @Override // defpackage.ai4
    public final void t(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.j(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.p(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        this.a.r(i3);
        while (i2 < list.size()) {
            this.a.k(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // defpackage.ai4
    public final void u(int i, int i2) {
        this.a.h(i, i2);
    }

    @Override // defpackage.ai4
    public final void v(int i, float f) {
        this.a.h(i, Float.floatToRawIntBits(f));
    }

    @Override // defpackage.ai4
    public final void w(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                f0 f0Var = this.a;
                int iIntValue = ((Integer) list.get(i2)).intValue();
                f0Var.q(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                i2++;
            }
            return;
        }
        this.a.p(i, 2);
        int iY = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            int iIntValue2 = ((Integer) list.get(i3)).intValue();
            iY += f0.y((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
        }
        this.a.r(iY);
        while (i2 < list.size()) {
            f0 f0Var2 = this.a;
            int iIntValue3 = ((Integer) list.get(i2)).intValue();
            f0Var2.r((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
            i2++;
        }
    }

    @Override // defpackage.ai4
    public final void x(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.s(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.p(i, 2);
        int iZ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZ += f0.z(((Long) list.get(i3)).longValue());
        }
        this.a.r(iZ);
        while (i2 < list.size()) {
            this.a.t(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // defpackage.ai4
    public final void y(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.s(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.p(i, 2);
        int iZ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZ += f0.z(((Long) list.get(i3)).longValue());
        }
        this.a.r(iZ);
        while (i2 < list.size()) {
            this.a.t(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // defpackage.ai4
    public final void z(int i, zzka zzkaVar) {
        this.a.g(i, zzkaVar);
    }
}
