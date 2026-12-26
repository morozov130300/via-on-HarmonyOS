package com.tuyafeng.wormhole;

import com.tuyafeng.wormhole.a;
import defpackage.ai1;
import defpackage.d00;
import defpackage.iw2;
import defpackage.jw2;
import defpackage.ki;
import defpackage.li;
import defpackage.lz;
import defpackage.mz;
import defpackage.nq1;
import defpackage.py1;
import defpackage.pz;
import defpackage.r53;
import defpackage.sj;
import defpackage.t6;
import defpackage.tz;
import defpackage.vy1;
import defpackage.w62;
import defpackage.xe0;
import defpackage.y61;
import defpackage.zg3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final C0034a d = new C0034a(null);
    public long a;
    public final LinkedHashMap b;
    public final Map c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b implements Comparator {
        public b() {
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return d00.d(Integer.valueOf(((li) kotlin.collections.a.i(a.this.e(), ((li) obj).b())).c()), Integer.valueOf(((li) kotlin.collections.a.i(a.this.e(), ((li) obj2).b())).c()));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class c implements Comparator {
        public c() {
        }

        /* JADX WARN: Code duplicated, block: B:10:0x002f  */
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int iC;
            li liVar = (li) obj;
            li liVar2 = (li) a.this.e().get(liVar.b());
            int iC2 = Integer.MAX_VALUE;
            if (liVar2 == null) {
                iC = Integer.MAX_VALUE;
            } else {
                if (!ai1.a(liVar2.d(), liVar.d())) {
                    liVar2 = null;
                }
                if (liVar2 != null) {
                    iC = liVar2.c();
                } else {
                    iC = Integer.MAX_VALUE;
                }
            }
            Integer numValueOf = Integer.valueOf(iC);
            li liVar3 = (li) obj2;
            li liVar4 = (li) a.this.e().get(liVar3.b());
            if (liVar4 != null) {
                li liVar5 = ai1.a(liVar4.d(), liVar3.d()) ? liVar4 : null;
                if (liVar5 != null) {
                    iC2 = liVar5.c();
                }
            }
            return d00.d(numValueOf, Integer.valueOf(iC2));
        }
    }

    public a(List list, long j) {
        list.getClass();
        this.a = j;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            linkedHashMap.put(((li) obj).b(), obj);
        }
        this.b = linkedHashMap;
        this.c = new LinkedHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e5 A[LOOP:2: B:41:0x00e3->B:42:0x00e5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x0104  */
    /* JADX WARN: Code duplicated, block: B:51:0x0124  */
    /* JADX WARN: Code duplicated, block: B:53:0x0134  */
    /* JADX WARN: Code duplicated, block: B:80:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x013b A[SYNTHETIC] */
    public final void c(List list, a aVar, a aVar2, String str, boolean z, BookmarkSyncMode bookmarkSyncMode) {
        int i;
        LinkedHashSet linkedHashSet;
        int size;
        int i2;
        ArrayList arrayList;
        Iterator it;
        int size2;
        int i3;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            li liVar = (li) next;
            if ((liVar.i() == null ? 1 : 0) == z) {
                li liVar2 = (li) aVar2.b.get(liVar.b());
                if (ai1.a(liVar2 != null ? liVar2.d() : null, str)) {
                    arrayList2.add(next);
                }
            }
        }
        List listD0 = tz.d0(tz.X(arrayList2, aVar2.new b()));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : listD0) {
            li liVar3 = (li) aVar.b.get(((li) obj).b());
            if (ai1.a(liVar3 != null ? liVar3.d() : null, str)) {
                arrayList3.add(obj);
            }
        }
        if (bookmarkSyncMode != BookmarkSyncMode.PUSH) {
            List listG0 = tz.g0(arrayList3);
            if (!vy1.a(listG0) || !listG0.isEmpty()) {
                Iterator it3 = listG0.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Pair pair = (Pair) it3.next();
                        if (((li) kotlin.collections.a.i(aVar.b, ((li) pair.component1()).b())).c() > ((li) kotlin.collections.a.i(aVar.b, ((li) pair.component2()).b())).c()) {
                        }
                    } else if (arrayList3.size() > 1) {
                        linkedHashSet = new LinkedHashSet();
                        size = arrayList3.size();
                        i2 = 0;
                        while (i2 < size) {
                            Object obj2 = arrayList3.get(i2);
                            i2++;
                            linkedHashSet.add(((li) obj2).b());
                        }
                        arrayList = new ArrayList();
                        for (Object obj3 : list) {
                            if (linkedHashSet.contains(((li) obj3).b())) {
                                arrayList.add(obj3);
                            }
                        }
                        it = arrayList.iterator();
                        size2 = listD0.size();
                        for (i3 = 0; i3 < size2; i3++) {
                            if (linkedHashSet.contains(((li) listD0.get(i3)).b())) {
                                listD0.set(i3, it.next());
                            }
                        }
                    }
                }
            } else if (arrayList3.size() > 1) {
                linkedHashSet = new LinkedHashSet();
                size = arrayList3.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj4 = arrayList3.get(i2);
                    i2++;
                    linkedHashSet.add(((li) obj4).b());
                }
                arrayList = new ArrayList();
                while (r13.hasNext()) {
                    if (linkedHashSet.contains(((li) obj3).b())) {
                        arrayList.add(obj3);
                    }
                }
                it = arrayList.iterator();
                size2 = listD0.size();
                while (i3 < size2) {
                    if (linkedHashSet.contains(((li) listD0.get(i3)).b())) {
                        listD0.set(i3, it.next());
                    }
                }
            }
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it4 = listD0.iterator();
        while (it4.hasNext()) {
            linkedHashSet2.add(((li) it4.next()).b());
        }
        Iterator it5 = listD0.iterator();
        int size3 = list.size();
        for (i = 0; i < size3; i++) {
            if (linkedHashSet2.contains(((li) list.get(i)).b())) {
                Object next2 = it5.next();
                next2.getClass();
                list.set(i, next2);
            }
        }
    }

    public final ki d() {
        ki kiVar = new ki();
        Collection collectionValues = this.b.values();
        collectionValues.getClass();
        kiVar.c(tz.b0(collectionValues));
        kiVar.d(this.a);
        return kiVar;
    }

    public final LinkedHashMap e() {
        return this.b;
    }

    public final long f() {
        return this.a;
    }

    public final Map g() {
        Pair pairA = zg3.a("highestId", Long.valueOf(this.a));
        Collection<li> collectionValues = this.b.values();
        collectionValues.getClass();
        ArrayList arrayList = new ArrayList(mz.o(collectionValues, 10));
        for (li liVar : collectionValues) {
            Map mapC = nq1.c();
            mapC.put("uuid", liVar.b());
            mapC.put("id", liVar.e());
            mapC.put("parent", liVar.d());
            mapC.put("title", liVar.g());
            if (liVar.i() != null) {
                mapC.put("url", liVar.i());
            }
            mapC.put("order", Integer.valueOf(liVar.c()));
            mapC.put("created", Long.valueOf(liVar.a()));
            mapC.put("updated", Long.valueOf(liVar.h()));
            mapC.put("tags", liVar.f());
            arrayList.add(nq1.b(mapC));
        }
        return kotlin.collections.a.j(pairA, zg3.a("entries", arrayList));
    }

    public final void h(a aVar, a aVar2, a aVar3, BookmarkSyncMode bookmarkSyncMode) throws BookmarkMergeException {
        a aVar4 = this;
        Collection collectionValues = aVar4.b.values();
        collectionValues.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = collectionValues.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            li liVar = (li) next;
            String strD = aVar4.b.containsKey(liVar.d()) ? liVar.d() : "";
            Object arrayList = linkedHashMap.get(strD);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strD, arrayList);
            }
            ((List) arrayList).add(next);
        }
        t6 t6Var = new t6();
        t6Var.add("");
        int i = 0;
        while (!t6Var.isEmpty()) {
            String str = (String) t6Var.removeFirst();
            List list = (List) linkedHashMap.get(str);
            if (list != null) {
                if (list.size() > 1) {
                    pz.r(list, aVar3.new c());
                }
                if (bookmarkSyncMode != BookmarkSyncMode.PULL) {
                    aVar4.c(list, aVar, aVar2, str, true, bookmarkSyncMode);
                    aVar4 = this;
                    aVar4.c(list, aVar, aVar2, str, false, bookmarkSyncMode);
                }
                int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        lz.n();
                    }
                    li liVar2 = (li) obj;
                    LinkedHashMap linkedHashMap2 = aVar4.b;
                    String strB = liVar2.b();
                    li liVar3 = new li(liVar2.b(), str, liVar2.g(), liVar2.i(), i3, liVar2.a(), liVar2.h());
                    liVar3.j(liVar2.e());
                    liVar3.k(liVar2.f());
                    linkedHashMap2.put(strB, liVar3);
                    if (liVar2.i() == null) {
                        t6Var.add(liVar2.b());
                    }
                    i++;
                    i2 = i3;
                }
            }
        }
        if (i != aVar4.b.size()) {
            throw new BookmarkMergeException("Conflicting bookmark folder moves");
        }
    }

    public final boolean i(a aVar, boolean z) {
        aVar.getClass();
        if (this.b.size() != aVar.b.size()) {
            return false;
        }
        Collection<li> collectionValues = this.b.values();
        collectionValues.getClass();
        if (collectionValues.isEmpty()) {
            return true;
        }
        for (li liVar : collectionValues) {
            li liVar2 = (li) aVar.b.get(liVar.b());
            if (liVar2 == null || !d.j(liVar, liVar2) || liVar.c() != liVar2.c()) {
                return false;
            }
            if (z && (!ai1.a(liVar.e(), liVar2.e()) || !ai1.a(liVar.f(), liVar2.f()))) {
                return false;
            }
        }
        return true;
    }

    public final void j(long j) {
        this.a = j;
    }

    /* JADX INFO: renamed from: com.tuyafeng.wormhole.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class C0034a {
        public /* synthetic */ C0034a(xe0 xe0Var) {
            this();
        }

        public static Comparable a(li liVar) {
            liVar.getClass();
            return liVar.b();
        }

        public static Comparable b(li liVar) {
            liVar.getClass();
            return Integer.valueOf(liVar.c());
        }

        public static final Object g(boolean z, Object obj, Object obj2, Object obj3) {
            return (ai1.a(obj, obj2) || (z && !ai1.a(obj, obj3))) ? obj3 : obj2;
        }

        public static final String i(String str, li liVar) {
            StringBuilder sb;
            String strF;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append((char) 0);
            if (liVar.i() == null) {
                sb = new StringBuilder("folder\u0000");
                strF = liVar.g();
            } else {
                sb = new StringBuilder("bookmark\u0000");
                strF = sj.f(liVar.i());
            }
            sb.append(strF);
            sb2.append(sb.toString());
            return sb2.toString();
        }

        public final long d(String str) {
            int length = str.length();
            int i = -559038737;
            int i2 = 1103547991;
            for (int i3 = 0; i3 < length; i3++) {
                char cCharAt = str.charAt(i3);
                i = (i ^ cCharAt) * (-1640531535);
                i2 = (i2 ^ cCharAt) * 1597334677;
            }
            int i4 = (((i >>> 16) ^ i) * (-2048144789)) ^ (((i2 >>> 13) ^ i2) * (-1028477387));
            return -Math.max(1L, ((((long) ((((i4 >>> 13) ^ i4) * (-1028477387)) ^ (((i2 >>> 16) ^ i2) * (-2048144789)))) & 2097151) << 32) | (((long) i4) & 4294967295L));
        }

        public final a e(Object obj) {
            obj.getClass();
            Map map = (Map) obj;
            Object obj2 = map.get("entries");
            obj2.getClass();
            List list = (List) obj2;
            ArrayList arrayList = new ArrayList(mz.o(list, 10));
            for (Object obj3 : list) {
                obj3.getClass();
                Map map2 = (Map) obj3;
                Object obj4 = map2.get("uuid");
                obj4.getClass();
                Object obj5 = map2.get("parent");
                obj5.getClass();
                Object obj6 = map2.get("title");
                obj6.getClass();
                String str = (String) map2.get("url");
                Object obj7 = map2.get("order");
                obj7.getClass();
                int iIntValue = ((Number) obj7).intValue();
                Object obj8 = map2.get("created");
                obj8.getClass();
                long jLongValue = ((Number) obj8).longValue();
                Object obj9 = map2.get("updated");
                obj9.getClass();
                li liVar = new li((String) obj4, (String) obj5, (String) obj6, str, iIntValue, jLongValue, ((Number) obj9).longValue());
                Object obj10 = map2.get("id");
                obj10.getClass();
                liVar.j((String) obj10);
                Object obj11 = map2.get("tags");
                obj11.getClass();
                liVar.k((String) obj11);
                arrayList.add(liVar);
            }
            Object obj12 = map.get("highestId");
            obj12.getClass();
            a aVar = new a(arrayList, ((Number) obj12).longValue());
            if (aVar.e().size() == arrayList.size()) {
                return aVar;
            }
            py1.a("Duplicate bookmark UUID");
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:24:0x00a8  */
        public final a f(a aVar, a aVar2, a aVar3, BookmarkSyncMode bookmarkSyncMode) throws BookmarkMergeException {
            boolean z;
            String strValueOf;
            aVar.getClass();
            aVar2.getClass();
            aVar3.getClass();
            bookmarkSyncMode.getClass();
            a aVar4 = new a(null, Math.max(aVar.f(), aVar3.f()), 1, null);
            Set setKeySet = aVar3.e().keySet();
            setKeySet.getClass();
            Set setKeySet2 = aVar2.e().keySet();
            setKeySet2.getClass();
            for (String str : jw2.h(setKeySet, setKeySet2)) {
                li liVar = (li) aVar.e().get(str);
                li liVar2 = (li) aVar2.e().get(str);
                li liVar3 = (li) aVar3.e().get(str);
                if (bookmarkSyncMode == BookmarkSyncMode.PULL) {
                    liVar2 = liVar3;
                } else if (bookmarkSyncMode != BookmarkSyncMode.PUSH) {
                    if (liVar2 == null || liVar3 == null) {
                        liVar2 = liVar2 == null ? liVar3 : liVar2;
                        if (liVar2 == null || (bookmarkSyncMode == BookmarkSyncMode.SYNC && liVar != null && a.d.j(liVar, liVar2) && (liVar3 == null || ai1.a(liVar3.f(), liVar.f())))) {
                            liVar2 = null;
                        }
                    } else {
                        if (liVar == null) {
                            z = false;
                        } else if (liVar2.h() <= 0) {
                            z = false;
                        } else {
                            Long l = (Long) aVar3.c.get(str);
                            if ((l != null ? l.longValue() : 0L) > liVar2.h()) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        str = str;
                        liVar2 = new li(str, (String) g(z, liVar != null ? liVar.d() : null, liVar2.d(), liVar3.d()), (String) g(z, liVar != null ? liVar.g() : null, liVar2.g(), liVar3.g()), (String) g(z, liVar != null ? liVar.i() : null, liVar2.i(), liVar3.i()), (liVar == null || liVar2.c() == liVar.c()) ? liVar3.c() : liVar2.c(), liVar3.a(), Math.max(liVar2.h(), liVar3.h()));
                    }
                }
                if (liVar2 != null) {
                    if (liVar3 != null) {
                        liVar = liVar3;
                    }
                    li liVar4 = liVar2;
                    li liVar5 = new li(str, liVar4.d(), liVar4.g(), liVar4.i(), liVar4.c(), liVar4.a(), liVar4.h());
                    if (liVar == null || (strValueOf = liVar.e()) == null) {
                        if (aVar4.f() >= 9007199254740991L) {
                            py1.a("Bookmark ID range exhausted");
                            return null;
                        }
                        aVar4.j(aVar4.f() + 1);
                        strValueOf = String.valueOf(aVar4.f());
                    }
                    liVar5.j(strValueOf);
                    String strF = liVar != null ? liVar.f() : null;
                    if (strF == null) {
                        strF = "";
                    }
                    liVar5.k(strF);
                    aVar4.e().put(str, liVar5);
                }
            }
            aVar4.h(aVar, aVar2, aVar3, bookmarkSyncMode);
            return aVar4;
        }

        /* JADX WARN: Code duplicated, block: B:117:0x02c7 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:82:0x026c  */
        /* JADX WARN: Code duplicated, block: B:84:0x0273 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:85:0x0275  */
        /* JADX WARN: Code duplicated, block: B:86:0x027a  */
        /* JADX WARN: Code duplicated, block: B:89:0x0288  */
        /* JADX WARN: Code duplicated, block: B:90:0x028d  */
        /* JADX WARN: Code duplicated, block: B:93:0x02c0  */
        /* JADX WARN: Multi-variable type inference failed */
        public final a h(ki kiVar, a aVar, a aVar2, a aVar3, boolean z, long j) {
            long j2;
            long jA;
            long j3;
            long jH;
            long jH2;
            String str;
            kiVar.getClass();
            aVar.getClass();
            aVar2.getClass();
            aVar3.getClass();
            a aVar4 = new a(null, Math.max(kiVar.b(), aVar.f()), 1, null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = lz.k(aVar, aVar3).iterator();
            while (it.hasNext()) {
                for (Object obj : ((a) it.next()).e().values()) {
                    obj.getClass();
                    li liVar = (li) obj;
                    linkedHashMap.put(liVar.e(), liVar.b());
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (z) {
                Set setE0 = tz.e0(linkedHashMap.values());
                Collection collectionValues = aVar2.e().values();
                collectionValues.getClass();
                for (li liVar2 : tz.X(collectionValues, d00.b(new y61() { // from class: pj
                    @Override // defpackage.y61
                    public final Object invoke(Object obj2) {
                        return a.C0034a.b((li) obj2);
                    }
                }, new y61() { // from class: qj
                    @Override // defpackage.y61
                    public final Object invoke(Object obj2) {
                        return a.C0034a.a((li) obj2);
                    }
                }))) {
                    if (!setE0.contains(liVar2.b())) {
                        String strI = i(liVar2.d(), liVar2);
                        Object t6Var = linkedHashMap2.get(strI);
                        if (t6Var == null) {
                            t6Var = new t6();
                            linkedHashMap2.put(strI, t6Var);
                        }
                        ((t6) t6Var).add(liVar2.b());
                    }
                }
            }
            Set setE = iw2.e("0");
            Iterator it2 = kiVar.a().iterator();
            while (true) {
                a aVar5 = null;
                if (!it2.hasNext()) {
                    Map mapL = kotlin.collections.a.l(zg3.a("", ""));
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    long jB = w62.b() / 1000;
                    for (li liVar3 : kiVar.a()) {
                        Object obj2 = mapL.get(liVar3.d());
                        if (obj2 == null) {
                            a aVar6 = aVar5;
                            py1.a("Missing bookmark parent");
                            return aVar6;
                        }
                        String str2 = (String) obj2;
                        String strE = liVar3.e();
                        if (strE.length() == 0) {
                            if (liVar3.i() == null) {
                                str = "folder\u0000" + (str2.length() == 0 ? "0" : ((li) kotlin.collections.a.i(aVar4.e(), str2)).e()) + (char) 0 + liVar3.g();
                            } else {
                                str = "bookmark\u0000" + sj.f(liVar3.i());
                            }
                            Integer num = (Integer) linkedHashMap3.get(str);
                            int iIntValue = num != null ? num.intValue() : 0;
                            linkedHashMap3.put(str, Integer.valueOf(iIntValue + 1));
                            long jD = a.d.d(str + (char) 0 + iIntValue);
                            while (!setE.add(String.valueOf(jD))) {
                                jD = jD == -9007199254740991L ? -1L : jD - 1;
                            }
                            strE = String.valueOf(jD);
                        } else {
                            aVar5 = aVar5;
                        }
                        String str3 = strE;
                        Object objF = (String) linkedHashMap.get(str3);
                        if (objF == null) {
                            t6 t6Var2 = (t6) linkedHashMap2.get(i(str2, liVar3));
                            objF = t6Var2 != null ? (String) t6Var2.t() : aVar5;
                            if (objF == null) {
                                objF = w62.f();
                            }
                        }
                        String str4 = objF;
                        li liVar4 = (li) aVar.e().get(str4);
                        if (liVar4 == null) {
                            liVar4 = (li) aVar2.e().get(str4);
                        }
                        if (liVar3.a() != 0) {
                            jA = liVar3.a();
                        } else {
                            if (liVar4 != null) {
                                jA = liVar4.a();
                            } else {
                                j2 = jB;
                            }
                            if (liVar3.h() > 0) {
                                jH = liVar3.h();
                            } else {
                                if (liVar4 != null) {
                                    jH = liVar4.h();
                                } else {
                                    j3 = j2;
                                }
                                Map map = aVar4.c;
                                if (liVar3.h() > 0) {
                                    jH2 = liVar3.h();
                                } else {
                                    jH2 = j;
                                }
                                map.put(str4, Long.valueOf(jH2));
                                LinkedHashMap linkedHashMapE = aVar4.e();
                                li liVar5 = new li(str4, str2, liVar3.g(), liVar3.i(), liVar3.c(), j2, j3);
                                liVar5.j(str3);
                                liVar5.k(liVar3.f());
                                linkedHashMapE.put(str4, liVar5);
                                if (liVar3.i() == null) {
                                    mapL.put(liVar3.b(), str4);
                                }
                                aVar5 = aVar5;
                                aVar4 = aVar4;
                            }
                            j3 = jH;
                            Map map2 = aVar4.c;
                            if (liVar3.h() > 0) {
                                jH2 = liVar3.h();
                            } else {
                                jH2 = j;
                            }
                            map2.put(str4, Long.valueOf(jH2));
                            LinkedHashMap linkedHashMapE2 = aVar4.e();
                            li liVar6 = new li(str4, str2, liVar3.g(), liVar3.i(), liVar3.c(), j2, j3);
                            liVar6.j(str3);
                            liVar6.k(liVar3.f());
                            linkedHashMapE2.put(str4, liVar6);
                            if (liVar3.i() == null) {
                                mapL.put(liVar3.b(), str4);
                            }
                            aVar5 = aVar5;
                            aVar4 = aVar4;
                        }
                        j2 = jA;
                        if (liVar3.h() > 0) {
                            jH = liVar3.h();
                        } else {
                            if (liVar4 != null) {
                                jH = liVar4.h();
                            } else {
                                j3 = j2;
                            }
                            Map map3 = aVar4.c;
                            if (liVar3.h() > 0) {
                                jH2 = liVar3.h();
                            } else {
                                jH2 = j;
                            }
                            map3.put(str4, Long.valueOf(jH2));
                            LinkedHashMap linkedHashMapE3 = aVar4.e();
                            li liVar7 = new li(str4, str2, liVar3.g(), liVar3.i(), liVar3.c(), j2, j3);
                            liVar7.j(str3);
                            liVar7.k(liVar3.f());
                            linkedHashMapE3.put(str4, liVar7);
                            if (liVar3.i() == null) {
                                mapL.put(liVar3.b(), str4);
                            }
                            aVar5 = aVar5;
                            aVar4 = aVar4;
                        }
                        j3 = jH;
                        Map map4 = aVar4.c;
                        if (liVar3.h() > 0) {
                            jH2 = liVar3.h();
                        } else {
                            jH2 = j;
                        }
                        map4.put(str4, Long.valueOf(jH2));
                        LinkedHashMap linkedHashMapE4 = aVar4.e();
                        li liVar8 = new li(str4, str2, liVar3.g(), liVar3.i(), liVar3.c(), j2, j3);
                        liVar8.j(str3);
                        liVar8.k(liVar3.f());
                        linkedHashMapE4.put(str4, liVar8);
                        if (liVar3.i() == null) {
                            mapL.put(liVar3.b(), str4);
                        }
                        aVar5 = aVar5;
                        aVar4 = aVar4;
                    }
                    return aVar4;
                }
                li liVar9 = (li) it2.next();
                if (liVar9.e().length() != 0) {
                    if (!setE.add(liVar9.e())) {
                        py1.a("Duplicate remote bookmark ID");
                        return null;
                    }
                    Long lM = r53.m(liVar9.e());
                    if (lM != null) {
                        aVar4.j(Math.max(aVar4.f(), lM.longValue()));
                    }
                }
            }
        }

        public final boolean j(li liVar, li liVar2) {
            return ai1.a(liVar.g(), liVar2.g()) && ai1.a(liVar.i(), liVar2.i()) && ai1.a(liVar.d(), liVar2.d()) && liVar.a() == liVar2.a() && liVar.h() == liVar2.h();
        }

        public C0034a() {
        }
    }

    public /* synthetic */ a(List list, long j, int i, xe0 xe0Var) {
        this((i & 1) != 0 ? lz.h() : list, (i & 2) != 0 ? 0L : j);
    }
}
