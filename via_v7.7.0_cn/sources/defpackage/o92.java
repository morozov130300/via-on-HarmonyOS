package defpackage;

import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.proto.b;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class o92 implements ul3 {
    public boolean a = false;
    public boolean b = false;
    public m01 c;
    public final b d;

    public o92(b bVar) {
        this.d = bVar;
    }

    public final void a() {
        if (this.a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
    }

    @Override // defpackage.ul3
    public ul3 b(String str) {
        a();
        this.d.h(this.c, str, this.b);
        return this;
    }

    @Override // defpackage.ul3
    public ul3 c(boolean z) {
        a();
        this.d.n(this.c, z, this.b);
        return this;
    }

    public void d(m01 m01Var, boolean z) {
        this.a = false;
        this.c = m01Var;
        this.b = z;
    }
}
