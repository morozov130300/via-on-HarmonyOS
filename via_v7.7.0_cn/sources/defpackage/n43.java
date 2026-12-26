package defpackage;

import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class n43 {
    public static n43 c;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static n43 c() {
        n43 n43Var = c;
        if (n43Var != null) {
            return n43Var;
        }
        n43 n43Var2 = new n43();
        c = n43Var2;
        return n43Var2;
    }

    public final String a(String str, int i) {
        return str + ':' + i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    public final int b(SslError sslError) {
        if (sslError == null) {
            return 0;
        }
        boolean zHasError = sslError.hasError(3);
        ?? r1 = zHasError;
        if (sslError.hasError(4)) {
            r1 = (zHasError ? 1 : 0) | 2;
        }
        ?? r2 = r1;
        if (sslError.hasError(1)) {
            r2 = (r1 == true ? 1 : 0) | 4;
        }
        ?? r3 = r2;
        if (sslError.hasError(2)) {
            r3 = (r2 == true ? 1 : 0) | 8;
        }
        ?? r4 = r3;
        if (sslError.hasError(0)) {
            r4 = (r3 == true ? 1 : 0) | 16;
        }
        return sslError.hasError(5) ? r4 | 32 : r4;
    }

    public int d(String str) {
        Integer num;
        if (str == null || str.isEmpty() || (num = (Integer) this.a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public void e(String str, int i) {
        if (str == null || str.isEmpty()) {
            return;
        }
        this.a.put(str, Integer.valueOf(i));
    }

    public List f(String str, SslError sslError) {
        return (List) this.b.remove(a(str, b(sslError)));
    }

    public boolean g(String str, SslError sslError, SslErrorHandler sslErrorHandler) {
        String strA = a(str, b(sslError));
        List list = (List) this.b.get(strA);
        if (list != null) {
            list.add(sslErrorHandler);
            return true;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(sslErrorHandler);
        this.b.put(strA, arrayList);
        return false;
    }
}
