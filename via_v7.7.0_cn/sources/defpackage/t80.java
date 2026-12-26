package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class t80 {
    public static final Map f;
    public static final String g;
    public final Context a;
    public final if1 b;
    public final l5 c;
    public final o43 d;
    public final zw2 e;

    static {
        HashMap map = new HashMap();
        f = map;
        map.put("armeabi", 5);
        map.put("armeabi-v7a", 6);
        map.put("arm64-v8a", 9);
        map.put("x86", 0);
        map.put("x86_64", 1);
        g = String.format(Locale.US, "Crashlytics Android SDK/%s", "18.3.7");
    }

    public t80(Context context, if1 if1Var, l5 l5Var, o43 o43Var, zw2 zw2Var) {
        this.a = context;
        this.b = if1Var;
        this.c = l5Var;
        this.d = o43Var;
        this.e = zw2Var;
    }

    public static int f() {
        Integer num;
        String str = Build.CPU_ABI;
        if (TextUtils.isEmpty(str) || (num = (Integer) f.get(str.toLowerCase(Locale.US))) == null) {
            return 7;
        }
        return num.intValue();
    }

    public final s80.a a(s80.a aVar) {
        jg1 jg1VarC;
        if (!this.e.b().b.c || this.c.c.size() <= 0) {
            jg1VarC = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (gv gvVar : this.c.c) {
                arrayList.add(s80.a.AbstractC0050a.a().d(gvVar.c()).b(gvVar.a()).c(gvVar.b()).a());
            }
            jg1VarC = jg1.c(arrayList);
        }
        return s80.a.a().c(aVar.c()).e(aVar.e()).g(aVar.g()).i(aVar.i()).d(aVar.d()).f(aVar.f()).h(aVar.h()).j(aVar.j()).b(jg1VarC).a();
    }

    public final s80.b b() {
        return s80.b().i("18.3.7").e(this.c.a).f(this.b.a()).c(this.c.f).d(this.c.g).h(4);
    }

    public s80.e.d c(s80.a aVar) {
        int i = this.a.getResources().getConfiguration().orientation;
        return s80.e.d.a().f("anr").e(aVar.i()).b(i(i, a(aVar))).c(k(i)).a();
    }

    public s80.e.d d(Throwable th, Thread thread, String str, long j, int i, int i2, boolean z) {
        int i3 = this.a.getResources().getConfiguration().orientation;
        return s80.e.d.a().f(str).e(j).b(j(i3, new wg3(th, this.d), thread, i, i2, z)).c(k(i3)).a();
    }

    public s80 e(String str, long j) {
        return b().j(s(str, j)).a();
    }

    public final s80.e.d.a.b.AbstractC0054a g() {
        return s80.e.d.a.b.AbstractC0054a.a().b(0L).d(0L).c(this.c.e).e(this.c.b).a();
    }

    public final jg1 h() {
        return jg1.f(g());
    }

    public final s80.e.d.a i(int i, s80.a aVar) {
        return s80.e.d.a.a().b(Boolean.valueOf(aVar.c() != 100)).f(i).d(n(aVar)).a();
    }

    public final s80.e.d.a j(int i, wg3 wg3Var, Thread thread, int i2, int i3, boolean z) {
        Boolean boolValueOf;
        ActivityManager.RunningAppProcessInfo runningAppProcessInfoJ = CommonUtils.j(this.c.e, this.a);
        if (runningAppProcessInfoJ != null) {
            boolValueOf = Boolean.valueOf(runningAppProcessInfoJ.importance != 100);
        } else {
            boolValueOf = null;
        }
        return s80.e.d.a.a().b(boolValueOf).f(i).d(o(wg3Var, thread, i2, i3, z)).a();
    }

    public final s80.e.d.c k(int i) {
        jc jcVarA = jc.a(this.a);
        Float fB = jcVarA.b();
        Double dValueOf = fB != null ? Double.valueOf(fB.doubleValue()) : null;
        int iC = jcVarA.c();
        boolean zP = CommonUtils.p(this.a);
        return s80.e.d.c.a().b(dValueOf).c(iC).f(zP).e(i).g(CommonUtils.t() - CommonUtils.a(this.a)).d(CommonUtils.b(Environment.getDataDirectory().getPath())).a();
    }

    public final s80.e.d.a.b.c l(wg3 wg3Var, int i, int i2) {
        return m(wg3Var, i, i2, 0);
    }

    public final s80.e.d.a.b.c m(wg3 wg3Var, int i, int i2, int i3) {
        String str = wg3Var.b;
        String str2 = wg3Var.a;
        StackTraceElement[] stackTraceElementArr = wg3Var.c;
        int i4 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        wg3 wg3Var2 = wg3Var.d;
        if (i3 >= i2) {
            wg3 wg3Var3 = wg3Var2;
            while (wg3Var3 != null) {
                wg3Var3 = wg3Var3.d;
                i4++;
            }
        }
        s80.e.d.a.b.c.AbstractC0057a abstractC0057aD = s80.e.d.a.b.c.a().f(str).e(str2).c(jg1.c(q(stackTraceElementArr, i))).d(i4);
        if (wg3Var2 != null && i4 == 0) {
            abstractC0057aD.b(m(wg3Var2, i, i2, i3 + 1));
        }
        return abstractC0057aD.a();
    }

    public final s80.e.d.a.b n(s80.a aVar) {
        return s80.e.d.a.b.a().b(aVar).e(v()).c(h()).a();
    }

    public final s80.e.d.a.b o(wg3 wg3Var, Thread thread, int i, int i2, boolean z) {
        return s80.e.d.a.b.a().f(y(wg3Var, thread, i, z)).d(l(wg3Var, i, i2)).e(v()).c(h()).a();
    }

    public final s80.e.d.a.b.AbstractC0060e.AbstractC0062b p(StackTraceElement stackTraceElement, s80.e.d.a.b.AbstractC0060e.AbstractC0062b.AbstractC0063a abstractC0063a) {
        long lineNumber = 0;
        long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
        String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
        String fileName = stackTraceElement.getFileName();
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            lineNumber = stackTraceElement.getLineNumber();
        }
        return abstractC0063a.e(jMax).f(str).b(fileName).d(lineNumber).a();
    }

    public final jg1 q(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            arrayList.add(p(stackTraceElement, s80.e.d.a.b.AbstractC0060e.AbstractC0062b.a().c(i)));
        }
        return jg1.c(arrayList);
    }

    public final s80.e.a r() {
        return s80.e.a.a().e(this.b.f()).g(this.c.f).d(this.c.g).f(this.b.a()).b(this.c.h.d()).c(this.c.h.e()).a();
    }

    public final s80.e s(String str, long j) {
        return s80.e.a().l(j).i(str).g(g).b(r()).k(u()).d(t()).h(3).a();
    }

    public final s80.e.c t() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        int iF = f();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jT = CommonUtils.t();
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        boolean z = CommonUtils.z();
        int iN = CommonUtils.n();
        String str = Build.MANUFACTURER;
        return s80.e.c.a().b(iF).f(Build.MODEL).c(iAvailableProcessors).h(jT).d(blockCount).i(z).j(iN).e(str).g(Build.PRODUCT).a();
    }

    public final s80.e.AbstractC0065e u() {
        return s80.e.AbstractC0065e.a().d(3).e(Build.VERSION.RELEASE).b(Build.VERSION.CODENAME).c(CommonUtils.A()).a();
    }

    public final s80.e.d.a.b.AbstractC0058d v() {
        return s80.e.d.a.b.AbstractC0058d.a().d("0").c("0").b(0L).a();
    }

    public final s80.e.d.a.b.AbstractC0060e w(Thread thread, StackTraceElement[] stackTraceElementArr) {
        return x(thread, stackTraceElementArr, 0);
    }

    public final s80.e.d.a.b.AbstractC0060e x(Thread thread, StackTraceElement[] stackTraceElementArr, int i) {
        return s80.e.d.a.b.AbstractC0060e.a().d(thread.getName()).c(i).b(jg1.c(q(stackTraceElementArr, i))).a();
    }

    public final jg1 y(wg3 wg3Var, Thread thread, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(x(thread, wg3Var.c, i));
        if (z) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(w(key, this.d.a(entry.getValue())));
                }
            }
        }
        return jg1.c(arrayList);
    }
}
