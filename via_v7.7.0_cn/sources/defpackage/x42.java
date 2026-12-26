package defpackage;

import com.tuyafeng.wormhole.AndroidPasswordCsv;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class x42 {
    public static List a(BufferedReader bufferedReader) {
        List<c52> listA = AndroidPasswordCsv.a.a(bufferedReader);
        if (listA == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(listA.size());
        for (c52 c52Var : listA) {
            t22 t22Var = new t22(c52Var.e(), c52Var.c());
            t22Var.j(UUID.randomUUID().toString());
            t22Var.k(c52Var.a());
            t22Var.o(c52Var.d());
            t22Var.l(c52Var.b());
            t22Var.i(System.currentTimeMillis());
            t22Var.n(t22Var.a());
            arrayList.add(t22Var);
        }
        return arrayList;
    }

    public static void b(BufferedWriter bufferedWriter, List list) throws IOException {
        bufferedWriter.append("name,url,username,password,note").append('\n');
        Iterator it = list.iterator();
        while (it.hasNext()) {
            t22 t22Var = (t22) it.next();
            String strB = b52.a.b(t22Var.c(), t22Var.g(), t22Var.h(), t22Var.e(), t22Var.d());
            if (strB != null) {
                bufferedWriter.append((CharSequence) strB).append('\n');
            }
        }
    }
}
