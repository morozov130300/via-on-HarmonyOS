package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class gb3 {
    public List a;
    public int b;

    public gb3(List list, int i) {
        this.a = list;
        this.b = i;
    }

    public int a() {
        return this.b;
    }

    public List b() {
        return this.a;
    }

    public boolean c() {
        List list = this.a;
        return list == null || list.isEmpty();
    }

    public void d(int i) {
        this.b = i;
    }

    public void e(List list) {
        this.a = list;
    }

    public gb3() {
        this(null, 0);
    }
}
