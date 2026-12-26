package mark.via.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.he3;
import mark.via.service.DownloadService;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class DownloadReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        he3.a("receive action: %s", action);
        if ("mark.via.receiver.DownloadReceiver.PAUSE".equals(action) || "mark.via.receiver.DownloadReceiver.RESUME".equals(action) || "mark.via.receiver.DownloadReceiver.REDOWNLOAD".equals(action)) {
            Intent intent2 = new Intent(context.getApplicationContext(), (Class<?>) DownloadService.class);
            intent2.setAction(action);
            intent2.putExtra("id", intent.getLongExtra("id", 0L));
            try {
                context.startService(intent2);
                return;
            } catch (Exception e) {
                he3.b(e);
                return;
            }
        }
        if ("mark.via.receiver.DownloadReceiver.RESUME_ALL".equals(action) || "mark.via.receiver.DownloadReceiver.PAUSE_ALL".equals(action)) {
            Intent intent3 = new Intent(context.getApplicationContext(), (Class<?>) DownloadService.class);
            intent3.setAction(action);
            try {
                context.startService(intent3);
            } catch (Exception e2) {
                he3.b(e2);
            }
        }
    }
}
