package defpackage;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class s3 implements va {
    public final JSONObject a;

    public s3(JSONObject jSONObject) {
        jSONObject.getClass();
        this.a = jSONObject;
    }

    @Override // defpackage.va
    public String a() {
        if (this.a.length() == 1) {
            return this.a.keys().next();
        }
        return null;
    }

    @Override // defpackage.va
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public JSONObject b(String str) {
        str.getClass();
        return this.a.optJSONObject(str);
    }
}
