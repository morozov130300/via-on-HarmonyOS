package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ph1 extends nh1 {
    public final int c;
    public final int e;
    public boolean m;
    public int n;

    public ph1(int i, int i2, int i3) {
        this.c = i3;
        this.e = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.m = z;
        this.n = z ? i : i2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.m;
    }

    @Override // defpackage.nh1
    public int nextInt() {
        int i = this.n;
        if (i != this.e) {
            this.n = this.c + i;
            return i;
        }
        if (!this.m) {
            throw new NoSuchElementException();
        }
        this.m = false;
        return i;
    }
}
