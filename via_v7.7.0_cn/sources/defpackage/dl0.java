package defpackage;

import android.R;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import mark.via.Shell;
import mark.via.receiver.DownloadReceiver;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class dl0 {
    public static final int d;
    public static volatile dl0 e;
    public final Context a;
    public final wv1 b;
    public final HashMap c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a {
        public final int a;
        public final long b;
        public long c = System.currentTimeMillis();
        public long d = SystemClock.elapsedRealtime();
        public int e;

        public a(long j) {
            this.b = j;
            this.a = e(j);
        }

        public long a() {
            return this.c;
        }

        public long b() {
            return this.d;
        }

        public int c() {
            return this.a;
        }

        public int d() {
            return this.e;
        }

        public final int e(long j) {
            return (int) (j ^ (j >>> 32));
        }

        public void f(long j) {
            this.d = j;
        }

        public void g(int i) {
            this.e = i;
        }
    }

    static {
        d = Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728;
    }

    public dl0(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = wv1.f(applicationContext);
        this.c = new HashMap();
    }

    public static dl0 e(Context context) {
        if (e == null) {
            synchronized (dl0.class) {
                try {
                    if (e == null) {
                        e = new dl0(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e;
    }

    public final String a(Context context, rl0 rl0Var) {
        if (rl0Var.r() <= 0 || rl0Var.p() <= 0) {
            return context.getString(dc2.G3);
        }
        int iR = (int) ((rl0Var.r() - rl0Var.c()) / rl0Var.p());
        if (iR <= 60) {
            return context.getResources().getQuantityString(bc2.g, iR, Integer.valueOf(iR));
        }
        int i = iR / 60;
        if (i <= 120) {
            return context.getResources().getQuantityString(bc2.e, i, Integer.valueOf(i));
        }
        int i2 = i / 60;
        return i2 <= 12 ? context.getResources().getQuantityString(bc2.c, i2, Integer.valueOf(i2)) : context.getString(dc2.G3);
    }

    public void b(long j) {
        a aVar = (a) this.c.remove(Long.valueOf(j));
        if (aVar == null) {
            return;
        }
        he3.a("cancel notification: %d", Long.valueOf(j));
        this.b.a(aVar.c());
    }

    public final String c(Context context, long j) {
        return uu.w(context, j);
    }

    public final String d(Context context, String str) {
        return (str == null || str.isEmpty()) ? context.getString(dc2.H3) : context.getString(dc2.I3, str);
    }

    public final int f(int i) {
        if (ql0.e(i)) {
            return 1;
        }
        if (ql0.b(i)) {
            return 2;
        }
        if (ql0.f(i)) {
            return 3;
        }
        if (ql0.d(i)) {
            return 4;
        }
        return ql0.c(i) ? 5 : 0;
    }

    public void g() {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        this.b.c(cl0.a("mark.via.GENERAL_GROUP", this.a.getString(dc2.Qc)));
        this.b.e("mark.via.DOWNLOAD_FORGROUND");
        ArrayList arrayList = new ArrayList();
        nd2.a();
        NotificationChannel notificationChannelA = md2.a("mark.via.FORGROUND", this.a.getString(dc2.R8), 2);
        notificationChannelA.setShowBadge(false);
        arrayList.add(notificationChannelA);
        nd2.a();
        NotificationChannel notificationChannelA2 = md2.a("mark.via.DOWNLOAD", this.a.getString(dc2.Q8), 2);
        notificationChannelA2.setGroup("mark.via.GENERAL_GROUP");
        arrayList.add(notificationChannelA2);
        this.b.d(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:50:0x01da  */
    /* JADX WARN: Code duplicated, block: B:54:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:61:0x0201  */
    /* JADX WARN: Code duplicated, block: B:62:0x0204  */
    /* JADX WARN: Code duplicated, block: B:65:0x021d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0220  */
    /* JADX WARN: Code duplicated, block: B:69:0x0226  */
    /* JADX WARN: Code duplicated, block: B:70:0x0229  */
    public void h(rl0 rl0Var) {
        rl0 rl0Var2;
        String string;
        String str;
        int i;
        String str2;
        int i2;
        int i3;
        a aVar = (a) this.c.get(Long.valueOf(rl0Var.j()));
        int iF = f(rl0Var.q());
        if (aVar == null || iF != aVar.d() || SystemClock.elapsedRealtime() - aVar.b() >= 1000) {
            if (aVar == null) {
                if (y93.q(this.a).r(rl0Var.j()) == null) {
                    return;
                }
                aVar = new a(rl0Var.j());
                this.c.put(Long.valueOf(rl0Var.j()), aVar);
            }
            aVar.g(iF);
            aVar.f(SystemClock.elapsedRealtime());
            tu1.d dVar = new tu1.d(this.a, "mark.via.DOWNLOAD");
            dVar.p(aVar.a());
            int iQ = rl0Var.q();
            boolean zD = ql0.d(iQ);
            boolean zF = ql0.f(iQ);
            boolean zC = ql0.c(iQ);
            boolean zE = ql0.e(iQ);
            boolean zB = ql0.b(iQ);
            dVar.i(rl0Var.l());
            dVar.k(zD && !zF);
            dVar.e(!zD || zF);
            String str3 = "status";
            if (zE || zB) {
                rl0Var2 = rl0Var;
                Context context = this.a;
                dVar.h(zE ? context.getString(dc2.F3) : d(context, rl0Var2.d()));
                dVar.n(zE ? R.drawable.stat_sys_download_done : mb2.W1);
                dVar.f(zE ? "status" : "err");
            } else {
                String string2 = this.a.getString(dc2.g8);
                long jR = rl0Var.r();
                Context context2 = this.a;
                String string3 = jR <= 0 ? context2.getString(dc2.U3, c(context2, rl0Var.c())) : context2.getString(dc2.T3, c(context2, rl0Var.c()), c(this.a, rl0Var.r()));
                if (zC) {
                    str = string3 + string2 + this.a.getString(dc2.W3);
                } else {
                    if (zF) {
                        str = string3 + string2 + this.a.getString(dc2.X3);
                    } else {
                        long jP = rl0Var.p();
                        Context context3 = this.a;
                        if (jP <= r14) {
                            string = context3.getString(dc2.V3);
                        } else {
                            string = c(context3, rl0Var.p()) + "/s";
                        }
                        if (rl0Var.r() > r14) {
                            rl0Var2 = rl0Var;
                            str = string3 + string2 + string + string2 + a(this.a, rl0Var2);
                        } else {
                            rl0Var2 = rl0Var;
                            str = string3 + string2 + string;
                        }
                    }
                    dVar.h(str);
                    dVar.o(new tu1.b().h(str));
                    if (rl0Var2.r() > 0) {
                        dVar.l(100, (int) ((rl0Var2.c() / rl0Var2.r()) * 100.0f), false);
                    } else {
                        dVar.l(100, 50, true);
                    }
                    if (zD || zF) {
                        i = mb2.X1;
                    } else {
                        i = R.drawable.stat_sys_download;
                    }
                    dVar.n(i);
                    if (zD && !zF) {
                        str3 = "progress";
                    }
                    dVar.f(str3);
                    Intent intent = new Intent(this.a, (Class<?>) DownloadReceiver.class);
                    if (zD) {
                        str2 = "mark.via.receiver.DownloadReceiver.PAUSE";
                    } else {
                        str2 = "mark.via.receiver.DownloadReceiver.RESUME";
                    }
                    intent.setAction(str2);
                    intent.putExtra("id", rl0Var2.j());
                    PendingIntent broadcast = PendingIntent.getBroadcast(this.a, 0, intent, d);
                    if (zD) {
                        i2 = mb2.X1;
                    } else {
                        i2 = mb2.Y1;
                    }
                    Context context4 = this.a;
                    if (zD) {
                        i3 = dc2.D3;
                    } else {
                        i3 = dc2.E3;
                    }
                    dVar.a(new tu1.a.C0066a(i2, context4.getString(i3), broadcast).a());
                }
                rl0Var2 = rl0Var;
                dVar.h(str);
                dVar.o(new tu1.b().h(str));
                if (rl0Var2.r() > 0) {
                    dVar.l(100, (int) ((rl0Var2.c() / rl0Var2.r()) * 100.0f), false);
                } else {
                    dVar.l(100, 50, true);
                }
                if (zD) {
                    i = mb2.X1;
                } else {
                    i = mb2.X1;
                }
                dVar.n(i);
                if (zD) {
                    str3 = "progress";
                }
                dVar.f(str3);
                Intent intent2 = new Intent(this.a, (Class<?>) DownloadReceiver.class);
                if (zD) {
                    str2 = "mark.via.receiver.DownloadReceiver.PAUSE";
                } else {
                    str2 = "mark.via.receiver.DownloadReceiver.RESUME";
                }
                intent2.setAction(str2);
                intent2.putExtra("id", rl0Var2.j());
                PendingIntent broadcast2 = PendingIntent.getBroadcast(this.a, 0, intent2, d);
                if (zD) {
                    i2 = mb2.X1;
                } else {
                    i2 = mb2.Y1;
                }
                Context context5 = this.a;
                if (zD) {
                    i3 = dc2.D3;
                } else {
                    i3 = dc2.E3;
                }
                dVar.a(new tu1.a.C0066a(i2, context5.getString(i3), broadcast2).a());
            }
            if (zE) {
                dVar.g(PendingIntent.getActivity(this.a, 0, rh1.b(rl0Var2), d));
            } else {
                Intent intent3 = new Intent(this.a, (Class<?>) Shell.class);
                intent3.setAction("mark.via.DOWNLOADER");
                intent3.setPackage(this.a.getPackageName());
                dVar.g(PendingIntent.getActivity(this.a, 0, intent3, d));
            }
            if (zE || zB) {
                this.b.a(aVar.c());
            }
            this.b.h(aVar.c(), dVar.b());
        }
    }
}
