package defpackage;

import androidx.recyclerview.widget.e;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ks1 extends e.b {
    public final List a;
    public final List b;

    public ks1(List list, List list2) {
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
        return obj instanceof js1 ? dw1.a(((js1) obj).a(), ((js1) obj2).a()) : this.a.get(i).equals(this.b.get(i2));
    }

    @Override // androidx.recyclerview.widget.e.b
    public boolean b(int i, int i2) {
        Object obj = this.a.get(i);
        Object obj2 = this.b.get(i2);
        if (obj.getClass() != obj2.getClass()) {
            return false;
        }
        return obj instanceof js1 ? dw1.a(((js1) obj).getId(), ((js1) obj2).getId()) : obj.equals(obj2);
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
