package org.ahocorasick.interval;

import defpackage.xh1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class IntervalNode {
    public IntervalNode a;
    public IntervalNode b;
    public int c;
    public List d = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public enum Direction {
        LEFT,
        RIGHT
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Direction.values().length];
            a = iArr;
            try {
                iArr[Direction.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Direction.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public IntervalNode(List list) {
        this.a = null;
        this.b = null;
        this.c = e(list);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            xh1 xh1Var = (xh1) it.next();
            if (xh1Var.c() < this.c) {
                arrayList.add(xh1Var);
            } else if (xh1Var.b() > this.c) {
                arrayList2.add(xh1Var);
            } else {
                this.d.add(xh1Var);
            }
        }
        if (arrayList.size() > 0) {
            this.a = new IntervalNode(arrayList);
        }
        if (arrayList2.size() > 0) {
            this.b = new IntervalNode(arrayList2);
        }
    }

    public void a(xh1 xh1Var, List list, List list2) {
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            xh1 xh1Var2 = (xh1) it.next();
            if (!xh1Var2.equals(xh1Var)) {
                list.add(xh1Var2);
            }
        }
    }

    public List b(xh1 xh1Var, Direction direction) {
        ArrayList arrayList = new ArrayList();
        for (xh1 xh1Var2 : this.d) {
            int i = a.a[direction.ordinal()];
            if (i != 1) {
                if (i == 2 && xh1Var2.c() >= xh1Var.b()) {
                    arrayList.add(xh1Var2);
                }
            } else if (xh1Var2.b() <= xh1Var.c()) {
                arrayList.add(xh1Var2);
            }
        }
        return arrayList;
    }

    public List c(xh1 xh1Var) {
        return b(xh1Var, Direction.LEFT);
    }

    public List d(xh1 xh1Var) {
        return b(xh1Var, Direction.RIGHT);
    }

    public int e(List list) {
        Iterator it = list.iterator();
        int i = -1;
        int i2 = -1;
        while (it.hasNext()) {
            xh1 xh1Var = (xh1) it.next();
            int iB = xh1Var.b();
            int iC = xh1Var.c();
            if (i == -1 || iB < i) {
                i = iB;
            }
            if (i2 == -1 || iC > i2) {
                i2 = iC;
            }
        }
        return (i + i2) / 2;
    }

    public List f(IntervalNode intervalNode, xh1 xh1Var) {
        return intervalNode != null ? intervalNode.g(xh1Var) : Collections.EMPTY_LIST;
    }

    public List g(xh1 xh1Var) {
        ArrayList arrayList = new ArrayList();
        if (this.c < xh1Var.b()) {
            a(xh1Var, arrayList, f(this.b, xh1Var));
            a(xh1Var, arrayList, d(xh1Var));
            return arrayList;
        }
        if (this.c > xh1Var.c()) {
            a(xh1Var, arrayList, f(this.a, xh1Var));
            a(xh1Var, arrayList, c(xh1Var));
            return arrayList;
        }
        a(xh1Var, arrayList, this.d);
        a(xh1Var, arrayList, f(this.a, xh1Var));
        a(xh1Var, arrayList, f(this.b, xh1Var));
        return arrayList;
    }
}
