package defpackage;

import com.google.android.gms.internal.measurement.l0;
import com.google.android.gms.internal.measurement.zzka;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class tf4 extends wb4 implements RandomAccess, uf4 {
    public static final tf4 m;
    public static final uf4 n;
    public final List e;

    static {
        tf4 tf4Var = new tf4(false);
        m = tf4Var;
        n = tf4Var;
    }

    public tf4(int i) {
        ArrayList arrayList = new ArrayList(i);
        super(true);
        this.e = arrayList;
    }

    public static String g(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof zzka ? ((zzka) obj).zzm(nf4.b) : nf4.d((byte[]) obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        c();
        this.e.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.wb4, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof uf4) {
            collection = ((uf4) collection).e();
        }
        boolean zAddAll = this.e.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // defpackage.wb4, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        c();
        this.e.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.uf4
    public final uf4 d() {
        return b() ? new mh4(this) : this;
    }

    @Override // defpackage.uf4
    public final List e() {
        return Collections.unmodifiableList(this.e);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final String get(int i) {
        Object obj = this.e.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof zzka) {
            zzka zzkaVar = (zzka) obj;
            String strZzm = zzkaVar.zzm(nf4.b);
            if (zzkaVar.zzi()) {
                this.e.set(i, strZzm);
            }
            return strZzm;
        }
        byte[] bArr = (byte[]) obj;
        String strD = nf4.d(bArr);
        if (l0.d(bArr)) {
            this.e.set(i, strD);
        }
        return strD;
    }

    @Override // defpackage.lf4
    public final /* bridge */ /* synthetic */ lf4 j(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.e);
        return new tf4(arrayList);
    }

    @Override // defpackage.uf4
    public final Object m(int i) {
        return this.e.get(i);
    }

    @Override // defpackage.uf4
    public final void r(zzka zzkaVar) {
        c();
        this.e.add(zzkaVar);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.wb4, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        c();
        Object objRemove = this.e.remove(i);
        ((AbstractList) this).modCount++;
        return g(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        c();
        return g(this.e.set(i, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.e.size();
    }

    public tf4(ArrayList arrayList) {
        super(true);
        this.e = arrayList;
    }

    public tf4(boolean z) {
        super(false);
        this.e = Collections.EMPTY_LIST;
    }

    @Override // defpackage.wb4, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
