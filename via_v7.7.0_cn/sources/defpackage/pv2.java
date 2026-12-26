package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class pv2 extends mv2 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements Iterable {
        public final /* synthetic */ fv2 c;

        public a(fv2 fv2Var) {
            this.c = fv2Var;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.c.iterator();
        }
    }

    public static List A(fv2 fv2Var) {
        fv2Var.getClass();
        Iterator it = fv2Var.iterator();
        if (!it.hasNext()) {
            return lz.h();
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return kz.e(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static Iterable l(fv2 fv2Var) {
        fv2Var.getClass();
        return new a(fv2Var);
    }

    public static fv2 m(fv2 fv2Var) {
        fv2Var.getClass();
        return o(fv2Var, new y61() { // from class: nv2
            @Override // defpackage.y61
            public final Object invoke(Object obj) {
                return pv2.n(obj);
            }
        });
    }

    public static final fv2 o(fv2 fv2Var, y61 y61Var) {
        fv2Var.getClass();
        y61Var.getClass();
        return new bk0(fv2Var, y61Var);
    }

    public static fv2 p(fv2 fv2Var, y61 y61Var) {
        fv2Var.getClass();
        y61Var.getClass();
        return new p21(fv2Var, true, y61Var);
    }

    public static final fv2 q(fv2 fv2Var, y61 y61Var) {
        fv2Var.getClass();
        y61Var.getClass();
        return new p21(fv2Var, false, y61Var);
    }

    public static final fv2 r(fv2 fv2Var) {
        fv2Var.getClass();
        fv2 fv2VarQ = q(fv2Var, new y61() { // from class: ov2
            @Override // defpackage.y61
            public final Object invoke(Object obj) {
                return Boolean.valueOf(pv2.s(obj));
            }
        });
        fv2VarQ.getClass();
        return fv2VarQ;
    }

    public static final boolean s(Object obj) {
        return obj == null;
    }

    public static final Appendable t(fv2 fv2Var, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, y61 y61Var) throws IOException {
        fv2Var.getClass();
        appendable.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        charSequence4.getClass();
        appendable.append(charSequence2);
        int i2 = 0;
        for (Object obj : fv2Var) {
            i2++;
            if (i2 > 1) {
                appendable.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            i53.a(appendable, obj, y61Var);
        }
        if (i >= 0 && i2 > i) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final String u(fv2 fv2Var, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, y61 y61Var) {
        fv2Var.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        charSequence4.getClass();
        return ((StringBuilder) t(fv2Var, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, y61Var)).toString();
    }

    public static /* synthetic */ String v(fv2 fv2Var, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, y61 y61Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i2 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i2 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i2 & 8) != 0) {
            i = -1;
        }
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i2 & 32) != 0) {
            y61Var = null;
        }
        CharSequence charSequence5 = charSequence4;
        y61 y61Var2 = y61Var;
        return u(fv2Var, charSequence, charSequence2, charSequence3, i, charSequence5, y61Var2);
    }

    public static fv2 w(fv2 fv2Var, y61 y61Var) {
        fv2Var.getClass();
        y61Var.getClass();
        return new pf3(fv2Var, y61Var);
    }

    public static fv2 x(fv2 fv2Var, y61 y61Var) {
        fv2Var.getClass();
        y61Var.getClass();
        return r(new pf3(fv2Var, y61Var));
    }

    public static fv2 y(fv2 fv2Var, int i) {
        fv2Var.getClass();
        if (i < 0) {
            y53.a("Requested element count ", i);
            return null;
        }
        if (i == 0) {
            return lv2.f();
        }
        return fv2Var instanceof co0 ? ((co0) fv2Var).a(i) : new hb3(fv2Var, i);
    }

    public static fv2 z(fv2 fv2Var, y61 y61Var) {
        fv2Var.getClass();
        y61Var.getClass();
        return new ib3(fv2Var, y61Var);
    }

    public static final Object n(Object obj) {
        return obj;
    }
}
