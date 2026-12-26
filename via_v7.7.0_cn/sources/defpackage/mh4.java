package defpackage;

import com.google.android.gms.internal.measurement.zzka;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class mh4 extends AbstractList implements RandomAccess, uf4 {
    public final uf4 c;

    public mh4(uf4 uf4Var) {
        this.c = uf4Var;
    }

    @Override // defpackage.uf4
    public final List e() {
        return this.c.e();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        return ((tf4) this.c).get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new lh4(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new kh4(this, i);
    }

    @Override // defpackage.uf4
    public final Object m(int i) {
        return this.c.m(i);
    }

    @Override // defpackage.uf4
    public final void r(zzka zzkaVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }

    @Override // defpackage.uf4
    public final uf4 d() {
        return this;
    }
}
