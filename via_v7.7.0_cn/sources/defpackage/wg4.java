package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class wg4 extends wb4 implements RandomAccess {
    public static final wg4 n = new wg4(new Object[0], 0, false);
    public Object[] e;
    public int m;

    public wg4(Object[] objArr, int i, boolean z) {
        super(z);
        this.e = objArr;
        this.m = i;
    }

    public static wg4 f() {
        return n;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        c();
        if (i < 0 || i > (i2 = this.m)) {
            throw new IndexOutOfBoundsException(g(i));
        }
        Object[] objArr = this.e;
        if (i2 < objArr.length) {
            System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
        } else {
            Object[] objArr2 = new Object[((i2 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.e, i, objArr2, i + 1, this.m - i);
            this.e = objArr2;
        }
        this.e[i] = obj;
        this.m++;
        ((AbstractList) this).modCount++;
    }

    public final String g(int i) {
        return "Index:" + i + ", Size:" + this.m;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        h(i);
        return this.e[i];
    }

    public final void h(int i) {
        if (i < 0 || i >= this.m) {
            throw new IndexOutOfBoundsException(g(i));
        }
    }

    @Override // defpackage.lf4
    public final /* bridge */ /* synthetic */ lf4 j(int i) {
        if (i >= this.m) {
            return new wg4(Arrays.copyOf(this.e, i), this.m, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.wb4, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        h(i);
        Object[] objArr = this.e;
        Object obj = objArr[i];
        int i2 = this.m;
        if (i < i2 - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.m--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        h(i);
        Object[] objArr = this.e;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.m;
    }

    @Override // defpackage.wb4, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        c();
        int i = this.m;
        Object[] objArrCopyOf = this.e;
        if (i == objArrCopyOf.length) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, ((i * 3) / 2) + 1);
            this.e = objArrCopyOf;
        }
        int i2 = this.m;
        this.m = i2 + 1;
        objArrCopyOf[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
