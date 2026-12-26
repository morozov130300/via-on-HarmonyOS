package defpackage;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class qh0 implements xj3 {
    public final String a;
    public final ba1 b;

    public qh0(Set set, ba1 ba1Var) {
        this.a = d(set);
        this.b = ba1Var;
    }

    public static /* synthetic */ xj3 b(c10 c10Var) {
        return new qh0(c10Var.e(hl1.class), ba1.a());
    }

    public static u00 c() {
        return u00.e(xj3.class).b(ki0.l(hl1.class)).e(new i10() { // from class: ph0
            @Override // defpackage.i10
            public final Object a(c10 c10Var) {
                return qh0.b(c10Var);
            }
        }).c();
    }

    public static String d(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hl1 hl1Var = (hl1) it.next();
            sb.append(hl1Var.b());
            sb.append('/');
            sb.append(hl1Var.c());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override // defpackage.xj3
    public String a() {
        boolean zIsEmpty = this.b.b().isEmpty();
        String str = this.a;
        if (zIsEmpty) {
            return str;
        }
        return str + ' ' + d(this.b.b());
    }
}
