package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class cu3 implements Iterator {
    public int c = 0;
    public final /* synthetic */ eu3 e;

    public cu3(eu3 eu3Var) {
        this.e = eu3Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c < this.e.c.length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int i = this.c;
        eu3 eu3Var = this.e;
        if (i >= eu3Var.c.length()) {
            throw new NoSuchElementException();
        }
        String str = eu3Var.c;
        this.c = i + 1;
        return new eu3(String.valueOf(str.charAt(i)));
    }
}
