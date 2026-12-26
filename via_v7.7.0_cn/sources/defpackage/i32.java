package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class i32 extends k82 {
    public i32(List list, List list2) {
        super(list, list2);
    }

    @Override // defpackage.k82, androidx.recyclerview.widget.e.b
    public boolean a(int i, int i2) {
        Object obj = this.a.get(i);
        Object obj2 = this.b.get(i2);
        if (obj.getClass() != obj2.getClass()) {
            return false;
        }
        return obj instanceof t22 ? dw1.a(((t22) obj).h(), ((t22) obj2).h()) : super.a(i, i2);
    }

    @Override // defpackage.k82, androidx.recyclerview.widget.e.b
    public boolean b(int i, int i2) {
        Object obj = this.a.get(i);
        Object obj2 = this.b.get(i2);
        if (obj.getClass() != obj2.getClass()) {
            return false;
        }
        return obj instanceof t22 ? dw1.a(((t22) obj).b(), ((t22) obj2).b()) : super.b(i, i2);
    }
}
