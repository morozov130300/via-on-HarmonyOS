package defpackage;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class vx {
    public int a;
    public int b;
    public int c;

    public static vx a(JSONObject jSONObject) {
        vx vxVar = new vx();
        vxVar.c(jSONObject.optInt("prompt_tokens", 0));
        vxVar.b(jSONObject.optInt("completion_tokens", 0));
        vxVar.d(jSONObject.optInt("total_tokens", 0));
        return vxVar;
    }

    public void b(int i) {
        this.b = i;
    }

    public void c(int i) {
        this.a = i;
    }

    public void d(int i) {
        this.c = i;
    }

    public String toString() {
        return "ChatUsage{promptTokens=" + this.a + ", completeTokens=" + this.b + ", totalTokens=" + this.c + '}';
    }
}
