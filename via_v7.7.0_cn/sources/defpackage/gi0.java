package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class gi0 implements fv2 {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final m71 d;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements Iterator {
        public int c = -1;
        public int e;
        public int m;
        public qh1 n;
        public int o;

        public a() {
            int iC = tc2.c(gi0.this.b, 0, gi0.this.a.length());
            this.e = iC;
            this.m = iC;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:12:0x0030 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:18:0x0097  */
        public final void a() {
            Pair pair;
            if (this.m < 0) {
                this.c = 0;
                this.n = null;
                return;
            }
            if (gi0.this.c > 0) {
                int i = this.o + 1;
                this.o = i;
                if (i >= gi0.this.c) {
                    this.n = new qh1(this.e, w53.Q(gi0.this.a));
                    this.m = -1;
                } else if (this.m > gi0.this.a.length() && (pair = (Pair) gi0.this.d.invoke(gi0.this.a, Integer.valueOf(this.m))) != null) {
                    int iIntValue = ((Number) pair.component1()).intValue();
                    int iIntValue2 = ((Number) pair.component2()).intValue();
                    this.n = tc2.e(this.e, iIntValue);
                    int i2 = iIntValue + iIntValue2;
                    this.e = i2;
                    this.m = i2 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.n = new qh1(this.e, w53.Q(gi0.this.a));
                    this.m = -1;
                }
            } else if (this.m > gi0.this.a.length()) {
                this.n = new qh1(this.e, w53.Q(gi0.this.a));
                this.m = -1;
            } else {
                int iIntValue3 = ((Number) pair.component1()).intValue();
                int iIntValue4 = ((Number) pair.component2()).intValue();
                this.n = tc2.e(this.e, iIntValue3);
                int i3 = iIntValue3 + iIntValue4;
                this.e = i3;
                this.m = i3 + (iIntValue4 == 0 ? 1 : 0);
            }
            this.c = 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public qh1 next() {
            if (this.c == -1) {
                a();
            }
            if (this.c == 0) {
                throw new NoSuchElementException();
            }
            qh1 qh1Var = this.n;
            qh1Var.getClass();
            this.n = null;
            this.c = -1;
            return qh1Var;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.c == -1) {
                a();
            }
            return this.c == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public gi0(CharSequence charSequence, int i, int i2, m71 m71Var) {
        charSequence.getClass();
        m71Var.getClass();
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = m71Var;
    }

    @Override // defpackage.fv2
    public Iterator iterator() {
        return new a();
    }
}
