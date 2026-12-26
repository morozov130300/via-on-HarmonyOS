package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ir1 implements gr1 {
    public final Matcher a;
    public final CharSequence b;
    public final fr1 c;
    public List d;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a extends t {
        public a() {
        }

        @Override // defpackage.q, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return f((String) obj);
            }
            return false;
        }

        public /* bridge */ boolean f(String str) {
            return super.contains(str);
        }

        @Override // defpackage.t, java.util.List
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public String get(int i) {
            String strGroup = ir1.this.d().group(i);
            return strGroup == null ? "" : strGroup;
        }

        @Override // defpackage.q
        public int getSize() {
            return ir1.this.d().groupCount() + 1;
        }

        public /* bridge */ int h(String str) {
            return super.indexOf(str);
        }

        @Override // defpackage.t, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return h((String) obj);
            }
            return -1;
        }

        public /* bridge */ int k(String str) {
            return super.lastIndexOf(str);
        }

        @Override // defpackage.t, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return k((String) obj);
            }
            return -1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends q implements fr1 {
        public b() {
        }

        public static er1 f(b bVar, int i) {
            return bVar.h(i);
        }

        @Override // defpackage.q, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof er1) {
                return g((er1) obj);
            }
            return false;
        }

        public /* bridge */ boolean g(er1 er1Var) {
            return super.contains(er1Var);
        }

        @Override // defpackage.q
        public int getSize() {
            return ir1.this.d().groupCount() + 1;
        }

        public er1 h(int i) {
            qh1 qh1VarI = hg2.i(ir1.this.d(), i);
            if (qh1VarI.p().intValue() < 0) {
                return null;
            }
            String strGroup = ir1.this.d().group(i);
            strGroup.getClass();
            return new er1(strGroup, qh1VarI);
        }

        @Override // defpackage.q, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return pv2.w(tz.D(lz.i(this)), new y61() { // from class: jr1
                @Override // defpackage.y61
                public final Object invoke(Object obj) {
                    return ir1.b.f(this.c, ((Integer) obj).intValue());
                }
            }).iterator();
        }
    }

    public ir1(Matcher matcher, CharSequence charSequence) {
        matcher.getClass();
        charSequence.getClass();
        this.a = matcher;
        this.b = charSequence;
        this.c = new b();
    }

    @Override // defpackage.gr1
    public List a() {
        List aVar = this.d;
        if (aVar == null) {
            aVar = new a();
            this.d = aVar;
        }
        aVar.getClass();
        return aVar;
    }

    @Override // defpackage.gr1
    public qh1 b() {
        return hg2.h(d());
    }

    public final MatchResult d() {
        return this.a;
    }

    @Override // defpackage.gr1
    public String getValue() {
        String strGroup = d().group();
        strGroup.getClass();
        return strGroup;
    }

    @Override // defpackage.gr1
    public gr1 next() {
        int iEnd = d().end() + (d().end() == d().start() ? 1 : 0);
        if (iEnd > this.b.length()) {
            return null;
        }
        Matcher matcher = this.a.pattern().matcher(this.b);
        matcher.getClass();
        return hg2.f(matcher, iEnd, this.b);
    }
}
