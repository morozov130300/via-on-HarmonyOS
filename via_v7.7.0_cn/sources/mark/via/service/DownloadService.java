package mark.via.service;

import android.R;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import defpackage.dc2;
import defpackage.dl0;
import defpackage.he3;
import defpackage.ql0;
import defpackage.qn0;
import defpackage.qz1;
import defpackage.rl0;
import defpackage.sz1;
import defpackage.tu1;
import defpackage.un0;
import defpackage.y93;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mark.via.Shell;
import mark.via.service.DownloadService;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class DownloadService extends Service implements sz1, qz1 {
    public static final int o;
    public qn0 c;
    public dl0 e;
    public boolean m;
    public List n;

    static {
        o = Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728;
    }

    public static /* synthetic */ void a(DownloadService downloadService) {
        downloadService.getClass();
        try {
            downloadService.stopForeground(true);
            downloadService.stopSelf();
        } catch (Exception e) {
            he3.j(e);
        }
    }

    @Override // defpackage.qz1
    public void S(rl0 rl0Var, long j, long j2) {
        f(rl0Var);
    }

    public final void b(Runnable runnable) {
        if (this.m) {
            runnable.run();
            return;
        }
        List arrayList = this.n;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.n = arrayList;
        }
        arrayList.add(runnable);
    }

    public final void c() {
        this.m = true;
        List list = this.n;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.n.clear();
        this.n = null;
    }

    public final void d() {
        Intent intent = new Intent(this, (Class<?>) Shell.class);
        intent.setAction("mark.via.DOWNLOADER");
        intent.setPackage(getPackageName());
        tu1.d dVarM = new tu1.d(getApplicationContext(), "mark.via.FORGROUND").n(R.drawable.stat_sys_download_done).g(PendingIntent.getActivity(this, 0, intent, o)).i(getString(dc2.X)).h(getString(dc2.Y)).m(true);
        dVarM.f("progress");
        startForeground(1, dVarM.b());
    }

    public final void e() {
        b(new Runnable() { // from class: pl0
            @Override // java.lang.Runnable
            public final void run() {
                DownloadService.a(this.c);
            }
        });
    }

    public final void f(rl0 rl0Var) {
        dl0 dl0Var = this.e;
        if (dl0Var == null) {
            return;
        }
        dl0Var.h(rl0Var);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        y93 y93VarQ = y93.q(this);
        this.c = y93VarQ;
        y93VarQ.c(this);
        this.c.d(this);
        dl0 dl0VarE = dl0.e(this);
        this.e = dl0VarE;
        dl0VarE.g();
        d();
        c();
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.c.f(this);
        this.c.e(this);
        super.onDestroy();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        qn0 qn0Var;
        super.onStartCommand(intent, i, i2);
        String action = intent == null ? null : intent.getAction();
        if (action != null && (qn0Var = this.c) != null) {
            switch (action) {
                case "mark.via.receiver.DownloadReceiver.RESUME_ALL":
                    if (qn0Var.k()) {
                        e();
                        break;
                    }
                    break;
                case "mark.via.receiver.DownloadReceiver.PAUSE_ALL":
                    if (!qn0Var.o()) {
                        e();
                        break;
                    }
                    break;
                case "mark.via.receiver.DownloadReceiver.PAUSE":
                case "mark.via.receiver.DownloadReceiver.RESUME":
                    long longExtra = intent.getLongExtra("id", 0L);
                    if (longExtra > 0) {
                        boolean zEquals = "mark.via.receiver.DownloadReceiver.PAUSE".equals(action);
                        qn0 qn0Var2 = this.c;
                        boolean zN = zEquals ? qn0Var2.n(longExtra) : qn0Var2.h(longExtra);
                        if (zEquals && zN && !this.c.g()) {
                            e();
                        }
                        break;
                    }
                    break;
                case "mark.via.receiver.DownloadReceiver.REDOWNLOAD":
                    long longExtra2 = intent.getLongExtra("id", 0L);
                    if (longExtra2 > 0) {
                        this.c.l(longExtra2);
                        break;
                    }
                    break;
            }
        }
        return 1;
    }

    @Override // defpackage.sz1
    public void v(rl0 rl0Var, int i, int i2) {
        f(rl0Var);
        if (ql0.a(i2) || ql0.c(i2) || ql0.f(i2)) {
            un0.f(rl0Var);
            if (this.c.g()) {
                return;
            }
            e();
        }
    }
}
