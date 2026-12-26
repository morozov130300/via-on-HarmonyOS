package defpackage;

import androidx.lifecycle.k;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class zm3 implements k.b {
    public final Map a;

    public zm3(Map map) {
        this.a = map;
    }

    @Override // androidx.lifecycle.k.b
    public wm3 a(Class cls) {
        p92 p92Var = (p92) this.a.get(cls);
        if (p92Var == null) {
            for (Map.Entry entry : this.a.entrySet()) {
                if (cls.isAssignableFrom((Class) entry.getKey())) {
                    p92Var = (p92) entry.getValue();
                    break;
                }
            }
        }
        if (p92Var == null) {
            gh3.a("unknown model class ", cls);
            return null;
        }
        try {
            return (wm3) p92Var.get();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override // androidx.lifecycle.k.b
    public /* synthetic */ wm3 b(Class cls, o90 o90Var) {
        return ym3.b(this, cls, o90Var);
    }
}
