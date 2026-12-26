package kotlin.collections.builders;

import defpackage.ai1;
import defpackage.jm1;
import defpackage.t;
import defpackage.tc2;
import defpackage.xe0;
import defpackage.xu;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class MapBuilder<K, V> implements Map<K, V>, Serializable {
    public static final a Companion = new a(null);
    public static final MapBuilder c;
    private kotlin.collections.builders.a entriesView;
    private int[] hashArray;
    private int hashShift;
    private boolean isReadOnly;
    private K[] keysArray;
    private kotlin.collections.builders.b keysView;
    private int length;
    private int maxProbeDistance;
    private int modCount;
    private int[] presenceArray;
    private int size;
    private V[] valuesArray;
    private kotlin.collections.builders.c valuesView;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends d implements Iterator {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(MapBuilder mapBuilder) {
            super(mapBuilder);
            mapBuilder.getClass();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public c next() {
            a();
            if (b() >= d().length) {
                throw new NoSuchElementException();
            }
            int iB = b();
            f(iB + 1);
            g(iB);
            c cVar = new c(d(), c());
            e();
            return cVar;
        }

        public final void i(StringBuilder sb) {
            sb.getClass();
            if (b() >= d().length) {
                throw new NoSuchElementException();
            }
            int iB = b();
            f(iB + 1);
            g(iB);
            Object obj = d().keysArray[c()];
            if (obj == d()) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = d().valuesArray;
            objArr.getClass();
            Object obj2 = objArr[c()];
            if (obj2 == d()) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            e();
        }

        public final int j() {
            if (b() >= d().length) {
                throw new NoSuchElementException();
            }
            int iB = b();
            f(iB + 1);
            g(iB);
            Object obj = d().keysArray[c()];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = d().valuesArray;
            objArr.getClass();
            Object obj2 = objArr[c()];
            int iHashCode2 = iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
            e();
            return iHashCode2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class c implements Map.Entry {
        public final MapBuilder c;
        public final int e;
        public final int m;

        public c(MapBuilder mapBuilder, int i) {
            mapBuilder.getClass();
            this.c = mapBuilder;
            this.e = i;
            this.m = mapBuilder.modCount;
        }

        public final void a() {
            if (this.c.modCount != this.m) {
                throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
            }
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return ai1.a(entry.getKey(), getKey()) && ai1.a(entry.getValue(), getValue());
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            a();
            return this.c.keysArray[this.e];
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            a();
            Object[] objArr = this.c.valuesArray;
            objArr.getClass();
            return objArr[this.e];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object key = getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            Object value = getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            a();
            this.c.checkIsMutable$kotlin_stdlib();
            Object[] objArrA = this.c.a();
            int i = this.e;
            Object obj2 = objArrA[i];
            objArrA[i] = obj;
            return obj2;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(getKey());
            sb.append('=');
            sb.append(getValue());
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class d {
        public final MapBuilder c;
        public int e;
        public int m;
        public int n;

        public d(MapBuilder mapBuilder) {
            mapBuilder.getClass();
            this.c = mapBuilder;
            this.m = -1;
            this.n = mapBuilder.modCount;
            e();
        }

        public final void a() {
            if (this.c.modCount != this.n) {
                throw new ConcurrentModificationException();
            }
        }

        public final int b() {
            return this.e;
        }

        public final int c() {
            return this.m;
        }

        public final MapBuilder d() {
            return this.c;
        }

        public final void e() {
            while (this.e < this.c.length) {
                int[] iArr = this.c.presenceArray;
                int i = this.e;
                if (iArr[i] >= 0) {
                    return;
                } else {
                    this.e = i + 1;
                }
            }
        }

        public final void f(int i) {
            this.e = i;
        }

        public final void g(int i) {
            this.m = i;
        }

        public final boolean hasNext() {
            return this.e < this.c.length;
        }

        public final void remove() {
            a();
            if (this.m == -1) {
                xu.a("Call next() before removing element from the iterator.");
                return;
            }
            this.c.checkIsMutable$kotlin_stdlib();
            this.c.p(this.m);
            this.m = -1;
            this.n = this.c.modCount;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class e extends d implements Iterator {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(MapBuilder mapBuilder) {
            super(mapBuilder);
            mapBuilder.getClass();
        }

        @Override // java.util.Iterator
        public Object next() {
            a();
            if (b() >= d().length) {
                throw new NoSuchElementException();
            }
            int iB = b();
            f(iB + 1);
            g(iB);
            Object obj = d().keysArray[c()];
            e();
            return obj;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class f extends d implements Iterator {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(MapBuilder mapBuilder) {
            super(mapBuilder);
            mapBuilder.getClass();
        }

        @Override // java.util.Iterator
        public Object next() {
            a();
            if (b() >= d().length) {
                throw new NoSuchElementException();
            }
            int iB = b();
            f(iB + 1);
            g(iB);
            Object[] objArr = d().valuesArray;
            objArr.getClass();
            Object obj = objArr[c()];
            e();
            return obj;
        }
    }

    static {
        MapBuilder mapBuilder = new MapBuilder(0);
        mapBuilder.isReadOnly = true;
        c = mapBuilder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MapBuilder(Object[] objArr, Object[] objArr2, int[] iArr, int[] iArr2, int i, int i2) {
        this.keysArray = objArr;
        this.valuesArray = objArr2;
        this.presenceArray = iArr;
        this.hashArray = iArr2;
        this.maxProbeDistance = i;
        this.length = i2;
        this.hashShift = Companion.d(i());
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.isReadOnly) {
            return new SerializedMap(this);
        }
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    public final Object[] a() {
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            return vArr;
        }
        V[] vArr2 = (V[]) jm1.d(getCapacity$kotlin_stdlib());
        this.valuesArray = vArr2;
        return vArr2;
    }

    public final int addKey$kotlin_stdlib(K k) {
        checkIsMutable$kotlin_stdlib();
        while (true) {
            int iJ = j(k);
            int iB = tc2.b(this.maxProbeDistance * 2, i() / 2);
            int i = 0;
            while (true) {
                int i2 = this.hashArray[iJ];
                if (i2 <= 0) {
                    if (this.length >= getCapacity$kotlin_stdlib()) {
                        f(1);
                        break;
                    }
                    int i3 = this.length;
                    int i4 = i3 + 1;
                    this.length = i4;
                    this.keysArray[i3] = k;
                    this.presenceArray[i3] = iJ;
                    this.hashArray[iJ] = i4;
                    this.size = size() + 1;
                    n();
                    if (i > this.maxProbeDistance) {
                        this.maxProbeDistance = i;
                    }
                    return i3;
                }
                if (ai1.a(this.keysArray[i2 - 1], k)) {
                    return -i2;
                }
                i++;
                if (i > iB) {
                    o(i() * 2);
                    break;
                }
                iJ = iJ == 0 ? i() - 1 : iJ - 1;
            }
        }
    }

    public final void b(boolean z) {
        int i;
        V[] vArr = this.valuesArray;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.length;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.presenceArray;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                K[] kArr = this.keysArray;
                kArr[i3] = kArr[i2];
                if (vArr != null) {
                    vArr[i3] = vArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.hashArray[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        jm1.g(this.keysArray, i3, i);
        if (vArr != null) {
            jm1.g(vArr, i3, this.length);
        }
        this.length = i3;
    }

    public final Map<K, V> build() {
        checkIsMutable$kotlin_stdlib();
        this.isReadOnly = true;
        if (size() > 0) {
            return this;
        }
        MapBuilder mapBuilder = c;
        mapBuilder.getClass();
        return mapBuilder;
    }

    public final void checkIsMutable$kotlin_stdlib() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public void clear() {
        checkIsMutable$kotlin_stdlib();
        int i = this.length - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.presenceArray;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.hashArray[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        jm1.g(this.keysArray, 0, this.length);
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            jm1.g(vArr, 0, this.length);
        }
        this.size = 0;
        this.length = 0;
        n();
    }

    public final boolean containsAllEntries$kotlin_stdlib(Collection<?> collection) {
        collection.getClass();
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!containsEntry$kotlin_stdlib((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean containsEntry$kotlin_stdlib(Map.Entry<? extends K, ? extends V> entry) {
        entry.getClass();
        int iG = g(entry.getKey());
        if (iG < 0) {
            return false;
        }
        V[] vArr = this.valuesArray;
        vArr.getClass();
        return ai1.a(vArr[iG], entry.getValue());
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return g(obj) >= 0;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return h(obj) >= 0;
    }

    public final boolean d(Map map) {
        return size() == map.size() && containsAllEntries$kotlin_stdlib(map.entrySet());
    }

    public final void e(int i) {
        if (i < 0) {
            throw new OutOfMemoryError();
        }
        if (i > getCapacity$kotlin_stdlib()) {
            int iE = t.Companion.e(getCapacity$kotlin_stdlib(), i);
            this.keysArray = (K[]) jm1.e(this.keysArray, iE);
            V[] vArr = this.valuesArray;
            this.valuesArray = vArr != null ? (V[]) jm1.e(vArr, iE) : null;
            this.presenceArray = Arrays.copyOf(this.presenceArray, iE);
            int iC = Companion.c(iE);
            if (iC > i()) {
                o(iC);
            }
        }
    }

    public final b entriesIterator$kotlin_stdlib() {
        return new b(this);
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return getEntries();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof Map) && d((Map) obj);
        }
        return true;
    }

    public final void f(int i) {
        if (r(i)) {
            b(true);
        } else {
            e(this.length + i);
        }
    }

    public final int g(Object obj) {
        int iJ = j(obj);
        int i = this.maxProbeDistance;
        while (true) {
            int i2 = this.hashArray[iJ];
            if (i2 == 0) {
                return -1;
            }
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (ai1.a(this.keysArray[i3], obj)) {
                    return i3;
                }
            }
            i--;
            if (i < 0) {
                return -1;
            }
            iJ = iJ == 0 ? i() - 1 : iJ - 1;
        }
    }

    @Override // java.util.Map
    public V get(Object obj) {
        int iG = g(obj);
        if (iG < 0) {
            return null;
        }
        V[] vArr = this.valuesArray;
        vArr.getClass();
        return vArr[iG];
    }

    public final int getCapacity$kotlin_stdlib() {
        return this.keysArray.length;
    }

    public Set<Map.Entry<K, V>> getEntries() {
        kotlin.collections.builders.a aVar = this.entriesView;
        if (aVar != null) {
            return aVar;
        }
        kotlin.collections.builders.a aVar2 = new kotlin.collections.builders.a(this);
        this.entriesView = aVar2;
        return aVar2;
    }

    public Set<K> getKeys() {
        kotlin.collections.builders.b bVar = this.keysView;
        if (bVar != null) {
            return bVar;
        }
        kotlin.collections.builders.b bVar2 = new kotlin.collections.builders.b(this);
        this.keysView = bVar2;
        return bVar2;
    }

    public int getSize() {
        return this.size;
    }

    public Collection<V> getValues() {
        kotlin.collections.builders.c cVar = this.valuesView;
        if (cVar != null) {
            return cVar;
        }
        kotlin.collections.builders.c cVar2 = new kotlin.collections.builders.c(this);
        this.valuesView = cVar2;
        return cVar2;
    }

    public final int h(Object obj) {
        int i = this.length;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.presenceArray[i] >= 0) {
                V[] vArr = this.valuesArray;
                vArr.getClass();
                if (ai1.a(vArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    @Override // java.util.Map
    public int hashCode() {
        b bVarEntriesIterator$kotlin_stdlib = entriesIterator$kotlin_stdlib();
        int iJ = 0;
        while (bVarEntriesIterator$kotlin_stdlib.hasNext()) {
            iJ += bVarEntriesIterator$kotlin_stdlib.j();
        }
        return iJ;
    }

    public final int i() {
        return this.hashArray.length;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    public final boolean isReadOnly$kotlin_stdlib() {
        return this.isReadOnly;
    }

    public final int j(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.hashShift;
    }

    public final boolean k(Collection collection) {
        boolean z = false;
        if (collection.isEmpty()) {
            return false;
        }
        f(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (l((Map.Entry) it.next())) {
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return getKeys();
    }

    public final e keysIterator$kotlin_stdlib() {
        return new e(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean l(Map.Entry entry) {
        int iAddKey$kotlin_stdlib = addKey$kotlin_stdlib(entry.getKey());
        Object[] objArrA = a();
        if (iAddKey$kotlin_stdlib >= 0) {
            objArrA[iAddKey$kotlin_stdlib] = entry.getValue();
            return true;
        }
        int i = (-iAddKey$kotlin_stdlib) - 1;
        if (ai1.a(entry.getValue(), objArrA[i])) {
            return false;
        }
        objArrA[i] = entry.getValue();
        return true;
    }

    public final boolean m(int i) {
        int iJ = j(this.keysArray[i]);
        int i2 = this.maxProbeDistance;
        while (true) {
            int[] iArr = this.hashArray;
            if (iArr[iJ] == 0) {
                iArr[iJ] = i + 1;
                this.presenceArray[i] = iJ;
                return true;
            }
            i2--;
            if (i2 < 0) {
                return false;
            }
            iJ = iJ == 0 ? i() - 1 : iJ - 1;
        }
    }

    public final void n() {
        this.modCount++;
    }

    public final void o(int i) {
        n();
        int i2 = 0;
        if (this.length > size()) {
            b(false);
        }
        this.hashArray = new int[i];
        this.hashShift = Companion.d(i);
        while (i2 < this.length) {
            int i3 = i2 + 1;
            if (!m(i2)) {
                xu.a("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                return;
            }
            i2 = i3;
        }
    }

    public final void p(int i) {
        jm1.f(this.keysArray, i);
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            jm1.f(vArr, i);
        }
        q(this.presenceArray[i]);
        this.presenceArray[i] = -1;
        this.size = size() - 1;
        n();
    }

    @Override // java.util.Map
    public V put(K k, V v) {
        checkIsMutable$kotlin_stdlib();
        int iAddKey$kotlin_stdlib = addKey$kotlin_stdlib(k);
        Object[] objArrA = a();
        if (iAddKey$kotlin_stdlib >= 0) {
            objArrA[iAddKey$kotlin_stdlib] = v;
            return null;
        }
        int i = (-iAddKey$kotlin_stdlib) - 1;
        V v2 = (V) objArrA[i];
        objArrA[i] = v;
        return v2;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        map.getClass();
        checkIsMutable$kotlin_stdlib();
        k(map.entrySet());
    }

    public final void q(int i) {
        int iB = tc2.b(this.maxProbeDistance * 2, i() / 2);
        int i2 = 0;
        int i3 = i;
        do {
            i = i == 0 ? i() - 1 : i - 1;
            i2++;
            int i4 = this.maxProbeDistance;
            int[] iArr = this.hashArray;
            if (i2 > i4) {
                iArr[i3] = 0;
                return;
            }
            int i5 = iArr[i];
            if (i5 == 0) {
                iArr[i3] = 0;
                return;
            }
            if (i5 < 0) {
                iArr[i3] = -1;
            } else {
                int i6 = i5 - 1;
                if (((j(this.keysArray[i6]) - i) & (i() - 1)) >= i2) {
                    this.hashArray[i3] = i5;
                    this.presenceArray[i6] = i3;
                }
                iB--;
            }
            i3 = i;
            i2 = 0;
            iB--;
        } while (iB >= 0);
        this.hashArray[i3] = -1;
    }

    public final boolean r(int i) {
        int capacity$kotlin_stdlib = getCapacity$kotlin_stdlib();
        int i2 = this.length;
        int i3 = capacity$kotlin_stdlib - i2;
        int size = i2 - size();
        return i3 < i && i3 + size >= i && size >= getCapacity$kotlin_stdlib() / 4;
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        checkIsMutable$kotlin_stdlib();
        int iG = g(obj);
        if (iG < 0) {
            return null;
        }
        V[] vArr = this.valuesArray;
        vArr.getClass();
        V v = vArr[iG];
        p(iG);
        return v;
    }

    public final boolean removeEntry$kotlin_stdlib(Map.Entry<? extends K, ? extends V> entry) {
        entry.getClass();
        checkIsMutable$kotlin_stdlib();
        int iG = g(entry.getKey());
        if (iG < 0) {
            return false;
        }
        V[] vArr = this.valuesArray;
        vArr.getClass();
        if (!ai1.a(vArr[iG], entry.getValue())) {
            return false;
        }
        p(iG);
        return true;
    }

    public final boolean removeKey$kotlin_stdlib(K k) {
        checkIsMutable$kotlin_stdlib();
        int iG = g(k);
        if (iG < 0) {
            return false;
        }
        p(iG);
        return true;
    }

    public final boolean removeValue$kotlin_stdlib(V v) {
        checkIsMutable$kotlin_stdlib();
        int iH = h(v);
        if (iH < 0) {
            return false;
        }
        p(iH);
        return true;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((size() * 3) + 2);
        sb.append("{");
        b bVarEntriesIterator$kotlin_stdlib = entriesIterator$kotlin_stdlib();
        int i = 0;
        while (bVarEntriesIterator$kotlin_stdlib.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            bVarEntriesIterator$kotlin_stdlib.i(sb);
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return getValues();
    }

    public final f valuesIterator$kotlin_stdlib() {
        return new f(this);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public /* synthetic */ a(xe0 xe0Var) {
            this();
        }

        public final int c(int i) {
            return Integer.highestOneBit(tc2.a(i, 1) * 3);
        }

        public final int d(int i) {
            return Integer.numberOfLeadingZeros(i) + 1;
        }

        public final MapBuilder e() {
            return MapBuilder.c;
        }

        public a() {
        }
    }

    public MapBuilder() {
        this(8);
    }

    public MapBuilder(int i) {
        this(jm1.d(i), null, new int[i], new int[Companion.c(i)], 2, 0);
    }
}
