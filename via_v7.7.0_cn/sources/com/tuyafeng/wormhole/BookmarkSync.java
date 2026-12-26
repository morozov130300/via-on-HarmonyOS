package com.tuyafeng.wormhole;

import com.tuyafeng.wormhole.BookmarkSync;
import defpackage.a63;
import defpackage.ai1;
import defpackage.ho3;
import defpackage.io3;
import defpackage.ki;
import defpackage.li;
import defpackage.lj;
import defpackage.lz;
import defpackage.mj;
import defpackage.n7;
import defpackage.nj;
import defpackage.nq1;
import defpackage.oo3;
import defpackage.py1;
import defpackage.s53;
import defpackage.sk1;
import defpackage.tz;
import defpackage.ua;
import defpackage.uh3;
import defpackage.vy1;
import defpackage.w3;
import defpackage.w53;
import defpackage.w61;
import defpackage.w62;
import defpackage.xu;
import defpackage.y61;
import defpackage.yn3;
import defpackage.zg3;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class BookmarkSync {
    public final yn3 a;
    public final String b;
    public final lj c;
    public final nj d;

    public BookmarkSync(yn3 yn3Var, String str, lj ljVar, nj njVar) {
        yn3Var.getClass();
        str.getClass();
        ljVar.getClass();
        njVar.getClass();
        this.a = yn3Var;
        this.b = str;
        this.c = ljVar;
        this.d = njVar;
    }

    public static String a(io3 io3Var, BookmarkSync bookmarkSync, String str) {
        return oo3.a(io3Var, bookmarkSync.c.f(), str);
    }

    public static String b(sk1 sk1Var) {
        return n(sk1Var);
    }

    public static Map c(String str) {
        Map map = null;
        if (str != null) {
            Map mapE = ua.e(str);
            if (mapE == null) {
                py1.a("Invalid bookmark sync state");
                return null;
            }
            map = mapE;
        }
        return map == null ? kotlin.collections.a.h() : map;
    }

    public static uh3 d(BookmarkSync bookmarkSync, String str, String str2) throws Exception {
        r(bookmarkSync, str, q(bookmarkSync, str, str2));
        return uh3.a;
    }

    public static uh3 e(BookmarkSync bookmarkSync, String str, String str2) {
        q(bookmarkSync, str, str2);
        return uh3.a;
    }

    public static a f(sk1 sk1Var) {
        return k(sk1Var).containsKey("base") ? a.d.e(k(sk1Var).get("base")) : new a(null, 0L, 3, null);
    }

    public static void g(BookmarkSync bookmarkSync, String str, String str2) {
        try {
            io3 io3VarQ = q(bookmarkSync, str, str2);
            if (io3VarQ.a()) {
                bookmarkSync.a.e(str, io3VarQ);
            } else {
                bookmarkSync.a.d(str);
            }
            lj ljVar = bookmarkSync.c;
            ljVar.d(ljVar.h());
        } finally {
            lj ljVar2 = bookmarkSync.c;
            ljVar2.d(ljVar2.e());
        }
    }

    public static final Map k(sk1 sk1Var) {
        return (Map) sk1Var.getValue();
    }

    public static final a l(sk1 sk1Var) {
        return (a) sk1Var.getValue();
    }

    public static final Exception m(final BookmarkSync bookmarkSync, BookmarkSyncConflict bookmarkSyncConflict, io3 io3Var, String str, BookmarkSyncMode bookmarkSyncMode, final String str2, sk1 sk1Var, sk1 sk1Var2, w61 w61Var) throws Exception {
        boolean z = false;
        final io3 io3VarG = bookmarkSync.a.g(bookmarkSync.b, bookmarkSync.c.f(), (w61Var == null && bookmarkSyncConflict == null) ? false : true, io3Var != null ? io3Var.b() : str);
        if (io3VarG.f() && io3Var != null) {
            io3VarG = io3Var;
        }
        final sk1 sk1VarA = kotlin.a.a(new w61() { // from class: jj
            @Override // defpackage.w61
            public final Object invoke() {
                return BookmarkSync.a(io3VarG, bookmarkSync, str2);
            }
        });
        if (bookmarkSyncConflict != null && (!io3VarG.c() || !ai1.a(n(sk1VarA), bookmarkSyncConflict.getDigest$shared_release()))) {
            return new BookmarkConflictChanged();
        }
        ki kiVar = (!io3VarG.c() || io3VarG.f()) ? new ki() : bookmarkSync.c.j();
        a aVar = new a(bookmarkSync.d.b(), 0L, 2, null);
        if (bookmarkSyncConflict != null && !aVar.i(bookmarkSyncConflict.getLocal$shared_release(), false)) {
            return new BookmarkConflictChanged();
        }
        try {
            if (bookmarkSyncMode == BookmarkSyncMode.PUSH && bookmarkSyncConflict == null) {
                z = true;
            }
            try {
                bookmarkSync.i(bookmarkSyncMode, io3VarG, kiVar, aVar, w61Var, z, k(sk1Var), l(sk1Var2), new w61() { // from class: kj
                    @Override // defpackage.w61
                    public final Object invoke() {
                        return BookmarkSync.b(sk1VarA);
                    }
                });
                return null;
            } catch (BookmarkMergeException e) {
                e = e;
                aVar = aVar;
                if (io3VarG.c() && (bookmarkSyncMode == BookmarkSyncMode.SYNC || bookmarkSyncMode == BookmarkSyncMode.MERGE)) {
                    return new BookmarkSyncConflict(io3VarG.e(), n(sk1VarA), aVar, e);
                }
                throw e;
            }
        } catch (BookmarkMergeException e2) {
            e = e2;
        }
    }

    public static final String n(sk1 sk1Var) {
        return (String) sk1Var.getValue();
    }

    public static final boolean o(BookmarkSync bookmarkSync, Map map, sk1 sk1Var) {
        List listB = bookmarkSync.d.b();
        Object obj = map.get("localDigest");
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? l(sk1Var).i(new a(listB, 0L, 2, null), false) : ai1.a(mj.a(listB), str);
    }

    public static final io3 q(BookmarkSync bookmarkSync, String str, String str2) {
        io3 io3VarF = bookmarkSync.a.f(str, bookmarkSync.c.e());
        if (io3VarF.c() && ai1.a(bookmarkSync.c.readLock(), str2)) {
            return io3VarF;
        }
        xu.a("Remote bookmark lock changed");
        return null;
    }

    public static final void r(BookmarkSync bookmarkSync, String str, io3 io3Var) throws Exception {
        bookmarkSync.a.m(str, bookmarkSync.c.h(), "text/html", io3Var.a() ? io3Var : null, !io3Var.c());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0077  */
    /* JADX WARN: Code duplicated, block: B:18:0x0085  */
    /* JADX WARN: Code duplicated, block: B:46:0x0137  */
    /* JADX WARN: Code duplicated, block: B:50:0x013f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0141  */
    /* JADX WARN: Code duplicated, block: B:63:0x0172  */
    /* JADX WARN: Code duplicated, block: B:67:0x0182  */
    public final void i(BookmarkSyncMode bookmarkSyncMode, io3 io3Var, ki kiVar, a aVar, w61 w61Var, boolean z, Map map, a aVar2, w61 w61Var2) throws Exception {
        Object obj;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVarH;
        a aVar6;
        boolean z2;
        boolean z3;
        boolean z4;
        a aVarE;
        a.C0034a c0034a;
        a aVarE2;
        a aVar7 = new a(null, 0L, 3, null);
        Map map2 = (Map) map.get("operation");
        if (map2 != null) {
            a.C0034a c0034a2 = a.d;
            a aVarE3 = c0034a2.e(map2.get("target"));
            a aVarE4 = c0034a2.e(map2.get("observed"));
            Object obj2 = map2.get("confirmed");
            obj2.getClass();
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            a aVar8 = aVarE4;
            String str = !zBooleanValue ? (String) w61Var2.invoke() : "";
            if (zBooleanValue) {
                obj = "confirmed";
            } else {
                obj = "confirmed";
                if (!ai1.a(str, map2.get("after"))) {
                    z3 = false;
                }
                if (z3) {
                    aVarE = c0034a2.e(map2.get("baseline"));
                    aVar8 = aVarE;
                    z4 = z3;
                } else {
                    if (bookmarkSyncMode == BookmarkSyncMode.SYNC || ai1.a(str, map2.get("before"))) {
                        z4 = z3;
                    } else {
                        Collection collectionValues = aVarE3.e().values();
                        collectionValues.getClass();
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        for (Iterator it = collectionValues.iterator(); it.hasNext(); it = it) {
                            linkedHashSet.add(((li) it.next()).e());
                        }
                        z4 = z3;
                        Iterator it2 = lz.k(aVar8, aVar2).iterator();
                        while (it2.hasNext()) {
                            for (Object obj3 : ((a) it2.next()).e().values()) {
                                obj3.getClass();
                                linkedHashSet.remove(((li) obj3).e());
                                it2 = it2;
                            }
                        }
                        List listA = kiVar.a();
                        if (!vy1.a(listA) || !listA.isEmpty()) {
                            Iterator it3 = listA.iterator();
                            while (it3.hasNext()) {
                                if (linkedHashSet.contains(((li) it3.next()).e())) {
                                    throw new BookmarkMergeException("Ambiguous bookmark ID after interrupted upload. Choose pull or push to resolve.");
                                }
                            }
                        }
                    }
                    aVarE = aVar2;
                }
                if (bookmarkSyncMode == BookmarkSyncMode.SYNC) {
                    if (!z4) {
                        aVarE = aVar8;
                    }
                    String str2 = (String) map2.get("id");
                    if ((z4 || str2 == null || !this.d.c(str2)) && !aVar.i(aVarE3, false)) {
                        c0034a = a.d;
                        a aVar9 = aVarE;
                        aVarE2 = c0034a.e(map2.get("original"));
                        if (!aVarE2.i(aVar, false)) {
                            aVarE3 = c0034a.f(aVarE2, aVar, aVarE3, bookmarkSyncMode);
                        }
                        aVar3 = aVar9;
                        aVar4 = aVarE3;
                    } else {
                        aVar3 = aVarE;
                        aVar4 = aVar;
                    }
                } else {
                    aVar4 = aVar;
                    aVar3 = aVarE;
                }
                aVar5 = aVar8;
            }
            z3 = true;
            if (z3) {
                aVarE = c0034a2.e(map2.get("baseline"));
                aVar8 = aVarE;
                z4 = z3;
            } else {
                if (bookmarkSyncMode == BookmarkSyncMode.SYNC) {
                    z4 = z3;
                } else {
                    z4 = z3;
                }
                aVarE = aVar2;
            }
            if (bookmarkSyncMode == BookmarkSyncMode.SYNC) {
                if (!z4) {
                    aVarE = aVar8;
                }
                String str3 = (String) map2.get("id");
                if (z4) {
                    c0034a = a.d;
                    a aVar10 = aVarE;
                    aVarE2 = c0034a.e(map2.get("original"));
                    if (!aVarE2.i(aVar, false)) {
                        aVarE3 = c0034a.f(aVarE2, aVar, aVarE3, bookmarkSyncMode);
                    }
                    aVar3 = aVar10;
                    aVar4 = aVarE3;
                } else {
                    c0034a = a.d;
                    a aVar11 = aVarE;
                    aVarE2 = c0034a.e(map2.get("original"));
                    if (!aVarE2.i(aVar, false)) {
                        aVarE3 = c0034a.f(aVarE2, aVar, aVarE3, bookmarkSyncMode);
                    }
                    aVar3 = aVar11;
                    aVar4 = aVarE3;
                }
            } else {
                aVar4 = aVar;
                aVar3 = aVarE;
            }
            aVar5 = aVar8;
        } else {
            obj = "confirmed";
            aVar3 = aVar2;
            aVar4 = aVar;
            aVar5 = aVar7;
        }
        if (io3Var.f()) {
            aVarH = aVar3;
            aVar6 = aVarH;
        } else {
            aVarH = a.d.h(kiVar, aVar3, aVar4, aVar5, !map.containsKey("base") && map2 == null, io3Var.e() / 1000);
            aVar6 = aVar3;
        }
        a aVarF = a.d.f(aVar6, aVar4, aVarH, io3Var.c() ? bookmarkSyncMode : BookmarkSyncMode.PUSH);
        if (io3Var.f()) {
            z2 = false;
        } else {
            if (kiVar.b() == aVarH.f()) {
                List listA2 = kiVar.a();
                if (!vy1.a(listA2) || !listA2.isEmpty()) {
                    Iterator it4 = listA2.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            if (((li) it4.next()).e().length() == 0) {
                            }
                        }
                    }
                }
                z2 = false;
            }
            z2 = true;
        }
        boolean z5 = (w61Var == null || (io3Var.c() && !z2 && aVarH.i(aVarF, true) && aVarH.f() == aVarF.f())) ? false : true;
        a aVar12 = aVarH;
        boolean z6 = (bookmarkSyncMode == BookmarkSyncMode.PUSH || aVar.i(aVarF, false)) ? false : true;
        a aVar13 = w61Var == null ? aVar12 : aVarF;
        String str4 = null;
        String strB = z2 ? null : io3Var.b();
        boolean z7 = z6;
        if (z5 || z7) {
            Object obj4 = obj;
            Map mapL = kotlin.collections.a.l(zg3.a("observed", aVar12.g()), zg3.a("original", aVar.g()), zg3.a("target", aVarF.g()), zg3.a("baseline", aVar13.g()), zg3.a(obj4, Boolean.valueOf(!z5)));
            String strF = z7 ? w62.f() : null;
            if (strF != null) {
                mapL.put("id", strF);
            }
            Map mapJ = kotlin.collections.a.j(zg3.a("base", aVar6.g()), zg3.a("operation", mapL));
            if (z5) {
                this.c.b(aVarF.d());
                mapL.put("before", w61Var2.invoke());
                String strD = w3.d(this.c.i());
                mapL.put("after", strD);
                this.c.a(ua.a(mapJ));
                if (w61Var == null) {
                    xu.a("Required value was null.");
                    return;
                }
                w61Var.invoke();
                String strM = this.a.m(this.b, this.c.i(), "text/html", (z || !io3Var.a()) ? null : io3Var, false);
                mapL.put(obj4, Boolean.TRUE);
                str4 = strD;
                strB = strM;
            }
            if (strF != null) {
                this.c.a(ua.a(mapJ));
                nj njVar = this.d;
                Collection collectionValues2 = aVarF.e().values();
                collectionValues2.getClass();
                njVar.a(tz.b0(collectionValues2), strF);
            }
        }
        if (!z7 && !z5 && map.containsKey("base") && map2 == null && aVar6.i(aVar13, true) && aVar6.f() == aVar13.f() && ai1.a(strB, map.get("etag"))) {
            return;
        }
        if (strB == null) {
            this.c.a(ua.a(nq1.f(zg3.a("base", aVar13.g()))));
            return;
        }
        Pair pairA = zg3.a("etag", strB);
        if (str4 == null) {
            str4 = (String) w61Var2.invoke();
        }
        Pair pairA2 = zg3.a("digest", str4);
        Collection collectionValues3 = aVar13.e().values();
        collectionValues3.getClass();
        String strA = ua.a(kotlin.collections.a.j(pairA, pairA2, zg3.a("localDigest", mj.a(collectionValues3))));
        this.c.a(a63.T0(strA, 1) + ",\"base\":\n" + ua.a(aVar13.g()) + '}');
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0094  */
    public final void j(BookmarkSyncMode bookmarkSyncMode, BookmarkSyncConflict bookmarkSyncConflict) {
        Map mapE;
        String str;
        String strK0;
        bookmarkSyncMode.getClass();
        final String strC = this.c.c();
        final sk1 sk1VarA = kotlin.a.a(new w61() { // from class: ej
            @Override // defpackage.w61
            public final Object invoke() {
                return BookmarkSync.c(strC);
            }
        });
        io3 io3VarG = null;
        if (strC == null || (strK0 = w53.K0(strC, '\n', null, 2, null)) == null) {
            mapE = null;
        } else {
            if (!s53.u(strK0, ",\"base\":", false, 2, null) || !w53.O(strC, '}', false, 2, null)) {
                strK0 = null;
            }
            if (strK0 != null) {
                mapE = ua.e(w53.r0(strK0, ",\"base\":") + '}');
            } else {
                mapE = null;
            }
        }
        Map mapK = mapE == null ? k(sk1VarA) : mapE;
        sk1 sk1VarA2 = kotlin.a.a(new w61() { // from class: fj
            @Override // defpackage.w61
            public final Object invoke() {
                return BookmarkSync.f(sk1VarA);
            }
        });
        Object obj = mapK.get("digest");
        String str2 = obj instanceof String ? (String) obj : null;
        if (bookmarkSyncConflict != null || mapK.containsKey("operation") || str2 == null || (mapE == null && !k(sk1VarA).containsKey("base"))) {
            str = null;
        } else {
            Object obj2 = mapK.get("etag");
            if (obj2 instanceof String) {
                str = (String) obj2;
            } else {
                str = null;
            }
        }
        BookmarkSyncMode bookmarkSyncMode2 = BookmarkSyncMode.SYNC;
        if (bookmarkSyncMode == bookmarkSyncMode2 && str != null && w3.c(this.c.h()) == null && o(this, mapK, sk1VarA2)) {
            io3VarG = this.a.g(this.b, this.c.f(), true, str);
            if (io3VarG.f()) {
                return;
            }
            if (ai1.a(io3VarG.b(), str) && ai1.a(w3.d(this.c.f()), str2)) {
                return;
            }
        }
        io3 io3Var = io3VarG;
        Exception excM = (bookmarkSyncMode == bookmarkSyncMode2 || bookmarkSyncMode == BookmarkSyncMode.PUSH) ? (Exception) p(new BookmarkSync$run$outcome$1(this, bookmarkSyncConflict, io3Var, str, bookmarkSyncMode, str2, sk1VarA, sk1VarA2)) : m(this, bookmarkSyncConflict, io3Var, str, bookmarkSyncMode, str2, sk1VarA, sk1VarA2, null);
        if (excM != null) {
            throw excM;
        }
    }

    public final Object p(y61 y61Var) throws Exception {
        long jE;
        final String str = this.b + ".lock";
        io3 io3VarF = this.a.f(str, this.c.e());
        final String strC = io3VarF.c() ? w3.c(this.c.h()) : null;
        boolean z = (strC == null || strC.length() == 0 || !ai1.a(this.c.readLock(), strC)) ? false : true;
        if (io3VarF.c() && !z) {
            if (!this.a.j() || io3VarF.e() > 0 || io3VarF.b() == null) {
                jE = io3VarF.e();
            } else {
                ho3 ho3VarO = this.a.o(str);
                jE = ho3VarO != null ? ho3VarO.a() : 0L;
            }
            if (jE <= 0 || w62.b() - jE < 900000) {
                throw new BookmarkLocked(jE <= 0);
            }
        }
        if (!z) {
            strC = "<html><body>" + w62.f() + "</body></html>";
        }
        if (!z) {
            w3.f(this.c.h(), strC);
        }
        r(this, str, io3VarF);
        AutoCloseable autoCloseable = new AutoCloseable() { // from class: gj
            @Override // java.lang.AutoCloseable
            public final void close() {
                BookmarkSync.g(this.c, str, strC);
            }
        };
        try {
            Object objG = this.c.g(120000L, new w61() { // from class: hj
                @Override // defpackage.w61
                public final Object invoke() {
                    return BookmarkSync.d(this.c, str, strC);
                }
            }, new w61() { // from class: ij
                @Override // defpackage.w61
                public final Object invoke() {
                    return BookmarkSync.e(this.c, str, strC);
                }
            }, y61Var);
            n7.a(autoCloseable, null);
            return objG;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                n7.a(autoCloseable, th);
                throw th2;
            }
        }
    }
}
