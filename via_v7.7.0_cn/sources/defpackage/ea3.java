package defpackage;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ea3 {
    public static aa3 a(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                return b(new JSONObject(str));
            } catch (JSONException e) {
                he3.j(e);
            }
        }
        return null;
    }

    public static aa3 b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("id");
        if (strOptString.isEmpty()) {
            return null;
        }
        aa3 aa3Var = new aa3(strOptString);
        aa3Var.n(jSONObject.optString("url"));
        aa3Var.m(jSONObject.optString("title"));
        aa3Var.i(jSONObject.optString("filePath"));
        aa3Var.j(jSONObject.optInt("flags"));
        aa3Var.l(jSONObject.optLong("lastVisitedAt"));
        return aa3Var;
    }

    public static Bundle c(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                FileInputStream fileInputStream = new FileInputStream(str);
                try {
                    Parcel parcelObtain = Parcel.obtain();
                    int size = (int) fileInputStream.getChannel().size();
                    byte[] bArr = new byte[size];
                    fileInputStream.read(bArr, 0, size);
                    parcelObtain.unmarshall(bArr, 0, size);
                    parcelObtain.setDataPosition(0);
                    Bundle bundle = parcelObtain.readBundle(ClassLoader.getSystemClassLoader());
                    if (bundle != null) {
                        bundle.putAll(bundle);
                    }
                    parcelObtain.recycle();
                    fileInputStream.close();
                    return bundle;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (BadParcelableException | IOException | IllegalStateException | NullPointerException e) {
                he3.j(e);
            }
        }
        return null;
    }

    public static boolean d(Bundle bundle, String str) {
        if (str != null && !str.isEmpty()) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(str);
                try {
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.writeBundle(bundle);
                    fileOutputStream.write(parcelObtain.marshall());
                    fileOutputStream.flush();
                    parcelObtain.recycle();
                    fileOutputStream.close();
                    return true;
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                he3.j(e);
            }
        }
        return false;
    }

    public static fa3 e(aa3 aa3Var) {
        Bundle bundleC;
        if (aa3Var != null) {
            String strB = aa3Var.b();
            return (strB == null || strB.isEmpty() || (bundleC = c(strB)) == null) ? ba3.e(aa3Var.d(), aa3Var.g(), aa3Var.f()) : ba3.d(aa3Var.d(), bundleC);
        }
        di2.a("entry cannot be null");
        return null;
    }
}
