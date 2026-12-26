package defpackage;

import com.google.zxing.NotFoundException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class pc {
    public final oc a;
    public vc b;

    public pc(oc ocVar) {
        if (ocVar != null) {
            this.a = ocVar;
        } else {
            py1.a("Binarizer must be non-null.");
            throw null;
        }
    }

    public vc a() {
        vc vcVar = this.b;
        if (vcVar != null) {
            return vcVar;
        }
        vc vcVarB = this.a.b();
        this.b = vcVarB;
        return vcVarB;
    }

    public tc b(int i, tc tcVar) {
        return this.a.c(i, tcVar);
    }

    public int c() {
        return this.a.d();
    }

    public int d() {
        return this.a.f();
    }

    public boolean e() {
        return this.a.e().f();
    }

    public pc f() {
        return new pc(this.a.a(this.a.e().g()));
    }

    public String toString() {
        try {
            return a().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }
}
