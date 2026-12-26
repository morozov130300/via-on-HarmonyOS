package androidx.recyclerview.widget;

import defpackage.pm1;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class b implements pm1 {
    public final RecyclerView.Adapter a;

    public b(RecyclerView.Adapter adapter) {
        this.a = adapter;
    }

    @Override // defpackage.pm1
    public void a(int i, int i2) {
        this.a.p(i, i2);
    }

    @Override // defpackage.pm1
    public void b(int i, int i2) {
        this.a.s(i, i2);
    }

    @Override // defpackage.pm1
    public void c(int i, int i2) {
        this.a.t(i, i2);
    }

    @Override // defpackage.pm1
    public void d(int i, int i2, Object obj) {
        this.a.r(i, i2, obj);
    }
}
