package kotlin.collections;

import defpackage.mq1;
import defpackage.nq1;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends nq1 {
    public static Map h() {
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        emptyMap.getClass();
        return emptyMap;
    }

    public static Object i(Map map, Object obj) {
        map.getClass();
        return mq1.a(map, obj);
    }

    public static Map j(Pair... pairArr) {
        pairArr.getClass();
        return pairArr.length > 0 ? t(pairArr, new LinkedHashMap(nq1.e(pairArr.length))) : h();
    }

    public static Map k(Map map, Object obj) {
        map.getClass();
        Map mapU = u(map);
        mapU.remove(obj);
        return m(mapU);
    }

    public static Map l(Pair... pairArr) {
        pairArr.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(nq1.e(pairArr.length));
        p(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static final Map m(Map map) {
        map.getClass();
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : nq1.g(map);
        }
        return h();
    }

    public static Map n(Map map, Pair pair) {
        map.getClass();
        pair.getClass();
        if (map.isEmpty()) {
            return nq1.f(pair);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(pair.getFirst(), pair.getSecond());
        return linkedHashMap;
    }

    public static final void o(Map map, Iterable iterable) {
        map.getClass();
        iterable.getClass();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            map.put(pair.component1(), pair.component2());
        }
    }

    public static final void p(Map map, Pair[] pairArr) {
        map.getClass();
        pairArr.getClass();
        for (Pair pair : pairArr) {
            map.put(pair.component1(), pair.component2());
        }
    }

    public static Map q(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            return m(r(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return h();
        }
        if (size != 1) {
            return r(iterable, new LinkedHashMap(nq1.e(collection.size())));
        }
        return nq1.f((Pair) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
    }

    public static final Map r(Iterable iterable, Map map) {
        iterable.getClass();
        map.getClass();
        o(map, iterable);
        return map;
    }

    public static Map s(Map map) {
        map.getClass();
        int size = map.size();
        if (size != 0) {
            return size != 1 ? u(map) : nq1.g(map);
        }
        return h();
    }

    public static final Map t(Pair[] pairArr, Map map) {
        pairArr.getClass();
        map.getClass();
        p(map, pairArr);
        return map;
    }

    public static Map u(Map map) {
        map.getClass();
        return new LinkedHashMap(map);
    }
}
