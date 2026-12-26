package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class vq2 extends k82 {
    public vq2(List list, List list2) {
        super(list, list2);
    }

    @Override // defpackage.k82, androidx.recyclerview.widget.e.b
    public boolean a(int i, int i2) {
        Object obj = this.a.get(i);
        Object obj2 = this.b.get(i2);
        if (obj.getClass() != obj2.getClass()) {
            return false;
        }
        if (!(obj instanceof uq2)) {
            return super.a(i, i2);
        }
        uq2 uq2Var = (uq2) obj;
        uq2 uq2Var2 = (uq2) obj2;
        if (uq2Var.b() != uq2Var2.b()) {
            return false;
        }
        tq2 tq2VarA = uq2Var.a();
        tq2 tq2VarA2 = uq2Var2.a();
        return tq2VarA.j() == tq2VarA2.j() && tq2VarA.k() == tq2VarA2.k() && dw1.a(tq2VarA.g(), tq2VarA2.g()) && dw1.a(tq2VarA.i(), tq2VarA2.i());
    }

    @Override // defpackage.k82, androidx.recyclerview.widget.e.b
    public boolean b(int i, int i2) {
        Object obj = this.a.get(i);
        Object obj2 = this.b.get(i2);
        if (obj.getClass() != obj2.getClass()) {
            return false;
        }
        if (obj instanceof uq2) {
            return ((uq2) obj).a().e() == ((uq2) obj2).a().e();
        }
        return super.b(i, i2);
    }
}
