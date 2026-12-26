package defpackage;

import androidx.recyclerview.widget.e;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class s60 extends e.b {
    public final List a;
    public final List b;

    public s60(List list, List list2) {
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
        if (obj instanceof d30) {
            return dw1.a(((d30) obj).getTitle(), ((d30) obj2).getTitle());
        }
        if (!(obj instanceof e70)) {
            return this.a.get(i).equals(this.b.get(i2));
        }
        e70 e70Var = (e70) obj;
        e70 e70Var2 = (e70) obj2;
        return e70Var.b() == e70Var2.b() && dw1.a(e70Var.a().e(), e70Var2.a().e());
    }

    @Override // androidx.recyclerview.widget.e.b
    public boolean b(int i, int i2) {
        Object obj = this.a.get(i);
        Object obj2 = this.b.get(i2);
        if (obj.getClass() != obj2.getClass()) {
            return false;
        }
        if (obj instanceof d30) {
            return true;
        }
        return obj instanceof e70 ? dw1.a(((e70) obj).a().d(), ((e70) obj2).a().d()) : obj.equals(obj2);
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
