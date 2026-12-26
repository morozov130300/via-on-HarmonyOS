package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class x03 extends k82 {
    public x03(List list, List list2) {
        super(list, list2);
    }

    @Override // defpackage.k82, androidx.recyclerview.widget.e.b
    public boolean a(int i, int i2) {
        Object obj = this.a.get(i);
        Object obj2 = this.b.get(i2);
        if (obj.getClass() != obj2.getClass()) {
            return false;
        }
        if (obj instanceof qe2) {
            return ((qe2) obj).a() == ((qe2) obj2).a();
        }
        if (obj instanceof te2) {
            return ((te2) obj).a() == ((te2) obj2).a();
        }
        return obj instanceof r03 ? ((r03) obj2).equals((r03) obj) : super.a(i, i2);
    }

    @Override // defpackage.k82, androidx.recyclerview.widget.e.b
    public boolean b(int i, int i2) {
        Object obj = this.a.get(i);
        Object obj2 = this.b.get(i2);
        if (obj.getClass() != obj2.getClass()) {
            return false;
        }
        if (obj instanceof r03) {
            return dw1.a(((r03) obj).b(), ((r03) obj2).b());
        }
        if (obj instanceof qe2) {
            return ((qe2) obj).a() == ((qe2) obj2).a();
        }
        if (obj instanceof te2) {
            return ((te2) obj).a() == ((te2) obj2).a();
        }
        return super.b(i, i2);
    }
}
