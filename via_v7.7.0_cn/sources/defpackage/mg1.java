package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class mg1 extends n {
    public final lg1 a = new lg1();
    public final List b = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a extends o {
        @Override // defpackage.sd
        public yd a(r22 r22Var, hr1 hr1Var) {
            return (r22Var.b() < s22.a || r22Var.a() || (r22Var.e().g() instanceof n22)) ? yd.c() : yd.d(new mg1()).a(r22Var.f() + s22.a);
        }
    }

    @Override // defpackage.rd
    public md b(r22 r22Var) {
        if (r22Var.b() >= s22.a) {
            return md.a(r22Var.f() + s22.a);
        }
        return r22Var.a() ? md.b(r22Var.d()) : md.d();
    }

    @Override // defpackage.n, defpackage.rd
    public void c() {
        int size = this.b.size() - 1;
        while (size >= 0 && s22.f((CharSequence) this.b.get(size))) {
            size--;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size + 1; i++) {
            sb.append((CharSequence) this.b.get(i));
            sb.append('\n');
        }
        this.a.o(sb.toString());
    }

    @Override // defpackage.rd
    public kd g() {
        return this.a;
    }

    @Override // defpackage.n, defpackage.rd
    public void h(CharSequence charSequence) {
        this.b.add(charSequence);
    }
}
