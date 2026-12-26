package defpackage;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class pg0 implements yw2 {
    public static kw2 b(s90 s90Var) {
        return new kw2(s90Var.a() + 3600000, new kw2.b(8, 4), new kw2.a(true, false, false), 0, 3600, 10.0d, 1.2d, 60);
    }

    @Override // defpackage.yw2
    public kw2 a(s90 s90Var, JSONObject jSONObject) {
        return b(s90Var);
    }
}
