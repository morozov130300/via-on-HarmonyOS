package defpackage;

import androidx.recyclerview.widget.e;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class vf extends e.b {
    public final List a;
    public final List b;

    public vf(List list, List list2) {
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
        if (!(obj instanceof tf)) {
            return obj.equals(obj2);
        }
        tf tfVar = (tf) obj;
        tf tfVar2 = (tf) obj2;
        return tfVar.h() == tfVar2.h() && (tfVar.h() || dw1.a(tfVar.b().g(), tfVar2.b().g())) && dw1.a(tfVar.g(), tfVar2.g()) && tfVar.c() == tfVar2.c();
    }

    @Override // androidx.recyclerview.widget.e.b
    public boolean b(int i, int i2) {
        Object obj = this.a.get(i);
        Object obj2 = this.b.get(i2);
        if (obj.getClass() != obj2.getClass()) {
            return false;
        }
        if (!(obj instanceof tf)) {
            return obj.equals(obj2);
        }
        tf tfVar = (tf) obj;
        tf tfVar2 = (tf) obj2;
        return tfVar.h() == tfVar2.h() && dw1.a(tfVar.e(), tfVar2.e());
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
