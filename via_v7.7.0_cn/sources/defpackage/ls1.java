package defpackage;

import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ls1 {
    public static final Charset b = Charset.forName("UTF-8");
    public final e11 a;

    public ls1(e11 e11Var) {
        this.a = e11Var;
    }

    public static Map d(String str) {
        JSONObject jSONObject = new JSONObject(str);
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, j(jSONObject, next));
        }
        return map;
    }

    public static String f(Map map) {
        return new JSONObject(map).toString();
    }

    public static void i(File file) {
        if (file.exists() && file.delete()) {
            np1.f().g("Deleted corrupt file: " + file.getAbsolutePath());
        }
    }

    public static String j(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str, null);
    }

    public File a(String str) {
        return this.a.o(str, "internal-keys");
    }

    public File b(String str) {
        return this.a.o(str, "keys");
    }

    public File c(String str) {
        return this.a.o(str, "user-data");
    }

    public final String e(String str) {
        return j(new JSONObject(str), "userId");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [long] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v6 */
    public Map g(String str, boolean z) throws Throwable {
        FileInputStream fileInputStream;
        Exception e;
        File fileA = z ? a(str) : b(str);
        if (fileA.exists()) {
            ?? length = fileA.length();
            if (length != 0) {
                ?? r8 = 0;
                try {
                    try {
                        fileInputStream = new FileInputStream(fileA);
                        try {
                            Map mapD = d(CommonUtils.D(fileInputStream));
                            CommonUtils.e(fileInputStream, "Failed to close user metadata file.");
                            return mapD;
                        } catch (Exception e2) {
                            e = e2;
                            np1.f().l("Error deserializing user metadata.", e);
                            i(fileA);
                            CommonUtils.e(fileInputStream, "Failed to close user metadata file.");
                            return Collections.EMPTY_MAP;
                        }
                    } catch (Throwable th) {
                        th = th;
                        r8 = length;
                        CommonUtils.e(r8, "Failed to close user metadata file.");
                        throw th;
                    }
                } catch (Exception e3) {
                    fileInputStream = null;
                    e = e3;
                } catch (Throwable th2) {
                    th = th2;
                    CommonUtils.e(r8, "Failed to close user metadata file.");
                    throw th;
                }
            }
        }
        i(fileA);
        return Collections.EMPTY_MAP;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.Closeable] */
    public String h(String str) throws Throwable {
        FileInputStream fileInputStream;
        File fileC = c(str);
        ?? r4 = 0;
        if (fileC.exists()) {
            ?? r3 = (fileC.length() > 0L ? 1 : (fileC.length() == 0L ? 0 : -1));
            try {
                if (r3 != 0) {
                    try {
                        fileInputStream = new FileInputStream(fileC);
                        try {
                            String strE = e(CommonUtils.D(fileInputStream));
                            np1.f().b("Loaded userId " + strE + " for session " + str);
                            CommonUtils.e(fileInputStream, "Failed to close user metadata file.");
                            return strE;
                        } catch (Exception e) {
                            e = e;
                            np1.f().l("Error deserializing user metadata.", e);
                            i(fileC);
                            CommonUtils.e(fileInputStream, "Failed to close user metadata file.");
                            return null;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        fileInputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        CommonUtils.e(r4, "Failed to close user metadata file.");
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                r4 = r3;
            }
        }
        np1.f().b("No userId set for session " + str);
        i(fileC);
        return null;
    }

    public void k(String str, Map map, boolean z) throws Throwable {
        File fileA = z ? a(str) : b(str);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String strF = f(map);
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileA), b));
                try {
                    bufferedWriter2.write(strF);
                    bufferedWriter2.flush();
                    CommonUtils.e(bufferedWriter2, "Failed to close key/value metadata file.");
                } catch (Exception e) {
                    e = e;
                    bufferedWriter = bufferedWriter2;
                    np1.f().l("Error serializing key/value metadata.", e);
                    i(fileA);
                    CommonUtils.e(bufferedWriter, "Failed to close key/value metadata file.");
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    CommonUtils.e(bufferedWriter, "Failed to close key/value metadata file.");
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }
}
