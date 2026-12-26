package androidx.recyclerview.widget;

import defpackage.ic;
import defpackage.pm1;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final Comparator a = new a();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d dVar, d dVar2) {
            return dVar.a - dVar2.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class b {
        public abstract boolean a(int i, int i2);

        public abstract boolean b(int i, int i2);

        public Object c(int i, int i2) {
            return null;
        }

        public abstract int d();

        public abstract int e();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class c {
        public final int[] a;
        public final int b;

        public c(int i) {
            int[] iArr = new int[i];
            this.a = iArr;
            this.b = iArr.length / 2;
        }

        public int[] a() {
            return this.a;
        }

        public int b(int i) {
            return this.a[i + this.b];
        }

        public void c(int i, int i2) {
            this.a[i + this.b] = i2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class d {
        public final int a;
        public final int b;
        public final int c;

        public d(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        public int a() {
            return this.a + this.c;
        }

        public int b() {
            return this.b + this.c;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class C0016e {
        public final List a;
        public final int[] b;
        public final int[] c;
        public final b d;
        public final int e;
        public final int f;
        public final boolean g;

        public C0016e(b bVar, List list, int[] iArr, int[] iArr2, boolean z) {
            this.a = list;
            this.b = iArr;
            this.c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.d = bVar;
            this.e = bVar.e();
            this.f = bVar.d();
            this.g = z;
            a();
            e();
        }

        public static f g(Collection collection, int i, boolean z) {
            f fVar;
            Iterator it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    fVar = null;
                    break;
                }
                fVar = (f) it.next();
                if (fVar.a == i && fVar.c == z) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                f fVar2 = (f) it.next();
                if (z) {
                    fVar2.b--;
                } else {
                    fVar2.b++;
                }
            }
            return fVar;
        }

        public final void a() {
            d dVar = this.a.isEmpty() ? null : (d) this.a.get(0);
            if (dVar == null || dVar.a != 0 || dVar.b != 0) {
                this.a.add(0, new d(0, 0, 0));
            }
            this.a.add(new d(this.e, this.f, 0));
        }

        public void b(pm1 pm1Var) {
            int i;
            ic icVar = pm1Var instanceof ic ? (ic) pm1Var : new ic(pm1Var);
            int i2 = this.e;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i3 = this.e;
            int i4 = this.f;
            for (int size = this.a.size() - 1; size >= 0; size--) {
                d dVar = (d) this.a.get(size);
                int iA = dVar.a();
                int iB = dVar.b();
                while (true) {
                    if (i3 <= iA) {
                        break;
                    }
                    i3--;
                    int i5 = this.b[i3];
                    if ((i5 & 12) != 0) {
                        int i6 = i5 >> 4;
                        f fVarG = g(arrayDeque, i6, false);
                        if (fVarG != null) {
                            int i7 = (i2 - fVarG.b) - 1;
                            icVar.a(i3, i7);
                            if ((i5 & 4) != 0) {
                                icVar.d(i7, 1, this.d.c(i3, i6));
                            }
                        } else {
                            arrayDeque.add(new f(i3, (i2 - i3) - 1, true));
                        }
                    } else {
                        icVar.c(i3, 1);
                        i2--;
                    }
                }
                while (i4 > iB) {
                    i4--;
                    int i8 = this.c[i4];
                    if ((i8 & 12) != 0) {
                        int i9 = i8 >> 4;
                        f fVarG2 = g(arrayDeque, i9, true);
                        if (fVarG2 == null) {
                            arrayDeque.add(new f(i4, i2 - i3, false));
                        } else {
                            icVar.a((i2 - fVarG2.b) - 1, i3);
                            if ((i8 & 4) != 0) {
                                icVar.d(i3, 1, this.d.c(i9, i4));
                            }
                        }
                    } else {
                        icVar.b(i3, 1);
                        i2++;
                    }
                }
                int i10 = dVar.a;
                int i11 = dVar.b;
                for (i = 0; i < dVar.c; i++) {
                    if ((this.b[i10] & 15) == 2) {
                        icVar.d(i10, 1, this.d.c(i10, i11));
                    }
                    i10++;
                    i11++;
                }
                i3 = dVar.a;
                i4 = dVar.b;
            }
            icVar.e();
        }

        public void c(RecyclerView.Adapter adapter) {
            b(new androidx.recyclerview.widget.b(adapter));
        }

        public final void d(int i) {
            int size = this.a.size();
            int iB = 0;
            for (int i2 = 0; i2 < size; i2++) {
                d dVar = (d) this.a.get(i2);
                while (iB < dVar.b) {
                    if (this.c[iB] == 0 && this.d.b(i, iB)) {
                        int i3 = this.d.a(i, iB) ? 8 : 4;
                        this.b[i] = (iB << 4) | i3;
                        this.c[iB] = (i << 4) | i3;
                        return;
                    }
                    iB++;
                }
                iB = dVar.b();
            }
        }

        public final void e() {
            for (d dVar : this.a) {
                for (int i = 0; i < dVar.c; i++) {
                    int i2 = dVar.a + i;
                    int i3 = dVar.b + i;
                    int i4 = this.d.a(i2, i3) ? 1 : 2;
                    this.b[i2] = (i3 << 4) | i4;
                    this.c[i3] = (i2 << 4) | i4;
                }
            }
            if (this.g) {
                f();
            }
        }

        public final void f() {
            int iA = 0;
            for (d dVar : this.a) {
                while (iA < dVar.a) {
                    if (this.b[iA] == 0) {
                        d(iA);
                    }
                    iA++;
                }
                iA = dVar.a();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class f {
        public int a;
        public int b;
        public boolean c;

        public f(int i, int i2, boolean z) {
            this.a = i;
            this.b = i2;
            this.c = z;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class h {
        public int a;
        public int b;
        public int c;
        public int d;
        public boolean e;

        public int a() {
            return Math.min(this.c - this.a, this.d - this.b);
        }

        public boolean b() {
            return this.d - this.b != this.c - this.a;
        }

        public boolean c() {
            return this.d - this.b > this.c - this.a;
        }

        public d d() {
            if (!b()) {
                int i = this.a;
                return new d(i, this.b, this.c - i);
            }
            if (this.e) {
                return new d(this.a, this.b, a());
            }
            boolean zC = c();
            int i2 = this.a;
            return zC ? new d(i2, this.b + 1, a()) : new d(i2 + 1, this.b, a());
        }
    }

    public static h a(g gVar, b bVar, c cVar, c cVar2, int i) {
        int iB;
        int i2;
        int i3;
        boolean z = (gVar.b() - gVar.a()) % 2 == 0;
        int iB2 = gVar.b() - gVar.a();
        int i4 = -i;
        for (int i5 = i4; i5 <= i; i5 += 2) {
            if (i5 == i4 || (i5 != i && cVar2.b(i5 + 1) < cVar2.b(i5 - 1))) {
                iB = cVar2.b(i5 + 1);
                i2 = iB;
            } else {
                iB = cVar2.b(i5 - 1);
                i2 = iB - 1;
            }
            int i6 = gVar.d - ((gVar.b - i2) - i5);
            int i7 = (i == 0 || i2 != iB) ? i6 : i6 + 1;
            while (i2 > gVar.a && i6 > gVar.c && bVar.b(i2 - 1, i6 - 1)) {
                i2--;
                i6--;
            }
            cVar2.c(i5, i2);
            if (z && (i3 = iB2 - i5) >= i4 && i3 <= i && cVar.b(i3) >= i2) {
                h hVar = new h();
                hVar.a = i2;
                hVar.b = i6;
                hVar.c = iB;
                hVar.d = i7;
                hVar.e = true;
                return hVar;
            }
        }
        return null;
    }

    public static C0016e b(b bVar) {
        return c(bVar, true);
    }

    public static C0016e c(b bVar, boolean z) {
        int iE = bVar.e();
        int iD = bVar.d();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new g(0, iE, 0, iD));
        int i = ((((iE + iD) + 1) / 2) * 2) + 1;
        c cVar = new c(i);
        c cVar2 = new c(i);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            g gVar = (g) arrayList2.remove(arrayList2.size() - 1);
            h hVarE = e(gVar, bVar, cVar, cVar2);
            if (hVarE != null) {
                if (hVarE.a() > 0) {
                    arrayList.add(hVarE.d());
                }
                g gVar2 = arrayList3.isEmpty() ? new g() : (g) arrayList3.remove(arrayList3.size() - 1);
                gVar2.a = gVar.a;
                gVar2.c = gVar.c;
                gVar2.b = hVarE.a;
                gVar2.d = hVarE.b;
                arrayList2.add(gVar2);
                gVar.b = gVar.b;
                gVar.d = gVar.d;
                gVar.a = hVarE.c;
                gVar.c = hVarE.d;
                arrayList2.add(gVar);
            } else {
                arrayList3.add(gVar);
            }
        }
        Collections.sort(arrayList, a);
        return new C0016e(bVar, arrayList, cVar.a(), cVar2.a(), z);
    }

    public static h d(g gVar, b bVar, c cVar, c cVar2, int i) {
        int iB;
        int i2;
        int i3;
        boolean z = Math.abs(gVar.b() - gVar.a()) % 2 == 1;
        int iB2 = gVar.b() - gVar.a();
        int i4 = -i;
        for (int i5 = i4; i5 <= i; i5 += 2) {
            if (i5 == i4 || (i5 != i && cVar.b(i5 + 1) > cVar.b(i5 - 1))) {
                iB = cVar.b(i5 + 1);
                i2 = iB;
            } else {
                iB = cVar.b(i5 - 1);
                i2 = iB + 1;
            }
            int i6 = (gVar.c + (i2 - gVar.a)) - i5;
            int i7 = (i == 0 || i2 != iB) ? i6 : i6 - 1;
            while (i2 < gVar.b && i6 < gVar.d && bVar.b(i2, i6)) {
                i2++;
                i6++;
            }
            cVar.c(i5, i2);
            if (z && (i3 = iB2 - i5) >= i4 + 1 && i3 <= i - 1 && cVar2.b(i3) <= i2) {
                h hVar = new h();
                hVar.a = iB;
                hVar.b = i7;
                hVar.c = i2;
                hVar.d = i6;
                hVar.e = false;
                return hVar;
            }
        }
        return null;
    }

    public static h e(g gVar, b bVar, c cVar, c cVar2) {
        if (gVar.b() >= 1 && gVar.a() >= 1) {
            int iB = ((gVar.b() + gVar.a()) + 1) / 2;
            cVar.c(1, gVar.a);
            cVar2.c(1, gVar.b);
            for (int i = 0; i < iB; i++) {
                h hVarD = d(gVar, bVar, cVar, cVar2, i);
                if (hVarD != null) {
                    return hVarD;
                }
                h hVarA = a(gVar, bVar, cVar, cVar2, i);
                if (hVarA != null) {
                    return hVarA;
                }
            }
        }
        return null;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class g {
        public int a;
        public int b;
        public int c;
        public int d;

        public g(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }

        public int a() {
            return this.d - this.c;
        }

        public int b() {
            return this.b - this.a;
        }

        public g() {
        }
    }
}
