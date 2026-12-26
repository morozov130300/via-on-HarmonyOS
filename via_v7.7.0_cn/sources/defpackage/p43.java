package defpackage;

import java.util.LinkedList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class p43 implements ii0 {
    public final char a;
    public int b = 0;
    public LinkedList c = new LinkedList();

    public p43(char c) {
        this.a = c;
    }

    @Override // defpackage.ii0
    public int a(ji0 ji0Var, ji0 ji0Var2) {
        return g(ji0Var.length()).a(ji0Var, ji0Var2);
    }

    @Override // defpackage.ii0
    public void b(fc3 fc3Var, fc3 fc3Var2, int i) {
        g(i).b(fc3Var, fc3Var2, i);
    }

    @Override // defpackage.ii0
    public char c() {
        return this.a;
    }

    @Override // defpackage.ii0
    public int d() {
        return this.b;
    }

    @Override // defpackage.ii0
    public char e() {
        return this.a;
    }

    public void f(ii0 ii0Var) {
        int iD = ii0Var.d();
        ListIterator listIterator = this.c.listIterator();
        while (listIterator.hasNext()) {
            int iD2 = ((ii0) listIterator.next()).d();
            if (iD > iD2) {
                listIterator.previous();
                listIterator.add(ii0Var);
                return;
            } else if (iD == iD2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + iD);
            }
        }
        this.c.add(ii0Var);
        this.b = iD;
    }

    public final ii0 g(int i) {
        for (ii0 ii0Var : this.c) {
            if (ii0Var.d() <= i) {
                return ii0Var;
            }
        }
        return (ii0) this.c.getFirst();
    }
}
