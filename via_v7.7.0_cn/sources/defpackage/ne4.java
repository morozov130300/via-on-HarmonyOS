package defpackage;

import com.google.android.gms.internal.measurement.g0;
import com.google.android.gms.internal.measurement.zzll;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ne4 extends tb4 {
    public final g0 c;
    public g0 e;

    public ne4(g0 g0Var) {
        this.c = g0Var;
        if (g0Var.A()) {
            py1.a("Default instance must be immutable.");
            throw null;
        }
        this.e = g0Var.o();
    }

    public static void k(Object obj, Object obj2) {
        vg4.a().b(obj.getClass()).f(obj, obj2);
    }

    @Override // defpackage.tb4
    public final /* bridge */ /* synthetic */ tb4 i(byte[] bArr, int i, int i2) throws zzll {
        n(bArr, 0, i2, wd4.c);
        return this;
    }

    @Override // defpackage.tb4
    public final /* bridge */ /* synthetic */ tb4 j(byte[] bArr, int i, int i2, wd4 wd4Var) throws zzll {
        n(bArr, 0, i2, wd4Var);
        return this;
    }

    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final ne4 clone() {
        ne4 ne4Var = (ne4) this.c.C(5, null, null);
        ne4Var.e = d();
        return ne4Var;
    }

    public final ne4 m(g0 g0Var) {
        if (!this.c.equals(g0Var)) {
            if (!this.e.A()) {
                r();
            }
            k(this.e, g0Var);
        }
        return this;
    }

    public final ne4 n(byte[] bArr, int i, int i2, wd4 wd4Var) throws zzll {
        if (!this.e.A()) {
            r();
        }
        try {
            vg4.a().b(this.e.getClass()).h(this.e, bArr, 0, i2, new ac4(wd4Var));
            return this;
        } catch (zzll e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw zzll.zzf();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
    
        if (r3 != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.internal.measurement.g0 o() {
        /*
            r5 = this;
            com.google.android.gms.internal.measurement.g0 r0 = r5.d()
            r1 = 1
            r2 = 0
            java.lang.Object r3 = r0.C(r1, r2, r2)
            java.lang.Byte r3 = (java.lang.Byte) r3
            byte r3 = r3.byteValue()
            if (r3 != r1) goto L13
            goto L30
        L13:
            if (r3 == 0) goto L31
            vg4 r3 = defpackage.vg4.a()
            java.lang.Class r4 = r0.getClass()
            yg4 r3 = r3.b(r4)
            boolean r3 = r3.b(r0)
            if (r1 == r3) goto L29
            r1 = r2
            goto L2a
        L29:
            r1 = r0
        L2a:
            r4 = 2
            r0.C(r4, r1, r2)
            if (r3 == 0) goto L31
        L30:
            return r0
        L31:
            com.google.android.gms.internal.measurement.zznj r1 = new com.google.android.gms.internal.measurement.zznj
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne4.o():com.google.android.gms.internal.measurement.g0");
    }

    @Override // defpackage.pg4
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public g0 d() {
        boolean zA = this.e.A();
        g0 g0Var = this.e;
        if (!zA) {
            return g0Var;
        }
        g0Var.w();
        return this.e;
    }

    public final void q() {
        if (this.e.A()) {
            return;
        }
        r();
    }

    public void r() {
        g0 g0VarO = this.c.o();
        k(g0VarO, this.e);
        this.e = g0VarO;
    }
}
