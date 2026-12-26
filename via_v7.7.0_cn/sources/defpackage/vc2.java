package defpackage;

import android.content.Context;
import android.content.Intent;
import mark.via.service.ReadAloudService;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class vc2 {
    public static void a(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) ReadAloudService.class);
        intent.setAction("mark.via.receiver.ReadAloudReceiver.PAUSE");
        if (str != null) {
            intent.putExtra("id", str);
        }
        q20.l(context, intent);
    }

    public static void b(Context context, String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) ReadAloudService.class);
        intent.setAction("mark.via.receiver.ReadAloudReceiver.PLAY");
        intent.putExtra("id", str);
        q20.l(context, intent);
    }

    public static void c(Context context, String str, int i) {
        if (str == null || str.isEmpty()) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) ReadAloudService.class);
        intent.setAction("mark.via.receiver.ReadAloudReceiver.PLAY");
        intent.putExtra("id", str);
        intent.putExtra("index", i);
        q20.l(context, intent);
    }

    public static void d(Context context) {
        Intent intent = new Intent(context, (Class<?>) ReadAloudService.class);
        intent.setAction("mark.via.receiver.ReadAloudReceiver.STOP");
        q20.l(context, intent);
    }
}
