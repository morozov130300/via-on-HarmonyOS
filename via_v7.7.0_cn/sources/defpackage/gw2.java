package defpackage;

import android.app.ApplicationExitInfo;
import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class gw2 {
    public final t80 a;
    public final g90 b;
    public final lc0 c;
    public final gp1 d;
    public final cl3 e;

    public gw2(t80 t80Var, g90 g90Var, lc0 lc0Var, gp1 gp1Var, cl3 cl3Var) {
        this.a = t80Var;
        this.b = g90Var;
        this.c = lc0Var;
        this.d = gp1Var;
        this.e = cl3Var;
    }

    public static s80.a e(ApplicationExitInfo applicationExitInfo) {
        String strF = null;
        try {
            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
            if (traceInputStream != null) {
                strF = f(traceInputStream);
            }
        } catch (IOException e) {
            np1.f().k("Could not get input trace in application exit info: " + applicationExitInfo.toString() + " Error: " + e);
        }
        return s80.a.a().c(applicationExitInfo.getImportance()).e(applicationExitInfo.getProcessName()).g(applicationExitInfo.getReason()).i(applicationExitInfo.getTimestamp()).d(applicationExitInfo.getPid()).f(applicationExitInfo.getPss()).h(applicationExitInfo.getRss()).j(strF).a();
    }

    public static String f(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public static gw2 g(Context context, if1 if1Var, e11 e11Var, l5 l5Var, gp1 gp1Var, cl3 cl3Var, o43 o43Var, zw2 zw2Var, dz1 dz1Var) {
        return new gw2(new t80(context, if1Var, l5Var, o43Var, zw2Var), new g90(e11Var, zw2Var), lc0.b(context, zw2Var, dz1Var), gp1Var, cl3Var);
    }

    public static List k(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(s80.c.a().b((String) entry.getKey()).c((String) entry.getValue()).a());
        }
        Collections.sort(arrayList, new Comparator() { // from class: ew2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((s80.c) obj).b().compareTo(((s80.c) obj2).b());
            }
        });
        return arrayList;
    }

    public final s80.e.d c(s80.e.d dVar) {
        return d(dVar, this.d, this.e);
    }

    public final s80.e.d d(s80.e.d dVar, gp1 gp1Var, cl3 cl3Var) {
        s80.e.d.b bVarG = dVar.g();
        String strC = gp1Var.c();
        if (strC != null) {
            bVarG.d(s80.e.d.AbstractC0064d.a().b(strC).a());
        } else {
            np1.f().i("No log data to include with this event.");
        }
        List listK = k(cl3Var.d());
        List listK2 = k(cl3Var.e());
        if (!listK.isEmpty() || !listK2.isEmpty()) {
            bVarG.b(dVar.b().g().c(jg1.c(listK)).e(jg1.c(listK2)).a());
        }
        return bVarG.a();
    }

    public void h(String str, List list, s80.a aVar) {
        np1.f().b("SessionReportingCoordinator#finalizeSessionWithNativeEvent");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            s80.d.b bVarC = ((au1) it.next()).c();
            if (bVarC != null) {
                arrayList.add(bVarC);
            }
        }
        this.b.l(str, s80.d.a().b(jg1.c(arrayList)).a(), aVar);
    }

    public void i(long j, String str) {
        this.b.k(str, j);
    }

    public final ApplicationExitInfo j(String str, List list) {
        long jQ = this.b.q(str);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoA = uv2.a(it.next());
            if (applicationExitInfoA.getTimestamp() < jQ) {
                return null;
            }
            if (applicationExitInfoA.getReason() == 6) {
                return applicationExitInfoA;
            }
        }
        return null;
    }

    public boolean l() {
        return this.b.r();
    }

    public SortedSet m() {
        return this.b.p();
    }

    public void n(String str, long j) {
        this.b.x(this.a.e(str, j));
    }

    public final boolean o(xb3 xb3Var) {
        if (!xb3Var.k()) {
            np1.f().l("Crashlytics report could not be enqueued to DataTransport", xb3Var.g());
            return false;
        }
        h90 h90Var = (h90) xb3Var.h();
        np1.f().b("Crashlytics report successfully enqueued to DataTransport: " + h90Var.d());
        File fileC = h90Var.c();
        if (fileC.delete()) {
            np1.f().b("Deleted report file: " + fileC.getPath());
            return true;
        }
        np1.f().k("Crashlytics could not delete report file: " + fileC.getPath());
        return true;
    }

    public final void p(Throwable th, Thread thread, String str, String str2, long j, boolean z) {
        this.b.w(c(this.a.d(th, thread, str2, j, 4, 8, z)), str, str2.equals("crash"));
    }

    public void q(Throwable th, Thread thread, String str, long j) {
        np1.f().i("Persisting fatal event for session " + str);
        p(th, thread, str, "crash", j, true);
    }

    public void r(String str, List list, gp1 gp1Var, cl3 cl3Var) {
        ApplicationExitInfo applicationExitInfoJ = j(str, list);
        if (applicationExitInfoJ == null) {
            np1.f().i("No relevant ApplicationExitInfo occurred during session: " + str);
            return;
        }
        s80.e.d dVarC = this.a.c(e(applicationExitInfoJ));
        np1.f().b("Persisting anr for session " + str);
        this.b.w(d(dVarC, gp1Var, cl3Var), str, true);
    }

    public void s() {
        this.b.i();
    }

    public xb3 t(Executor executor) {
        return u(executor, null);
    }

    public xb3 u(Executor executor, String str) {
        List<h90> listU = this.b.u();
        ArrayList arrayList = new ArrayList();
        for (h90 h90Var : listU) {
            if (str == null || str.equals(h90Var.d())) {
                arrayList.add(this.c.c(h90Var, str != null).e(executor, new u20() { // from class: fw2
                    @Override // defpackage.u20
                    public final Object a(xb3 xb3Var) {
                        return Boolean.valueOf(this.a.o(xb3Var));
                    }
                }));
            }
        }
        return dc3.f(arrayList);
    }
}
