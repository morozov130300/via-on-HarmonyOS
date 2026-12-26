package defpackage;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class bg4 extends wb4 implements RandomAccess, jf4, ug4 {
    public static final bg4 n = new bg4(new long[0], 0, false);
    public long[] e;
    public int m;

    public bg4(long[] jArr, int i, boolean z) {
        super(z);
        this.e = jArr;
        this.m = i;
    }

    public static bg4 f() {
        return n;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        long jLongValue = ((Long) obj).longValue();
        c();
        if (i < 0 || i > (i2 = this.m)) {
            throw new IndexOutOfBoundsException(h(i));
        }
        long[] jArr = this.e;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i + 1, i2 - i);
        } else {
            long[] jArr2 = new long[((i2 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.e, i, jArr2, i + 1, this.m - i);
            this.e = jArr2;
        }
        this.e[i] = jLongValue;
        this.m++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.wb4, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        c();
        Charset charset = nf4.a;
        collection.getClass();
        if (!(collection instanceof bg4)) {
            return super.addAll(collection);
        }
        bg4 bg4Var = (bg4) collection;
        int i = bg4Var.m;
        if (i == 0) {
            return false;
        }
        int i2 = this.m;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArrCopyOf = this.e;
        if (i3 > jArrCopyOf.length) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i3);
            this.e = jArrCopyOf;
        }
        System.arraycopy(bg4Var.e, 0, jArrCopyOf, this.m, bg4Var.m);
        this.m = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.wb4, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bg4)) {
            return super.equals(obj);
        }
        bg4 bg4Var = (bg4) obj;
        if (this.m != bg4Var.m) {
            return false;
        }
        long[] jArr = bg4Var.e;
        for (int i = 0; i < this.m; i++) {
            if (this.e[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    public final void g(long j) {
        c();
        int i = this.m;
        long[] jArr = this.e;
        if (i == jArr.length) {
            long[] jArr2 = new long[((i * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            this.e = jArr2;
            jArr = jArr2;
        }
        int i2 = this.m;
        this.m = i2 + 1;
        jArr[i2] = j;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        k(i);
        return Long.valueOf(this.e[i]);
    }

    public final String h(int i) {
        return "Index:" + i + ", Size:" + this.m;
    }

    @Override // defpackage.wb4, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.m; i2++) {
            long j = this.e[i2];
            Charset charset = nf4.a;
            i = (i * 31) + ((int) (j ^ (j >>> 32)));
        }
        return i;
    }

    @Override // defpackage.jf4
    public final long i(int i) {
        k(i);
        return this.e[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i = this.m;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.e[i2] == jLongValue) {
                return i2;
            }
        }
        return -1;
    }

    public final void k(int i) {
        if (i < 0 || i >= this.m) {
            throw new IndexOutOfBoundsException(h(i));
        }
    }

    @Override // defpackage.lf4
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final jf4 j(int i) {
        if (i >= this.m) {
            return new bg4(Arrays.copyOf(this.e, i), this.m, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.wb4, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        c();
        k(i);
        long[] jArr = this.e;
        long j = jArr[i];
        int i2 = this.m;
        if (i < i2 - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (i2 - i) - 1);
        }
        this.m--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        c();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.e;
        System.arraycopy(jArr, i2, jArr, i, this.m - i2);
        this.m -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        c();
        k(i);
        long[] jArr = this.e;
        long j = jArr[i];
        jArr[i] = jLongValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.m;
    }

    @Override // defpackage.wb4, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        g(((Long) obj).longValue());
        return true;
    }
}
