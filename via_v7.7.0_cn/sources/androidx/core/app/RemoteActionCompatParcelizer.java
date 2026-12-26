package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.zl3;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(zl3 zl3Var) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.a = (IconCompat) zl3Var.v(remoteActionCompat.a, 1);
        remoteActionCompat.b = zl3Var.l(remoteActionCompat.b, 2);
        remoteActionCompat.c = zl3Var.l(remoteActionCompat.c, 3);
        remoteActionCompat.d = (PendingIntent) zl3Var.r(remoteActionCompat.d, 4);
        remoteActionCompat.e = zl3Var.h(remoteActionCompat.e, 5);
        remoteActionCompat.f = zl3Var.h(remoteActionCompat.f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, zl3 zl3Var) {
        zl3Var.x(false, false);
        zl3Var.M(remoteActionCompat.a, 1);
        zl3Var.D(remoteActionCompat.b, 2);
        zl3Var.D(remoteActionCompat.c, 3);
        zl3Var.H(remoteActionCompat.d, 4);
        zl3Var.z(remoteActionCompat.e, 5);
        zl3Var.z(remoteActionCompat.f, 6);
    }
}
