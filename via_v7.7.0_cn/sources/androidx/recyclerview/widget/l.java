package androidx.recyclerview.widget;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class l {
    public final a a;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(androidx.recyclerview.widget.a.b bVar);

        androidx.recyclerview.widget.a.b b(int i, int i2, int i3, Object obj);
    }

    public l(a aVar) {
        this.a = aVar;
    }

    public final int a(List list) {
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((androidx.recyclerview.widget.a.b) list.get(size)).a != 8) {
                z = true;
            } else if (z) {
                return size;
            }
        }
        return -1;
    }

    public void b(List list) {
        while (true) {
            int iA = a(list);
            if (iA == -1) {
                return;
            } else {
                d(list, iA, iA + 1);
            }
        }
    }

    public final void c(List list, int i, androidx.recyclerview.widget.a.b bVar, int i2, androidx.recyclerview.widget.a.b bVar2) {
        int i3 = bVar.d;
        int i4 = bVar2.b;
        int i5 = i3 < i4 ? -1 : 0;
        int i6 = bVar.b;
        if (i6 < i4) {
            i5++;
        }
        if (i4 <= i6) {
            bVar.b = i6 + bVar2.d;
        }
        int i7 = bVar2.b;
        if (i7 <= i3) {
            bVar.d = i3 + bVar2.d;
        }
        bVar2.b = i7 + i5;
        list.set(i, bVar2);
        list.set(i2, bVar);
    }

    public final void d(List list, int i, int i2) {
        androidx.recyclerview.widget.a.b bVar = (androidx.recyclerview.widget.a.b) list.get(i);
        androidx.recyclerview.widget.a.b bVar2 = (androidx.recyclerview.widget.a.b) list.get(i2);
        int i3 = bVar2.a;
        if (i3 == 1) {
            c(list, i, bVar, i2, bVar2);
        } else if (i3 == 2) {
            e(list, i, bVar, i2, bVar2);
        } else {
            if (i3 != 4) {
                return;
            }
            f(list, i, bVar, i2, bVar2);
        }
    }

    public void e(List list, int i, androidx.recyclerview.widget.a.b bVar, int i2, androidx.recyclerview.widget.a.b bVar2) {
        int i3;
        boolean z;
        int i4 = bVar.b;
        int i5 = bVar.d;
        boolean z2 = false;
        if (i4 < i5) {
            i3 = bVar2.b;
            if (i3 == i4 && bVar2.d == i5 - i4) {
                z = false;
                z2 = true;
            } else {
                z = false;
            }
        } else {
            i3 = bVar2.b;
            if (i3 == i5 + 1 && bVar2.d == i4 - i5) {
                z = true;
                z2 = true;
            } else {
                z = true;
            }
        }
        if (i5 < i3) {
            i3--;
            bVar2.b = i3;
        } else {
            int i6 = bVar2.d;
            if (i5 < i3 + i6) {
                bVar2.d = i6 - 1;
                bVar.a = 2;
                bVar.d = 1;
                if (bVar2.d == 0) {
                    list.remove(i2);
                    this.a.a(bVar2);
                    return;
                }
                return;
            }
        }
        int i7 = bVar.b;
        androidx.recyclerview.widget.a.b bVarB = null;
        if (i7 <= i3) {
            bVar2.b = i3 + 1;
        } else {
            int i8 = bVar2.d;
            if (i7 < i3 + i8) {
                bVarB = this.a.b(2, i7 + 1, (i3 + i8) - i7, null);
                bVar2.d = bVar.b - bVar2.b;
            }
        }
        if (z2) {
            list.set(i, bVar2);
            list.remove(i2);
            this.a.a(bVar);
            return;
        }
        if (z) {
            if (bVarB != null) {
                int i9 = bVar.b;
                if (i9 > bVarB.b) {
                    bVar.b = i9 - bVarB.d;
                }
                int i10 = bVar.d;
                if (i10 > bVarB.b) {
                    bVar.d = i10 - bVarB.d;
                }
            }
            int i11 = bVar.b;
            if (i11 > bVar2.b) {
                bVar.b = i11 - bVar2.d;
            }
            int i12 = bVar.d;
            if (i12 > bVar2.b) {
                bVar.d = i12 - bVar2.d;
            }
        } else {
            if (bVarB != null) {
                int i13 = bVar.b;
                if (i13 >= bVarB.b) {
                    bVar.b = i13 - bVarB.d;
                }
                int i14 = bVar.d;
                if (i14 >= bVarB.b) {
                    bVar.d = i14 - bVarB.d;
                }
            }
            int i15 = bVar.b;
            if (i15 >= bVar2.b) {
                bVar.b = i15 - bVar2.d;
            }
            int i16 = bVar.d;
            if (i16 >= bVar2.b) {
                bVar.d = i16 - bVar2.d;
            }
        }
        list.set(i, bVar2);
        if (bVar.b != bVar.d) {
            list.set(i2, bVar);
        } else {
            list.remove(i2);
        }
        if (bVarB != null) {
            list.add(i, bVarB);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    public void f(List list, int i, androidx.recyclerview.widget.a.b bVar, int i2, androidx.recyclerview.widget.a.b bVar2) {
        androidx.recyclerview.widget.a.b bVarB;
        int i3;
        int i4;
        int i5;
        int i6 = bVar.d;
        int i7 = bVar2.b;
        androidx.recyclerview.widget.a.b bVarB2 = null;
        if (i6 >= i7) {
            int i8 = bVar2.d;
            if (i6 < i7 + i8) {
                bVar2.d = i8 - 1;
                bVarB = this.a.b(4, bVar.b, 1, bVar2.c);
            }
            i3 = bVar.b;
            i4 = bVar2.b;
            if (i3 <= i4) {
                bVar2.b = i4 + 1;
            } else {
                i5 = bVar2.d;
                if (i3 < i4 + i5) {
                    int i9 = (i4 + i5) - i3;
                    bVarB2 = this.a.b(4, i3 + 1, i9, bVar2.c);
                    bVar2.d -= i9;
                }
            }
            list.set(i2, bVar);
            if (bVar2.d > 0) {
                list.set(i, bVar2);
            } else {
                list.remove(i);
                this.a.a(bVar2);
            }
            if (bVarB != null) {
                list.add(i, bVarB);
            }
            if (bVarB2 != null) {
                list.add(i, bVarB2);
            }
        }
        bVar2.b = i7 - 1;
        bVarB = null;
        i3 = bVar.b;
        i4 = bVar2.b;
        if (i3 <= i4) {
            bVar2.b = i4 + 1;
        } else {
            i5 = bVar2.d;
            if (i3 < i4 + i5) {
                int i10 = (i4 + i5) - i3;
                bVarB2 = this.a.b(4, i3 + 1, i10, bVar2.c);
                bVar2.d -= i10;
            }
        }
        list.set(i2, bVar);
        if (bVar2.d > 0) {
            list.set(i, bVar2);
        } else {
            list.remove(i);
            this.a.a(bVar2);
        }
        if (bVarB != null) {
            list.add(i, bVarB);
        }
        if (bVarB2 != null) {
            list.add(i, bVarB2);
        }
    }
}
