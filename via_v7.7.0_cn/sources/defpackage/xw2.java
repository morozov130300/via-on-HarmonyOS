package defpackage;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class xw2 {
    public final s90 a;

    public xw2(s90 s90Var) {
        this.a = s90Var;
    }

    public static yw2 a(int i) {
        if (i == 3) {
            return new kx2();
        }
        np1.f().d("Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.");
        return new pg0();
    }

    public kw2 b(JSONObject jSONObject) {
        return a(jSONObject.getInt("settings_version")).a(this.a, jSONObject);
    }
}
