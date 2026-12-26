package defpackage;

import java.io.File;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class zg2 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends zg2 {
        public final /* synthetic */ bs1 a;
        public final /* synthetic */ int b;
        public final /* synthetic */ byte[] c;
        public final /* synthetic */ int d;

        public a(bs1 bs1Var, int i, byte[] bArr, int i2) {
            this.a = bs1Var;
            this.b = i;
            this.c = bArr;
            this.d = i2;
        }

        @Override // defpackage.zg2
        public long a() {
            return this.b;
        }

        @Override // defpackage.zg2
        public bs1 b() {
            return this.a;
        }

        @Override // defpackage.zg2
        public void g(dv dvVar) {
            dvVar.write(this.c, this.d, this.b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends zg2 {
        public final /* synthetic */ bs1 a;
        public final /* synthetic */ File b;

        public b(bs1 bs1Var, File file) {
            this.a = bs1Var;
            this.b = file;
        }

        @Override // defpackage.zg2
        public long a() {
            return this.b.length();
        }

        @Override // defpackage.zg2
        public bs1 b() {
            return this.a;
        }

        @Override // defpackage.zg2
        public void g(dv dvVar) {
            w33 w33VarI = null;
            try {
                w33VarI = ry1.i(this.b);
                dvVar.G(w33VarI);
            } finally {
                fl3.g(w33VarI);
            }
        }
    }

    public static zg2 c(bs1 bs1Var, File file) {
        if (file != null) {
            return new b(bs1Var, file);
        }
        di2.a("file == null");
        return null;
    }

    public static zg2 d(bs1 bs1Var, String str) {
        Charset charset = fl3.j;
        if (bs1Var != null) {
            Charset charsetA = bs1Var.a();
            if (charsetA == null) {
                bs1Var = bs1.d(bs1Var + "; charset=utf-8");
            } else {
                charset = charsetA;
            }
        }
        return e(bs1Var, str.getBytes(charset));
    }

    public static zg2 e(bs1 bs1Var, byte[] bArr) {
        return f(bs1Var, bArr, 0, bArr.length);
    }

    public static zg2 f(bs1 bs1Var, byte[] bArr, int i, int i2) {
        if (bArr != null) {
            fl3.f(bArr.length, i, i2);
            return new a(bs1Var, i2, bArr, i);
        }
        di2.a("content == null");
        return null;
    }

    public abstract long a();

    public abstract bs1 b();

    public abstract void g(dv dvVar);
}
