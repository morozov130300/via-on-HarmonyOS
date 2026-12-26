package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ks3 implements Iterator {
    public final /* synthetic */ Iterator c;
    public final /* synthetic */ Iterator e;

    public ks3(rs3 rs3Var, Iterator it, Iterator it2) {
        this.c = it;
        this.e = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.c.hasNext()) {
            return true;
        }
        return this.e.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (this.c.hasNext()) {
            return new eu3(((Integer) this.c.next()).toString());
        }
        if (this.e.hasNext()) {
            return new eu3((String) this.e.next());
        }
        throw new NoSuchElementException();
    }
}
