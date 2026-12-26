package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class bt2 extends k82 {
    public bt2(List list, List list2) {
        super(list, list2);
    }

    @Override // defpackage.k82, androidx.recyclerview.widget.e.b
    public boolean a(int i, int i2) {
        Object obj = this.a.get(i);
        Object obj2 = this.b.get(i2);
        if (obj.getClass() != obj2.getClass()) {
            return false;
        }
        return obj instanceof at2 ? obj.equals(obj2) : super.a(i, i2);
    }

    @Override // defpackage.k82, androidx.recyclerview.widget.e.b
    public boolean b(int i, int i2) {
        Object obj = this.a.get(i);
        Object obj2 = this.b.get(i2);
        if (obj.getClass() != obj2.getClass()) {
            return false;
        }
        if (obj instanceof at2) {
            return ((at2) obj).a() == ((at2) obj2).a();
        }
        return super.b(i, i2);
    }

    @Override // defpackage.k82, androidx.recyclerview.widget.e.b
    public Object c(int i, int i2) {
        return super.c(i, i2);
    }
}
