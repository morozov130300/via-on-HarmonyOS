package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class hk0 implements r22 {
    public static final Set p = new LinkedHashSet(Arrays.asList(td.class, ib1.class, k01.class, kd1.class, pd3.class, hm1.class, lg1.class));
    public static final Map q;
    public CharSequence a;
    public boolean d;
    public boolean h;
    public final List i;
    public final yg1 j;
    public final List k;
    public final ek0 l;
    public int b = 0;
    public int c = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public final Map m = new LinkedHashMap();
    public List n = new ArrayList();
    public Set o = new LinkedHashSet();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a implements hr1 {
        public final rd a;

        public a(rd rdVar) {
            this.a = rdVar;
        }

        @Override // defpackage.hr1
        public rd a() {
            return this.a;
        }

        @Override // defpackage.hr1
        public CharSequence b() {
            rd rdVar = this.a;
            if (!(rdVar instanceof o22)) {
                return null;
            }
            CharSequence charSequenceI = ((o22) rdVar).i();
            if (charSequenceI.length() == 0) {
                return null;
            }
            return charSequenceI;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put(td.class, new ud.a());
        map.put(ib1.class, new jb1.a());
        map.put(k01.class, new l01.a());
        map.put(kd1.class, new ld1.b());
        map.put(pd3.class, new qd3.a());
        map.put(hm1.class, new im1.a());
        map.put(lg1.class, new mg1.a());
        q = Collections.unmodifiableMap(map);
    }

    public hk0(List list, yg1 yg1Var, List list2) {
        this.i = list;
        this.j = yg1Var;
        this.k = list2;
        ek0 ek0Var = new ek0();
        this.l = ek0Var;
        g(ek0Var);
    }

    public static List l(List list, Set set) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(q.get((Class) it.next()));
        }
        return arrayList;
    }

    public static Set s() {
        return p;
    }

    @Override // defpackage.r22
    public boolean a() {
        return this.h;
    }

    @Override // defpackage.r22
    public int b() {
        return this.g;
    }

    @Override // defpackage.r22
    public CharSequence c() {
        return this.a;
    }

    @Override // defpackage.r22
    public int d() {
        return this.e;
    }

    @Override // defpackage.r22
    public rd e() {
        List list = this.n;
        return (rd) list.get(list.size() - 1);
    }

    @Override // defpackage.r22
    public int f() {
        return this.c;
    }

    public final void g(rd rdVar) {
        this.n.add(rdVar);
        this.o.add(rdVar);
    }

    @Override // defpackage.r22
    public int getIndex() {
        return this.b;
    }

    public final rd h(rd rdVar) {
        while (!e().f(rdVar.g())) {
            n(e());
        }
        e().g().b(rdVar.g());
        g(rdVar);
        return rdVar;
    }

    public final void i(o22 o22Var) {
        for (bm1 bm1Var : o22Var.j()) {
            o22Var.g().i(bm1Var);
            String strN = bm1Var.n();
            if (!this.m.containsKey(strN)) {
                this.m.put(strN, bm1Var);
            }
        }
    }

    public final void j() {
        CharSequence charSequenceSubSequence;
        if (this.d) {
            int i = this.b + 1;
            CharSequence charSequence = this.a;
            CharSequence charSequenceSubSequence2 = charSequence.subSequence(i, charSequence.length());
            int iA = s22.a(this.c);
            StringBuilder sb = new StringBuilder(charSequenceSubSequence2.length() + iA);
            for (int i2 = 0; i2 < iA; i2++) {
                sb.append(' ');
            }
            sb.append(charSequenceSubSequence2);
            charSequenceSubSequence = sb.toString();
        } else {
            CharSequence charSequence2 = this.a;
            charSequenceSubSequence = charSequence2.subSequence(this.b, charSequence2.length());
        }
        e().h(charSequenceSubSequence);
    }

    public final void k() {
        char cCharAt = this.a.charAt(this.b);
        int i = this.b;
        if (cCharAt != '\t') {
            this.b = i + 1;
            this.c++;
        } else {
            this.b = i + 1;
            int i2 = this.c;
            this.c = i2 + s22.a(i2);
        }
    }

    public final void m() {
        List list = this.n;
        list.remove(list.size() - 1);
    }

    public final void n(rd rdVar) {
        if (e() == rdVar) {
            m();
        }
        if (rdVar instanceof o22) {
            i((o22) rdVar);
        }
        rdVar.c();
    }

    public final dk0 o() {
        p(this.n);
        w();
        return this.l.g();
    }

    public final void p(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            n((rd) list.get(size));
        }
    }

    public final zd q(rd rdVar) {
        a aVar = new a(rdVar);
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            yd ydVarA = ((sd) it.next()).a(this, aVar);
            if (ydVarA instanceof zd) {
                return (zd) ydVarA;
            }
        }
        return null;
    }

    public final void r() {
        int i = this.b;
        int i2 = this.c;
        this.h = true;
        int length = this.a.length();
        while (i < length) {
            char cCharAt = this.a.charAt(i);
            if (cCharAt == '\t') {
                i++;
                i2 += 4 - (i2 % 4);
            } else if (cCharAt != ' ') {
                this.h = false;
                break;
            } else {
                i++;
                i2++;
            }
        }
        this.e = i;
        this.f = i2;
        this.g = i2 - this.c;
    }

    public final void t(CharSequence charSequence) {
        this.a = s22.j(charSequence);
        this.b = 0;
        this.c = 0;
        this.d = false;
        List list = this.n;
        int i = 1;
        for (rd rdVar : list.subList(1, list.size())) {
            r();
            md mdVarB = rdVar.b(this);
            if (!(mdVarB instanceof nd)) {
                break;
            }
            nd ndVar = (nd) mdVarB;
            if (ndVar.g()) {
                n(rdVar);
                return;
            }
            if (ndVar.f() != -1) {
                y(ndVar.f());
            } else if (ndVar.e() != -1) {
                x(ndVar.e());
            }
            i++;
        }
        List list2 = this.n;
        ArrayList arrayList = new ArrayList(list2.subList(i, list2.size()));
        rd rdVar2 = (rd) this.n.get(i - 1);
        boolean zIsEmpty = arrayList.isEmpty();
        boolean zA = (rdVar2.g() instanceof n22) || rdVar2.a();
        while (zA) {
            r();
            if (a() || (this.g < s22.a && s22.h(this.a, this.e))) {
                y(this.e);
                break;
            }
            zd zdVarQ = q(rdVar2);
            if (zdVarQ == null) {
                y(this.e);
                break;
            }
            if (!zIsEmpty) {
                p(arrayList);
                zIsEmpty = true;
            }
            if (zdVarQ.h() != -1) {
                y(zdVarQ.h());
            } else if (zdVarQ.g() != -1) {
                x(zdVarQ.g());
            }
            if (zdVarQ.i()) {
                v();
            }
            rd[] rdVarArrF = zdVarQ.f();
            int length = rdVarArrF.length;
            int i2 = 0;
            while (i2 < length) {
                rd rdVar3 = rdVarArrF[i2];
                rd rdVarH = h(rdVar3);
                i2++;
                zA = rdVar3.a();
                rdVar2 = rdVarH;
            }
        }
        if (!zIsEmpty && !a() && e().e()) {
            j();
            return;
        }
        if (!zIsEmpty) {
            p(arrayList);
        }
        if (!rdVar2.a()) {
            j();
        } else {
            if (a()) {
                return;
            }
            h(new o22());
            j();
        }
    }

    public dk0 u(String str) {
        int i = 0;
        while (true) {
            int iC = s22.c(str, i);
            if (iC == -1) {
                break;
            }
            t(str.substring(i, iC));
            i = iC + 1;
            if (i < str.length() && str.charAt(iC) == '\r' && str.charAt(i) == '\n') {
                i = iC + 2;
            }
        }
        if (str.length() > 0 && (i == 0 || i < str.length())) {
            t(str.substring(i));
        }
        return o();
    }

    public final void v() {
        rd rdVarE = e();
        m();
        this.o.remove(rdVarE);
        if (rdVarE instanceof o22) {
            i((o22) rdVarE);
        }
        rdVarE.g().l();
    }

    public final void w() {
        vg1 vg1VarA = this.j.a(new xg1(this.k, this.m));
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            ((rd) it.next()).d(vg1VarA);
        }
    }

    public final void x(int i) {
        int i2;
        int i3 = this.f;
        if (i >= i3) {
            this.b = this.e;
            this.c = i3;
        }
        int length = this.a.length();
        while (true) {
            i2 = this.c;
            if (i2 >= i || this.b == length) {
                break;
            } else {
                k();
            }
        }
        if (i2 <= i) {
            this.d = false;
            return;
        }
        this.b--;
        this.c = i;
        this.d = true;
    }

    public final void y(int i) {
        int i2 = this.e;
        if (i >= i2) {
            this.b = i2;
            this.c = this.f;
        }
        int length = this.a.length();
        while (true) {
            int i3 = this.b;
            if (i3 >= i || i3 == length) {
                break;
            } else {
                k();
            }
        }
        this.d = false;
    }
}
