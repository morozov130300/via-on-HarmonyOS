package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class xg1 implements wg1 {
    public final List a;
    public final Map b;

    public xg1(List list, Map map) {
        this.a = list;
        this.b = map;
    }

    @Override // defpackage.wg1
    public bm1 a(String str) {
        return (bm1) this.b.get(str);
    }

    @Override // defpackage.wg1
    public List b() {
        return this.a;
    }
}
