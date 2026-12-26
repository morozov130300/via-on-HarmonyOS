package defpackage;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class nt1 {
    public boolean a = false;
    public final HashSet b = new HashSet();
    public a c = null;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(int i);

        void b(boolean z);
    }

    public int a() {
        return this.b.size();
    }

    public int[] b(boolean z) {
        int size = this.b.size();
        int[] iArr = new int[size];
        Iterator it = this.b.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            iArr[i2] = ((Integer) it.next()).intValue();
            i2++;
        }
        if (z) {
            Arrays.sort(iArr);
            for (int i3 = size - 1; i < i3; i3--) {
                int i4 = iArr[i];
                iArr[i] = iArr[i3];
                iArr[i3] = i4;
                i++;
            }
        }
        return iArr;
    }

    public boolean c() {
        return this.a;
    }

    public boolean d(int i) {
        return this.b.contains(Integer.valueOf(i));
    }

    public void e(int i, int i2) {
        if (i == i2 || this.b.isEmpty()) {
            return;
        }
        int[] iArrB = b(false);
        if (i > i2) {
            for (int i3 = 0; i3 < iArrB.length; i3++) {
                int i4 = iArrB[i3];
                if (i4 >= i2 && i4 <= i) {
                    iArrB[i3] = i4 == i ? i2 : i4 + 1;
                }
            }
        } else if (i2 > i) {
            for (int i5 = 0; i5 < iArrB.length; i5++) {
                int i6 = iArrB[i5];
                if (i6 >= i && i6 <= i2) {
                    iArrB[i5] = i6 == i ? i2 : i6 - 1;
                }
            }
        }
        this.b.clear();
        for (int i7 : iArrB) {
            this.b.add(Integer.valueOf(i7));
        }
    }

    public void f(int i, int i2) {
        while (i < i2) {
            this.b.add(Integer.valueOf(i));
            i++;
        }
        this.c.a(this.b.size());
    }

    public void g(int[] iArr) {
        for (int i : iArr) {
            this.b.add(Integer.valueOf(i));
        }
        this.c.a(this.b.size());
    }

    public boolean h(int i) {
        return j(i, !d(i));
    }

    public void i(a aVar) {
        this.c = aVar;
    }

    public boolean j(int i, boolean z) {
        if (d(i) == z) {
            return false;
        }
        HashSet hashSet = this.b;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        a aVar = this.c;
        if (aVar == null) {
            return true;
        }
        aVar.a(this.b.size());
        return true;
    }

    public void k(boolean z) {
        if (this.a == z) {
            return;
        }
        this.a = z;
        if (!z) {
            this.b.clear();
        }
        a aVar = this.c;
        if (aVar != null) {
            aVar.b(z);
        }
    }

    public void l(int i, int i2) {
        while (i < i2) {
            this.b.remove(Integer.valueOf(i));
            i++;
        }
        this.c.a(this.b.size());
    }

    public void m(int[] iArr) {
        for (int i : iArr) {
            this.b.remove(Integer.valueOf(i));
        }
        this.c.a(this.b.size());
    }

    public void n() {
        if (this.b.isEmpty()) {
            return;
        }
        this.b.clear();
        this.c.a(this.b.size());
    }
}
