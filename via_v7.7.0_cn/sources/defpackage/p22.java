package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class p22 {
    public final List a;
    public final List b;
    public final yg1 c;
    public final List d;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b {
        public final List a = new ArrayList();
        public final List b = new ArrayList();
        public final List c = new ArrayList();
        public Set d = hk0.s();
        public yg1 e;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a implements yg1 {
            public a() {
            }

            @Override // defpackage.yg1
            public vg1 a(wg1 wg1Var) {
                return new zg1(wg1Var);
            }
        }

        public p22 f() {
            return new p22(this);
        }

        public b g(sd sdVar) {
            if (sdVar != null) {
                this.a.add(sdVar);
                return this;
            }
            di2.a("blockParserFactory must not be null");
            return null;
        }

        public b h(Iterable iterable) {
            if (iterable == null) {
                di2.a("extensions must not be null");
                return null;
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                ey0 ey0Var = (ey0) it.next();
                if (ey0Var instanceof c) {
                    ((c) ey0Var).a(this);
                }
            }
            return this;
        }

        public final yg1 i() {
            yg1 yg1Var = this.e;
            return yg1Var != null ? yg1Var : new a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface c extends ey0 {
        void a(b bVar);
    }

    public p22(b bVar) {
        this.a = hk0.l(bVar.a, bVar.d);
        yg1 yg1VarI = bVar.i();
        this.c = yg1VarI;
        this.d = bVar.c;
        List list = bVar.b;
        this.b = list;
        yg1VarI.a(new xg1(list, Collections.EMPTY_MAP));
    }

    public final hk0 a() {
        return new hk0(this.a, this.c, this.b);
    }

    public qu1 b(String str) {
        if (str != null) {
            return c(a().u(str));
        }
        di2.a("input must not be null");
        return null;
    }

    public final qu1 c(qu1 qu1Var) {
        Iterator it = this.d.iterator();
        if (!it.hasNext()) {
            return qu1Var;
        }
        su1.a(it.next());
        throw null;
    }
}
