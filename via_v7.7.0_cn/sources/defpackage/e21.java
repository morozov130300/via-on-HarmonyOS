package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class e21 extends k82 {
    public e21(List list, List list2) {
        super(list, list2);
    }

    @Override // defpackage.k82, androidx.recyclerview.widget.e.b
    public boolean a(int i, int i2) {
        Object obj = this.a.get(i);
        if (obj.getClass() == this.b.get(i2).getClass() && !(obj instanceof c21)) {
            return super.a(i, i2);
        }
        return false;
    }

    @Override // defpackage.k82, androidx.recyclerview.widget.e.b
    public boolean b(int i, int i2) {
        Object obj = this.a.get(i);
        Object obj2 = this.b.get(i2);
        if (obj.getClass() != obj2.getClass()) {
            return false;
        }
        return obj instanceof c21 ? dw1.a(((c21) obj).g(), ((c21) obj2).g()) : super.b(i, i2);
    }
}
