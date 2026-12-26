package defpackage;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class af4 extends wb4 implements RandomAccess, hf4, ug4 {
    public static final af4 n = new af4(new int[0], 0, false);
    public int[] e;
    public int m;

    public af4(int[] iArr, int i, boolean z) {
        super(z);
        this.e = iArr;
        this.m = i;
    }

    public static af4 g() {
        return n;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        int iIntValue = ((Integer) obj).intValue();
        c();
        if (i < 0 || i > (i2 = this.m)) {
            throw new IndexOutOfBoundsException(k(i));
        }
        int[] iArr = this.e;
        if (i2 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i + 1, i2 - i);
        } else {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.e, i, iArr2, i + 1, this.m - i);
            this.e = iArr2;
        }
        this.e[i] = iIntValue;
        this.m++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.wb4, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        c();
        Charset charset = nf4.a;
        collection.getClass();
        if (!(collection instanceof af4)) {
            return super.addAll(collection);
        }
        af4 af4Var = (af4) collection;
        int i = af4Var.m;
        if (i == 0) {
            return false;
        }
        int i2 = this.m;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArrCopyOf = this.e;
        if (i3 > iArrCopyOf.length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i3);
            this.e = iArrCopyOf;
        }
        System.arraycopy(af4Var.e, 0, iArrCopyOf, this.m, af4Var.m);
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
        if (!(obj instanceof af4)) {
            return super.equals(obj);
        }
        af4 af4Var = (af4) obj;
        if (this.m != af4Var.m) {
            return false;
        }
        int[] iArr = af4Var.e;
        for (int i = 0; i < this.m; i++) {
            if (this.e[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    public final int f(int i) {
        n(i);
        return this.e[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        n(i);
        return Integer.valueOf(this.e[i]);
    }

    public final void h(int i) {
        c();
        int i2 = this.m;
        int[] iArr = this.e;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.e = iArr2;
            iArr = iArr2;
        }
        int i3 = this.m;
        this.m = i3 + 1;
        iArr[i3] = i;
    }

    @Override // defpackage.wb4, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.m; i2++) {
            i = (i * 31) + this.e[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i = this.m;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.e[i2] == iIntValue) {
                return i2;
            }
        }
        return -1;
    }

    public final String k(int i) {
        return "Index:" + i + ", Size:" + this.m;
    }

    public final void n(int i) {
        if (i < 0 || i >= this.m) {
            throw new IndexOutOfBoundsException(k(i));
        }
    }

    @Override // defpackage.lf4
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final hf4 j(int i) {
        if (i >= this.m) {
            return new af4(Arrays.copyOf(this.e, i), this.m, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.wb4, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        c();
        n(i);
        int[] iArr = this.e;
        int i2 = iArr[i];
        int i3 = this.m;
        if (i < i3 - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i3 - i) - 1);
        }
        this.m--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        c();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.e;
        System.arraycopy(iArr, i2, iArr, i, this.m - i2);
        this.m -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        c();
        n(i);
        int[] iArr = this.e;
        int i2 = iArr[i];
        iArr[i] = iIntValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.m;
    }

    @Override // defpackage.wb4, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        h(((Integer) obj).intValue());
        return true;
    }
}
