package defpackage;

import android.app.ActivityManager;
import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class xd4 {
    public final /* synthetic */ zd4 a;

    public xd4(zd4 zd4Var) {
        this.a = zd4Var;
    }

    public final void a() {
        this.a.h();
        if (this.a.a.F().v(this.a.a.a().a())) {
            this.a.a.F().l.a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                this.a.a.d().v().a("Detected application was in foreground");
                c(this.a.a.a().a(), false);
            }
        }
    }

    public final void b(long j, boolean z) {
        this.a.h();
        this.a.u();
        if (this.a.a.F().v(j)) {
            this.a.a.F().l.a(true);
            cl4.b();
            if (this.a.a.z().B(null, a24.p0)) {
                this.a.a.B().v();
            }
        }
        this.a.a.F().o.b(j);
        if (this.a.a.F().l.b()) {
            c(j, z);
        }
    }

    public final void c(long j, boolean z) {
        this.a.h();
        if (this.a.a.o()) {
            this.a.a.F().o.b(j);
            this.a.a.d().v().b("Session started, time", Long.valueOf(this.a.a.a().b()));
            long j2 = j / 1000;
            this.a.a.I().M("auto", "_sid", Long.valueOf(j2), j);
            this.a.a.F().p.b(j2);
            this.a.a.F().l.a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j2);
            if (this.a.a.z().B(null, a24.d0) && z) {
                bundle.putLong("_aib", 1L);
            }
            this.a.a.I().v("auto", "_s", j, bundle);
            qi4.b();
            if (this.a.a.z().B(null, a24.g0)) {
                String strA = this.a.a.F().u.a();
                if (TextUtils.isEmpty(strA)) {
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("_ffr", strA);
                this.a.a.I().v("auto", "_ssr", j, bundle2);
            }
        }
    }
}
