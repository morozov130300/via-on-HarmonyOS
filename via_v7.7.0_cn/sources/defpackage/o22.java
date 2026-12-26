package defpackage;

import java.util.List;
import org.commonmark.internal.LinkReferenceDefinitionParser;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class o22 extends n {
    public final n22 a = new n22();
    public LinkReferenceDefinitionParser b = new LinkReferenceDefinitionParser();

    @Override // defpackage.rd
    public md b(r22 r22Var) {
        return !r22Var.a() ? md.b(r22Var.getIndex()) : md.d();
    }

    @Override // defpackage.n, defpackage.rd
    public void c() {
        if (this.b.d().length() == 0) {
            this.a.l();
        }
    }

    @Override // defpackage.n, defpackage.rd
    public void d(vg1 vg1Var) {
        CharSequence charSequenceD = this.b.d();
        if (charSequenceD.length() > 0) {
            vg1Var.a(charSequenceD.toString(), this.a);
        }
    }

    @Override // defpackage.n, defpackage.rd
    public boolean e() {
        return true;
    }

    @Override // defpackage.rd
    public kd g() {
        return this.a;
    }

    @Override // defpackage.n, defpackage.rd
    public void h(CharSequence charSequence) {
        this.b.f(charSequence);
    }

    public CharSequence i() {
        return this.b.d();
    }

    public List j() {
        return this.b.c();
    }
}
