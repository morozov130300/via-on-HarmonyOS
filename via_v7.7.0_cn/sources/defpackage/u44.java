package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class u44 implements wh4 {
    public final /* synthetic */ String a;
    public final /* synthetic */ v44 b;

    public u44(v44 v44Var, String str) {
        this.b = v44Var;
        this.a = str;
    }

    @Override // defpackage.wh4
    public final String b(String str) {
        Map map = (Map) this.b.d.get(this.a);
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return (String) map.get(str);
    }
}
