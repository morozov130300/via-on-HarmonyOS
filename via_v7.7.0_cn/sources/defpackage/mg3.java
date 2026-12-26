package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class mg3 implements lg3 {
    public final Set a;
    public final kg3 b;
    public final og3 c;

    public mg3(Set set, kg3 kg3Var, og3 og3Var) {
        this.a = set;
        this.b = kg3Var;
        this.c = og3Var;
    }

    @Override // defpackage.lg3
    public ig3 a(String str, Class cls, zv0 zv0Var, of3 of3Var) {
        if (this.a.contains(zv0Var)) {
            return new ng3(this.b, str, zv0Var, of3Var, this.c);
        }
        bv.a("%s is not supported byt this factory. Supported encodings are: %s.", new Object[]{zv0Var, this.a});
        return null;
    }
}
