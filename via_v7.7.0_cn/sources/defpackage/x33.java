package defpackage;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class x33 {
    public uc2 a;
    public int b;
    public int c;
    public Rect d;
    public int e = 1;
    public boolean f;

    public x33(byte[] bArr, int i, int i2, int i3, int i4) {
        this.a = new uc2(bArr, i, i2);
        this.c = i4;
        this.b = i3;
        if (i * i2 <= bArr.length) {
            return;
        }
        throw new IllegalArgumentException("Image data does not match the resolution. " + i + "x" + i2 + " > " + bArr.length);
    }

    public q62 a() {
        uc2 uc2VarA = this.a.h(this.c).a(this.d, this.e);
        return new q62(uc2VarA.b(), uc2VarA.d(), uc2VarA.c(), 0, 0, uc2VarA.d(), uc2VarA.c(), false);
    }

    public void b(Rect rect) {
        this.d = rect;
    }

    public void c(boolean z) {
        this.f = z;
    }

    public th2 d(th2 th2Var) {
        float fC = (th2Var.c() * this.e) + this.d.left;
        float fD = (th2Var.d() * this.e) + this.d.top;
        if (this.f) {
            fC = this.a.d() - fC;
        }
        return new th2(fC, fD);
    }
}
