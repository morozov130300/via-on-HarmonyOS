package defpackage;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.Collections;
import java.util.UUID;
import mark.via.Shell;
import mark.via.receiver.ReadAloudReceiver;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class pd2 {
    public static final int c;
    public final Context a;
    public final NotificationManager b;

    static {
        c = Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728;
    }

    public pd2(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        if (Build.VERSION.SDK_INT >= 26) {
            notificationManager.deleteNotificationChannel("mark.via.CHANNEL.READ_ALOUD");
            nd2.a();
            notificationManager.createNotificationChannel(md2.a("mark.via.CHANNEL.READ_ALOUD2", context.getString(dc2.Va), 2));
        }
    }

    public final Notification a(td2 td2Var) {
        if (td2Var == null) {
            td2Var = new td2(UUID.randomUUID().toString(), "about:blank", this.a.getString(dc2.rf), Collections.EMPTY_LIST, 0);
        }
        boolean zH = td2Var.h();
        tu1.d dVarK = new tu1.d(this.a, "mark.via.CHANNEL.READ_ALOUD2").n(mb2.Z1).i(td2Var.e()).h(pi3.a.c(td2Var.f())).f(zH ? "progress" : "status").k(zH);
        Intent intent = new Intent(this.a, (Class<?>) Shell.class);
        intent.setAction("mark.via.READ_ALOUD");
        intent.setPackage(this.a.getPackageName());
        Context context = this.a;
        int i = c;
        dVarK.g(PendingIntent.getActivity(context, 0, intent, i));
        Intent intent2 = new Intent(this.a, (Class<?>) ReadAloudReceiver.class);
        intent2.setAction(zH ? "mark.via.receiver.ReadAloudReceiver.PAUSE" : "mark.via.receiver.ReadAloudReceiver.PLAY");
        intent2.putExtra("id", td2Var.b());
        dVarK.a(new tu1.a.C0066a(zH ? mb2.X1 : mb2.Y1, this.a.getString(zH ? dc2.D3 : dc2.E3), PendingIntent.getBroadcast(this.a, 0, intent2, i)).a());
        return dVarK.b();
    }

    public void b(Service service, td2 td2Var) {
        service.startForeground(2, a(td2Var));
    }

    public void c(td2 td2Var) {
        this.b.notify(2, a(td2Var));
    }
}
