package defpackage;

import android.content.Context;
import android.content.Intent;
import mark.via.service.DownloadService;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class tk0 {
    public static void a(Context context, long j) {
        Intent intent = new Intent(context, (Class<?>) DownloadService.class);
        intent.setAction("mark.via.receiver.DownloadReceiver.PAUSE");
        intent.putExtra("id", j);
        e(context, intent);
    }

    public static void b(Context context, long j) {
        Intent intent = new Intent(context, (Class<?>) DownloadService.class);
        intent.setAction("mark.via.receiver.DownloadReceiver.REDOWNLOAD");
        intent.putExtra("id", j);
        e(context, intent);
    }

    public static void c(Context context, long j) {
        Intent intent = new Intent(context, (Class<?>) DownloadService.class);
        intent.setAction("mark.via.receiver.DownloadReceiver.RESUME");
        intent.putExtra("id", j);
        e(context, intent);
    }

    public static void d(Context context) {
        Intent intent = new Intent(context, (Class<?>) DownloadService.class);
        intent.setAction("mark.via.receiver.DownloadReceiver.PAUSE_ALL");
        e(context, intent);
    }

    public static void e(Context context, Intent intent) {
        try {
            q20.l(context, intent);
        } catch (IllegalStateException e) {
            he3.b(e);
        }
    }
}
