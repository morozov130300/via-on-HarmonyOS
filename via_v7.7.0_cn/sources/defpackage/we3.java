package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class we3 extends k82 {
    public we3(List list, List list2) {
        super(list, list2);
    }

    @Override // defpackage.k82, androidx.recyclerview.widget.e.b
    public boolean b(int i, int i2) {
        Object obj = this.a.get(i);
        if (obj.getClass() != this.b.get(i2).getClass()) {
            return false;
        }
        if (obj instanceof ve3) {
            return true;
        }
        return super.b(i, i2);
    }

    @Override // defpackage.k82, androidx.recyclerview.widget.e.b
    public Object c(int i, int i2) {
        Object obj = this.a.get(i);
        Object obj2 = this.b.get(i2);
        if (!(obj instanceof ve3) || !(obj2 instanceof ve3)) {
            return super.c(i, i2);
        }
        ve3 ve3Var = (ve3) obj;
        ve3 ve3Var2 = (ve3) obj2;
        int i3 = ve3Var.a() != ve3Var2.a() ? 1 : 0;
        if (ve3Var.c() != ve3Var2.c()) {
            i3 |= 2;
        }
        if (ve3Var.b() != ve3Var2.b()) {
            i3 |= 4;
        }
        return Integer.valueOf(i3);
    }
}
