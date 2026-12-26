package defpackage;

import androidx.recyclerview.widget.e;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class h70 extends e.b {
    public final List a;
    public final List b;

    public h70(List list, List list2) {
        this.a = list;
        this.b = list2;
    }

    @Override // androidx.recyclerview.widget.e.b
    public boolean a(int i, int i2) {
        Object obj = this.a.get(i);
        Object obj2 = this.b.get(i2);
        if (obj.getClass() != obj2.getClass()) {
            return false;
        }
        if (!(obj instanceof g70)) {
            return this.a.get(i).equals(this.b.get(i2));
        }
        g70 g70Var = (g70) obj;
        g70 g70Var2 = (g70) obj2;
        return g70Var.f() == g70Var2.f() && dw1.a(g70Var.d(), g70Var2.d()) && dw1.a(g70Var.e(), g70Var2.e());
    }

    @Override // androidx.recyclerview.widget.e.b
    public boolean b(int i, int i2) {
        Object obj = this.a.get(i);
        Object obj2 = this.b.get(i2);
        if (obj.getClass() != obj2.getClass()) {
            return false;
        }
        return obj instanceof g70 ? dw1.a(((g70) obj).c(), ((g70) obj2).c()) : obj.equals(obj2);
    }

    @Override // androidx.recyclerview.widget.e.b
    public Object c(int i, int i2) {
        if (this.a.get(i).getClass() != this.b.get(i2).getClass()) {
            return null;
        }
        return new Object();
    }

    @Override // androidx.recyclerview.widget.e.b
    public int d() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.e.b
    public int e() {
        return this.a.size();
    }
}
