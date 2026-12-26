package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ns3 implements Iterator {
    public int c = 0;
    public final /* synthetic */ rs3 e;

    public ns3(rs3 rs3Var) {
        this.e = rs3Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c < this.e.t();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (this.c < this.e.t()) {
            rs3 rs3Var = this.e;
            int i = this.c;
            this.c = i + 1;
            return rs3Var.u(i);
        }
        throw new NoSuchElementException("Out of bounds index: " + this.c);
    }
}
