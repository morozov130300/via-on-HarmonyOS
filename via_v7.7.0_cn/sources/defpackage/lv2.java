package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class lv2 extends jv2 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements fv2 {
        public final /* synthetic */ Iterator a;

        public a(Iterator it) {
            this.a = it;
        }

        @Override // defpackage.fv2
        public Iterator iterator() {
            return this.a;
        }
    }

    public static fv2 d(Iterator it) {
        it.getClass();
        return e(new a(it));
    }

    public static final fv2 e(fv2 fv2Var) {
        fv2Var.getClass();
        return fv2Var instanceof k20 ? fv2Var : new k20(fv2Var);
    }

    public static final fv2 f() {
        return sv0.a;
    }

    public static fv2 g(w61 w61Var, y61 y61Var) {
        w61Var.getClass();
        y61Var.getClass();
        return new v91(w61Var, y61Var);
    }

    public static fv2 h(final Object obj, y61 y61Var) {
        y61Var.getClass();
        return obj == null ? sv0.a : new v91(new w61() { // from class: kv2
            @Override // defpackage.w61
            public final Object invoke() {
                return lv2.i(obj);
            }
        }, y61Var);
    }

    public static final Object i(Object obj) {
        return obj;
    }
}
