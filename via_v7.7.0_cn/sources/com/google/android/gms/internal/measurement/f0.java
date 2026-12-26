package com.google.android.gms.internal.measurement;

import defpackage.fc4;
import defpackage.md4;
import defpackage.nf4;
import defpackage.pd4;
import defpackage.qg4;
import defpackage.rh4;
import defpackage.xu;
import defpackage.yg4;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class f0 extends fc4 {
    public static final Logger b = Logger.getLogger(f0.class.getName());
    public static final boolean c = rh4.C();
    public pd4 a;

    public /* synthetic */ f0(md4 md4Var) {
    }

    public static f0 A(byte[] bArr, int i, int i2) {
        return new e0(bArr, 0, i2);
    }

    public static int u(int i, qg4 qg4Var, yg4 yg4Var) {
        int iA = ((d0) qg4Var).a(yg4Var);
        int iY = y(i << 3);
        return iY + iY + iA;
    }

    public static int v(int i) {
        if (i >= 0) {
            return y(i);
        }
        return 10;
    }

    public static int w(qg4 qg4Var, yg4 yg4Var) {
        int iA = ((d0) qg4Var).a(yg4Var);
        return y(iA) + iA;
    }

    public static int x(String str) {
        int length;
        try {
            length = l0.c(str);
        } catch (zzny unused) {
            length = str.getBytes(nf4.b).length;
        }
        return y(length) + length;
    }

    public static int y(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int z(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            j >>>= 14;
            i += 2;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public final void a() {
        if (d() == 0) {
            return;
        }
        xu.a("Did not write as much data as expected.");
    }

    public final void b(String str, zzny zznyVar) throws zzkg {
        b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zznyVar);
        byte[] bytes = str.getBytes(nf4.b);
        try {
            int length = bytes.length;
            r(length);
            n(bytes, 0, length);
        } catch (IndexOutOfBoundsException e) {
            throw new zzkg(e);
        }
    }

    public abstract int d();

    public abstract void e(byte b2);

    public abstract void f(int i, boolean z);

    public abstract void g(int i, zzka zzkaVar);

    public abstract void h(int i, int i2);

    public abstract void i(int i);

    public abstract void j(int i, long j);

    public abstract void k(long j);

    public abstract void l(int i, int i2);

    public abstract void m(int i);

    public abstract void n(byte[] bArr, int i, int i2);

    public abstract void o(int i, String str);

    public abstract void p(int i, int i2);

    public abstract void q(int i, int i2);

    public abstract void r(int i);

    public abstract void s(int i, long j);

    public abstract void t(long j);
}
