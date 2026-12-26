package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class xl1 implements Iterator {
    public static final a p = new a(null);
    public final CharSequence c;
    public int e;
    public int m;
    public int n;
    public int o;

    public xl1(CharSequence charSequence) {
        charSequence.getClass();
        this.c = charSequence;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.e = 0;
        int i = this.n;
        int i2 = this.m;
        this.m = this.o + i;
        return this.c.subSequence(i2, i).toString();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i;
        int i2;
        int i3 = this.e;
        if (i3 != 0) {
            return i3 == 1;
        }
        if (this.o < 0) {
            this.e = 2;
            return false;
        }
        int length = this.c.length();
        int length2 = this.c.length();
        for (int i4 = this.m; i4 < length2; i4++) {
            char cCharAt = this.c.charAt(i4);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i = (cCharAt == '\r' && (i2 = i4 + 1) < this.c.length() && this.c.charAt(i2) == '\n') ? 2 : 1;
                length = i4;
                this.e = 1;
                this.o = i;
                this.n = length;
                return true;
            }
        }
        i = -1;
        this.e = 1;
        this.o = i;
        this.n = length;
        return true;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public /* synthetic */ a(xe0 xe0Var) {
            this();
        }

        public a() {
        }
    }
}
