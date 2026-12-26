package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class qh2 {
    public static void a(Context context) {
        File file = new File(context.getFilesDir(), "RESTORED_TABS");
        File file2 = new File(context.getFilesDir(), "RESTORED_TABS.json");
        if (file.exists()) {
            file.delete();
        }
        if (file2.exists()) {
            file2.delete();
        }
    }

    public static fa3 b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("URL");
        if (strOptString.isEmpty()) {
            return null;
        }
        String strOptString2 = jSONObject.optString("TITLE");
        Bundle bundle = new Bundle();
        bundle.putString("URL", strOptString);
        if (!strOptString2.isEmpty()) {
            bundle.putString("TITLE", strOptString2);
        }
        return new lv(bundle);
    }

    public static gb3 c(Context context) {
        List listF;
        Bundle bundleE;
        gb3 gb3Var = new gb3();
        File file = new File(context.getFilesDir(), "RESTORED_TABS");
        File file2 = new File(context.getFilesDir(), "RESTORED_TABS.json");
        if (file.isFile() && (bundleE = e(file)) != null && !bundleE.isEmpty()) {
            int i = bundleE.getInt("cur", 0);
            int[] iArr = new int[bundleE.size()];
            int i2 = 0;
            for (String str : bundleE.keySet()) {
                if (str.startsWith("tab_")) {
                    String strSubstring = str.substring(4);
                    if (TextUtils.isDigitsOnly(strSubstring)) {
                        iArr[i2] = Integer.parseInt(strSubstring);
                        i2++;
                    }
                }
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i2);
            Arrays.sort(iArrCopyOf);
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < i2; i3++) {
                Bundle bundle = bundleE.getBundle("tab_" + iArrCopyOf[i3]);
                if (bundle != null) {
                    arrayList.add(new lv(bundle));
                } else if (i < i3) {
                    i--;
                }
            }
            if (!arrayList.isEmpty()) {
                gb3Var.e(arrayList);
                gb3Var.d(Math.min(arrayList.size() - 1, Math.max(i, 0)));
                return gb3Var;
            }
        }
        if (file2.isFile() && (listF = f(file2)) != null && !listF.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            int size = listF.size();
            JSONObject jSONObject = (JSONObject) listF.get(size - 1);
            int iOptInt = -1;
            if (jSONObject.has("INDEX")) {
                iOptInt = jSONObject.optInt("INDEX", -1);
                size--;
            }
            for (int i4 = 0; i4 < size; i4++) {
                fa3 fa3VarB = b((JSONObject) listF.get(i4));
                if (fa3VarB != null) {
                    arrayList2.add(fa3VarB);
                } else if (i4 < iOptInt) {
                    iOptInt--;
                }
            }
            if (!arrayList2.isEmpty()) {
                gb3Var.e(arrayList2);
                gb3Var.d(Math.min(arrayList2.size() - 1, Math.max(iOptInt, 0)));
            }
        }
        return gb3Var;
    }

    public static boolean d(Context context) {
        if (new File(context.getFilesDir(), "RESTORED_TABS").isFile()) {
            return true;
        }
        return new File(context.getFilesDir(), "RESTORED_TABS.json").isFile();
    }

    public static Bundle e(File file) {
        if (file != null && file.exists()) {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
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
            } catch (IOException | NullPointerException e) {
                he3.j(e);
            }
        }
        return null;
    }

    public static List f(File file) {
        if (file != null && file.exists()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                try {
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            bufferedReader.close();
                            return arrayList;
                        }
                        if (!line.isEmpty()) {
                            arrayList.add(new JSONObject(line));
                        }
                    }
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException | NullPointerException | JSONException e) {
                he3.j(e);
            }
        }
        return null;
    }
}
