package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.util.Base64;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.common.DeliveryMechanism;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class i80 {
    public static final FilenameFilter s = new FilenameFilter() { // from class: h80
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith(".ae");
        }
    };
    public final Context a;
    public final xb0 b;
    public final l80 c;
    public final cl3 d;
    public final f80 e;
    public final if1 f;
    public final e11 g;
    public final l5 h;
    public final gp1 i;
    public final m80 j;
    public final q3 k;
    public final gw2 l;
    public i90 m;
    public zw2 n = null;
    public final yb3 o = new yb3();
    public final yb3 p = new yb3();
    public final yb3 q = new yb3();
    public final AtomicBoolean r = new AtomicBoolean(false);

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements i90.a {
        public a() {
        }

        @Override // i90.a
        public void a(zw2 zw2Var, Thread thread, Throwable th) throws Throwable {
            i80.this.H(zw2Var, thread, th);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements Callable {
        public final /* synthetic */ long c;
        public final /* synthetic */ Throwable e;
        public final /* synthetic */ Thread m;
        public final /* synthetic */ zw2 n;
        public final /* synthetic */ boolean o;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a implements j73 {
            public final /* synthetic */ Executor a;
            public final /* synthetic */ String b;

            public a(Executor executor, String str) {
                this.a = executor;
                this.b = str;
            }

            @Override // defpackage.j73
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public xb3 a(kw2 kw2Var) {
                if (kw2Var != null) {
                    return dc3.g(i80.this.M(), i80.this.l.u(this.a, b.this.o ? this.b : null));
                }
                np1.f().k("Received null app settings, cannot send reports at crash time.");
                return dc3.e(null);
            }
        }

        public b(long j, Throwable th, Thread thread, zw2 zw2Var, boolean z) {
            this.c = j;
            this.e = th;
            this.m = thread;
            this.n = zw2Var;
            this.o = z;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public xb3 call() {
            long jF = i80.F(this.c);
            String strB = i80.this.B();
            if (strB == null) {
                np1.f().d("Tried to write a fatal exception while no session was open.");
                return dc3.e(null);
            }
            i80.this.c.a();
            i80.this.l.q(this.e, this.m, strB, jF);
            i80.this.w(this.c);
            i80.this.t(this.n);
            i80.this.v(new uv(i80.this.f).toString());
            if (!i80.this.b.d()) {
                return dc3.e(null);
            }
            Executor executorC = i80.this.e.c();
            return this.n.a().m(executorC, new a(executorC, strB));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c implements j73 {
        public c() {
        }

        @Override // defpackage.j73
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public xb3 a(Void r1) {
            return dc3.e(Boolean.TRUE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d implements j73 {
        public final /* synthetic */ xb3 a;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a implements Callable {
            public final /* synthetic */ Boolean c;

            /* JADX INFO: renamed from: i80$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
            public class C0036a implements j73 {
                public final /* synthetic */ Executor a;

                public C0036a(Executor executor) {
                    this.a = executor;
                }

                @Override // defpackage.j73
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public xb3 a(kw2 kw2Var) {
                    if (kw2Var == null) {
                        np1.f().k("Received null app settings at app startup. Cannot send cached reports");
                        return dc3.e(null);
                    }
                    i80.this.M();
                    i80.this.l.t(this.a);
                    i80.this.q.e(null);
                    return dc3.e(null);
                }
            }

            public a(Boolean bool) {
                this.c = bool;
            }

            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public xb3 call() {
                if (this.c.booleanValue()) {
                    np1.f().b("Sending cached crash reports...");
                    i80.this.b.c(this.c.booleanValue());
                    Executor executorC = i80.this.e.c();
                    return d.this.a.m(executorC, new C0036a(executorC));
                }
                np1.f().i("Deleting cached crash reports...");
                i80.r(i80.this.K());
                i80.this.l.s();
                i80.this.q.e(null);
                return dc3.e(null);
            }
        }

        public d(xb3 xb3Var) {
            this.a = xb3Var;
        }

        @Override // defpackage.j73
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public xb3 a(Boolean bool) {
            return i80.this.e.h(new a(bool));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class e implements Callable {
        public final /* synthetic */ long c;
        public final /* synthetic */ String e;

        public e(long j, String str) {
            this.c = j;
            this.e = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void call() {
            if (i80.this.J()) {
                return null;
            }
            i80.this.i.g(this.c, this.e);
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class f implements Callable {
        public final /* synthetic */ String c;

        public f(String str) {
            this.c = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void call() {
            i80.this.v(this.c);
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class g implements Callable {
        public final /* synthetic */ long c;

        public g(long j) {
            this.c = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void call() {
            Bundle bundle = new Bundle();
            bundle.putInt("fatal", 1);
            bundle.putLong("timestamp", this.c);
            i80.this.k.a("_ae", bundle);
            return null;
        }
    }

    public i80(Context context, f80 f80Var, if1 if1Var, xb0 xb0Var, e11 e11Var, l80 l80Var, l5 l5Var, cl3 cl3Var, gp1 gp1Var, gw2 gw2Var, m80 m80Var, q3 q3Var) {
        this.a = context;
        this.e = f80Var;
        this.f = if1Var;
        this.b = xb0Var;
        this.g = e11Var;
        this.c = l80Var;
        this.h = l5Var;
        this.d = cl3Var;
        this.i = gp1Var;
        this.j = m80Var;
        this.k = q3Var;
        this.l = gw2Var;
    }

    public static boolean A() {
        try {
            Class.forName("com.google.firebase.crash.FirebaseCrash");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static long C() {
        return F(System.currentTimeMillis());
    }

    public static List D(cu1 cu1Var, String str, e11 e11Var, byte[] bArr) {
        File fileO = e11Var.o(str, "user-data");
        File fileO2 = e11Var.o(str, "keys");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new sv("logs_file", "logs", bArr));
        arrayList.add(new o01("crash_meta_file", "metadata", cu1Var.g()));
        arrayList.add(new o01("session_meta_file", "session", cu1Var.f()));
        arrayList.add(new o01("app_meta_file", "app", cu1Var.a()));
        arrayList.add(new o01("device_meta_file", "device", cu1Var.c()));
        arrayList.add(new o01("os_meta_file", "os", cu1Var.b()));
        arrayList.add(O(cu1Var));
        arrayList.add(new o01("user_meta_file", "user", fileO));
        arrayList.add(new o01("keys_file", "keys", fileO2));
        return arrayList;
    }

    public static long F(long j) {
        return j / 1000;
    }

    public static boolean N(String str, File file, s80.a aVar) {
        if (file == null || !file.exists()) {
            np1.f().k("No minidump data found for session " + str);
        }
        if (aVar == null) {
            np1.f().g("No Tombstones data found for session " + str);
        }
        return (file == null || !file.exists()) && aVar == null;
    }

    public static au1 O(cu1 cu1Var) {
        File fileE = cu1Var.e();
        return (fileE == null || !fileE.exists()) ? new sv("minidump_file", "minidump", new byte[]{0}) : new o01("minidump_file", "minidump", fileE);
    }

    public static byte[] Q(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public static v43.a o(if1 if1Var, l5 l5Var) {
        return v43.a.b(if1Var.f(), l5Var.f, l5Var.g, if1Var.a(), DeliveryMechanism.determineFrom(l5Var.d).getId(), l5Var.h);
    }

    public static v43.b p() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return v43.b.c(CommonUtils.m(), Build.MODEL, Runtime.getRuntime().availableProcessors(), CommonUtils.t(), ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize()), CommonUtils.z(), CommonUtils.n(), Build.MANUFACTURER, Build.PRODUCT);
    }

    public static v43.c q() {
        return v43.c.a(Build.VERSION.RELEASE, Build.VERSION.CODENAME, CommonUtils.A());
    }

    public static void r(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    public final String B() {
        SortedSet sortedSetM = this.l.m();
        if (sortedSetM.isEmpty()) {
            return null;
        }
        return (String) sortedSetM.first();
    }

    public final InputStream E(String str) {
        ClassLoader classLoader = getClass().getClassLoader();
        if (classLoader == null) {
            np1.f().k("Couldn't get Class Loader");
            return null;
        }
        InputStream resourceAsStream = classLoader.getResourceAsStream(str);
        if (resourceAsStream != null) {
            return resourceAsStream;
        }
        np1.f().g("No version control information found");
        return null;
    }

    public String G() {
        InputStream inputStreamE = E("META-INF/version-control-info.textproto");
        if (inputStreamE == null) {
            return null;
        }
        np1.f().b("Read version control info");
        return Base64.encodeToString(Q(inputStreamE), 0);
    }

    public void H(zw2 zw2Var, Thread thread, Throwable th) throws Throwable {
        I(zw2Var, thread, th, false);
    }

    public synchronized void I(zw2 zw2Var, Thread thread, Throwable th, boolean z) throws Throwable {
        try {
            try {
                np1.f().b("Handling uncaught exception \"" + th + "\" from thread " + thread.getName());
                try {
                    ol3.f(this.e.h(new b(System.currentTimeMillis(), th, thread, zw2Var, z)));
                } catch (TimeoutException unused) {
                    np1.f().d("Cannot send reports. Timed out while fetching settings.");
                } catch (Exception e2) {
                    np1.f().e("Error handling uncaught exception", e2);
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public boolean J() {
        i90 i90Var = this.m;
        return i90Var != null && i90Var.a();
    }

    public List K() {
        return this.g.f(s);
    }

    public final xb3 L(long j) {
        if (A()) {
            np1.f().k("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
            return dc3.e(null);
        }
        np1.f().b("Logging app exception event to Firebase Analytics");
        return dc3.c(new ScheduledThreadPoolExecutor(1), new g(j));
    }

    public final xb3 M() {
        ArrayList arrayList = new ArrayList();
        for (File file : K()) {
            try {
                arrayList.add(L(Long.parseLong(file.getName().substring(3))));
            } catch (NumberFormatException unused) {
                np1.f().k("Could not parse app exception timestamp from file " + file.getName());
            }
            file.delete();
        }
        return dc3.f(arrayList);
    }

    public void P(String str) {
        this.e.g(new f(str));
    }

    public void R() {
        try {
            String strG = G();
            if (strG != null) {
                S("com.crashlytics.version-control-info", strG);
                np1.f().g("Saved version control info");
            }
        } catch (IOException e2) {
            np1.f().l("Unable to save version control info", e2);
        }
    }

    public void S(String str, String str2) {
        try {
            this.d.h(str, str2);
        } catch (IllegalArgumentException e2) {
            Context context = this.a;
            if (context != null && CommonUtils.x(context)) {
                throw e2;
            }
            np1.f().d("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    public xb3 T(xb3 xb3Var) {
        if (this.l.l()) {
            np1.f().i("Crash reports are available to be sent.");
            return U().l(new d(xb3Var));
        }
        np1.f().i("No crash reports are available to be sent.");
        this.o.e(Boolean.FALSE);
        return dc3.e(null);
    }

    public final xb3 U() {
        if (this.b.d()) {
            np1.f().b("Automatic data collection is enabled. Allowing upload.");
            this.o.e(Boolean.FALSE);
            return dc3.e(Boolean.TRUE);
        }
        np1.f().b("Automatic data collection is disabled.");
        np1.f().i("Notifying that unsent reports are available.");
        this.o.e(Boolean.TRUE);
        xb3 xb3VarL = this.b.g().l(new c());
        np1.f().b("Waiting for send/deleteUnsentReports to be called.");
        return ol3.i(xb3VarL, this.p.a());
    }

    public final void V(String str) {
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            np1.f().i("ANR feature enabled, but device is API " + i);
            return;
        }
        List historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
        if (historicalProcessExitReasons.size() != 0) {
            this.l.r(str, historicalProcessExitReasons, new gp1(this.g, str), cl3.f(str, this.g, this.e));
        } else {
            np1.f().i("No ApplicationExitInfo available. Session: " + str);
        }
    }

    public void W(long j, String str) {
        this.e.g(new e(j, str));
    }

    public boolean s() {
        if (!this.c.c()) {
            String strB = B();
            return strB != null && this.j.c(strB);
        }
        np1.f().i("Found previous crash marker.");
        this.c.d();
        return true;
    }

    public void t(zw2 zw2Var) {
        u(false, zw2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u(boolean z, zw2 zw2Var) {
        ArrayList arrayList = new ArrayList(this.l.m());
        if (arrayList.size() <= z) {
            np1.f().i("No open sessions to be closed.");
            return;
        }
        String str = (String) arrayList.get(z ? 1 : 0);
        if (zw2Var.b().b.b) {
            V(str);
        } else {
            np1.f().i("ANR feature disabled.");
        }
        if (this.j.c(str)) {
            y(str);
        }
        this.l.i(C(), z != 0 ? (String) arrayList.get(0) : null);
    }

    public final void v(String str) {
        long jC = C();
        np1.f().b("Opening a new session with ID " + str);
        this.j.d(str, String.format(Locale.US, "Crashlytics Android SDK/%s", k80.i()), jC, v43.b(o(this.f, this.h), q(), p()));
        this.i.e(str);
        this.l.n(str, jC);
    }

    public final void w(long j) {
        try {
            if (this.g.e(".ae" + j).createNewFile()) {
            } else {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            np1.f().l("Could not create app exception marker file.", e2);
        }
    }

    public void x(String str, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, zw2 zw2Var) {
        this.n = zw2Var;
        P(str);
        i90 i90Var = new i90(new a(), zw2Var, uncaughtExceptionHandler, this.j);
        this.m = i90Var;
        Thread.setDefaultUncaughtExceptionHandler(i90Var);
    }

    public final void y(String str) {
        np1.f().i("Finalizing native report for session " + str);
        cu1 cu1VarA = this.j.a(str);
        File fileE = cu1VarA.e();
        s80.a aVarD = cu1VarA.d();
        if (N(str, fileE, aVarD)) {
            np1.f().k("No native core present");
            return;
        }
        long jLastModified = fileE.lastModified();
        gp1 gp1Var = new gp1(this.g, str);
        File fileI = this.g.i(str);
        if (!fileI.isDirectory()) {
            np1.f().k("Couldn't create directory to store native session files, aborting.");
            return;
        }
        w(jLastModified);
        List listD = D(cu1VarA, str, this.g, gp1Var.b());
        bu1.b(fileI, listD);
        np1.f().b("CrashlyticsController#finalizePreviousNativeSession");
        this.l.h(str, listD, aVarD);
        gp1Var.a();
    }

    public boolean z(zw2 zw2Var) {
        this.e.b();
        if (J()) {
            np1.f().k("Skipping session finalization because a crash has already occurred.");
            return false;
        }
        np1.f().i("Finalizing previously open sessions.");
        try {
            u(true, zw2Var);
            np1.f().i("Closed all previously open sessions.");
            return true;
        } catch (Exception e2) {
            np1.f().e("Unable to finalize previously open sessions.", e2);
            return false;
        }
    }
}
