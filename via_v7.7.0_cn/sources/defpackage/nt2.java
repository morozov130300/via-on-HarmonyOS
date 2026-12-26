package defpackage;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class nt2 {
    public a a = new kz2();
    public final List b = new ArrayList();
    public int c = 0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        String a(long j, int i, boolean z);
    }

    public void a(long j) {
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            if (j >= ((rt2) this.b.get(i)).b()) {
                size = i;
                break;
            }
        }
        if (size >= this.b.size() || j > ((rt2) this.b.get(size)).b() + 86400000) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            int i2 = -calendar.get(6);
            calendar.add(5, 1);
            long timeInMillis = calendar.getTimeInMillis();
            int i3 = 1;
            while (timeInMillis > j) {
                timeInMillis -= 86400000;
                i3--;
            }
            String strA = this.a.a(timeInMillis, i3, i3 > i2);
            int size2 = this.b.size();
            List list = this.b;
            if (size >= size2) {
                list.add(new rt2(strA, this.c, timeInMillis));
            } else {
                list.add(size, new rt2(strA, ((rt2) list.get(size)).a(), timeInMillis));
            }
        }
        int size3 = this.b.size();
        for (int i4 = size + 1; i4 < size3; i4++) {
            ((rt2) this.b.get(i4)).d(((rt2) this.b.get(i4)).a() + 1);
        }
        this.c++;
    }

    public final int b(int i) {
        if (i < 0 || i >= this.c || this.b.size() == 0) {
            return -1;
        }
        int size = this.b.size();
        int i2 = 1;
        while (true) {
            List list = this.b;
            if (i2 >= size) {
                return list.size() - 1;
            }
            if (((rt2) list.get(i2)).a() > i) {
                return i2 - 1;
            }
            i2++;
        }
    }

    public ot2 c(int i) {
        int iB = b(i);
        if (iB == -1) {
            return new ot2(-1, "", this.c, i);
        }
        String strE = e(iB);
        int[] iArrD = d(iB);
        int i2 = iArrD[1];
        int i3 = iArrD[0];
        return new ot2(iB, strE, i2 - i3, i - i3);
    }

    public final int[] d(int i) {
        if (i < 0 || i >= this.b.size()) {
            return new int[]{0, 0};
        }
        return new int[]{((rt2) this.b.get(i)).a(), i >= this.b.size() + (-1) ? this.c : ((rt2) this.b.get(i + 1)).a()};
    }

    public final String e(int i) {
        if (i < 0 || i >= this.b.size()) {
            return null;
        }
        return ((rt2) this.b.get(i)).c();
    }

    public void f(int i) {
        if (i < 0 || i >= this.c || this.b.isEmpty()) {
            return;
        }
        int size = this.b.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            if (i >= ((rt2) this.b.get(i3)).a()) {
                i2 = i3;
            } else {
                ((rt2) this.b.get(i3)).d(((rt2) this.b.get(i3)).a() - 1);
            }
        }
        this.c--;
        int size2 = this.b.size() - 1;
        List list = this.b;
        if (i2 >= size2) {
            if (((rt2) list.get(i2)).a() < this.c) {
                return;
            }
        } else if (((rt2) list.get(i2)).a() != ((rt2) this.b.get(i2 + 1)).a()) {
            return;
        }
        this.b.remove(i2);
    }

    public void g(List list, pt2 pt2Var) {
        this.c = list.size();
        this.b.clear();
        Calendar calendar = Calendar.getInstance();
        boolean z = false;
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        int i = -calendar.get(6);
        calendar.add(5, 1);
        long timeInMillis = calendar.getTimeInMillis() / 1000;
        int size = list.size();
        int i2 = 0;
        int i3 = 1;
        while (i2 < size) {
            long jA = pt2Var.a(list.get(i2)) / 1000;
            if (jA < timeInMillis) {
                while (timeInMillis > jA) {
                    timeInMillis -= 86400;
                    i3--;
                }
                a aVar = this.a;
                long j = timeInMillis * 1000;
                if (i3 > i) {
                    z = true;
                }
                this.b.add(new rt2(aVar.a(j, i3, z), i2, j));
            }
            i2++;
            z = false;
        }
    }

    public void h(a aVar) {
        if (aVar == null) {
            this.a = new kz2();
        } else {
            this.a = aVar;
        }
    }
}
