package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class u34 {
    public final String a;
    public final Bundle b;
    public Bundle c;
    public final /* synthetic */ b44 d;

    public u34(b44 b44Var, String str, Bundle bundle) {
        this.d = b44Var;
        c82.d("default_event_parameters");
        this.a = "default_event_parameters";
        this.b = new Bundle();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0080 A[Catch: NumberFormatException | JSONException -> 0x0092, NumberFormatException | JSONException -> 0x0092, TRY_LEAVE, TryCatch #0 {NumberFormatException | JSONException -> 0x0092, blocks: (B:10:0x0025, B:20:0x0050, B:20:0x0050, B:29:0x0080, B:29:0x0080, B:24:0x0060, B:24:0x0060, B:28:0x0074, B:28:0x0074), top: B:40:0x0025, outer: #1 }] */
    public final Bundle a() {
        Bundle bundle = this.c;
        if (bundle != null) {
            return bundle;
        }
        String string = this.d.o().getString(this.a, null);
        if (string != null) {
            try {
                Bundle bundle2 = new Bundle();
                JSONArray jSONArray = new JSONArray(string);
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        String string2 = jSONObject.getString("n");
                        String string3 = jSONObject.getString("t");
                        int iHashCode = string3.hashCode();
                        if (iHashCode != 100) {
                            if (iHashCode != 108) {
                                if (iHashCode == 115 && string3.equals("s")) {
                                    bundle2.putString(string2, jSONObject.getString("v"));
                                } else {
                                    this.d.a.d().r().b("Unrecognized persisted bundle type. Type", string3);
                                }
                            } else if (string3.equals("l")) {
                                bundle2.putLong(string2, Long.parseLong(jSONObject.getString("v")));
                            } else {
                                this.d.a.d().r().b("Unrecognized persisted bundle type. Type", string3);
                            }
                        } else if (string3.equals("d")) {
                            bundle2.putDouble(string2, Double.parseDouble(jSONObject.getString("v")));
                        } else {
                            this.d.a.d().r().b("Unrecognized persisted bundle type. Type", string3);
                        }
                    } catch (NumberFormatException | JSONException unused) {
                        this.d.a.d().r().a("Error reading value from SharedPreferences. Value dropped");
                    }
                }
                this.c = bundle2;
            } catch (JSONException unused2) {
                this.d.a.d().r().a("Error loading bundle from SharedPreferences. Values will be lost");
            }
        }
        Bundle bundle3 = this.c;
        if (bundle3 != null) {
            return bundle3;
        }
        Bundle bundle4 = this.b;
        this.c = bundle4;
        return bundle4;
    }

    public final void b(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        SharedPreferences.Editor editorEdit = this.d.o().edit();
        int size = bundle.size();
        String str = this.a;
        if (size == 0) {
            editorEdit.remove(str);
        } else {
            JSONArray jSONArray = new JSONArray();
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("n", str2);
                        jSONObject.put("v", obj.toString());
                        if (obj instanceof String) {
                            jSONObject.put("t", "s");
                        } else if (obj instanceof Long) {
                            jSONObject.put("t", "l");
                        } else if (obj instanceof Double) {
                            jSONObject.put("t", "d");
                        } else {
                            this.d.a.d().r().b("Cannot serialize bundle value to SharedPreferences. Type", obj.getClass());
                        }
                        jSONArray.put(jSONObject);
                    } catch (JSONException e) {
                        this.d.a.d().r().b("Cannot serialize bundle value to SharedPreferences", e);
                    }
                }
            }
            editorEdit.putString(str, jSONArray.toString());
        }
        editorEdit.apply();
        this.c = bundle;
    }
}
