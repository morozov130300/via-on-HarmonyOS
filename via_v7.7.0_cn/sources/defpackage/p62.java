package defpackage;

import android.app.Activity;
import android.app.AppOpsManager;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Process;
import android.util.Rational;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class p62 {
    public static boolean a(Context context) {
        int i = Build.VERSION.SDK_INT;
        if (i < 24) {
            return false;
        }
        Activity activityA = s20.a(context);
        if (!e(activityA)) {
            return false;
        }
        if (i >= 26) {
            return activityA.enterPictureInPictureMode(z62.a().build());
        }
        activityA.enterPictureInPictureMode();
        return true;
    }

    public static int[] b(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return new int[]{16, 9};
        }
        int[][] iArr = {new int[]{4, 3}, new int[]{3, 4}, new int[]{16, 9}, new int[]{9, 16}, new int[]{1, 1}, new int[]{21, 9}, new int[]{2, 1}};
        int[] iArr2 = new int[2];
        double d = ((double) i) / ((double) i2);
        double d2 = Double.MAX_VALUE;
        for (int i3 = 0; i3 < 7; i3++) {
            int[] iArr3 = iArr[i3];
            double dAbs = Math.abs(d - (((double) iArr3[0]) / ((double) iArr3[1])));
            if (dAbs < d2) {
                iArr2 = iArr3;
                d2 = dAbs;
            }
        }
        return iArr2;
    }

    public static boolean c(Context context) {
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            return true;
        }
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        return (i >= 29 ? appOpsManager.unsafeCheckOpNoThrow("android:picture_in_picture", Process.myUid(), context.getPackageName()) : appOpsManager.checkOpNoThrow("android:picture_in_picture", Process.myUid(), context.getPackageName())) == 0;
    }

    public static boolean d(Context context) {
        Activity activityA;
        return Build.VERSION.SDK_INT >= 24 && (activityA = s20.a(context)) != null && activityA.isInPictureInPictureMode();
    }

    public static boolean e(Context context) {
        return Build.VERSION.SDK_INT >= 24 && context != null && context.getPackageManager().hasSystemFeature("android.software.picture_in_picture");
    }

    public static void f(Context context, int i) {
        RemoteAction remoteActionA;
        Activity activityA = s20.a(context);
        if (Build.VERSION.SDK_INT < 26 || !e(activityA)) {
            return;
        }
        if (i <= 0) {
            activityA.setPictureInPictureParams(z62.a().setActions(Collections.EMPTY_LIST).build());
            return;
        }
        Icon iconA = bo0.a(context, mb2.G1);
        Intent intent = new Intent("mark.via.MEDIA_REWIND");
        intent.setPackage(context.getPackageName());
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
        h62.a();
        RemoteAction remoteActionA2 = g62.a(iconA, context.getString(dc2.Jb), context.getString(dc2.Jb), broadcast);
        Intent intent2 = new Intent("mark.via.MEDIA_PLAY");
        intent2.setPackage(context.getPackageName());
        PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent2, 201326592);
        if (i == 1) {
            Icon iconA2 = bo0.a(context, mb2.r1);
            h62.a();
            remoteActionA = g62.a(iconA2, context.getString(dc2.E3), context.getString(dc2.E3), broadcast2);
        } else {
            Icon iconCreateWithResource = Icon.createWithResource(context, mb2.o1);
            h62.a();
            remoteActionA = g62.a(iconCreateWithResource, context.getString(dc2.D3), context.getString(dc2.D3), broadcast2);
        }
        Icon iconA3 = bo0.a(context, mb2.i0);
        Intent intent3 = new Intent("mark.via.MEDIA_FASTFORWARD");
        intent3.setPackage(context.getPackageName());
        PendingIntent broadcast3 = PendingIntent.getBroadcast(context, 0, intent3, 201326592);
        h62.a();
        RemoteAction remoteActionA3 = g62.a(iconA3, context.getString(dc2.c5), context.getString(dc2.c5), broadcast3);
        ArrayList arrayList = new ArrayList();
        arrayList.add(remoteActionA2);
        arrayList.add(remoteActionA);
        arrayList.add(remoteActionA3);
        activityA.setPictureInPictureParams(z62.a().setActions(arrayList).build());
    }

    public static void g(Context context, int i, int i2) {
        Activity activityA = s20.a(context);
        if (Build.VERSION.SDK_INT < 26 || !e(activityA)) {
            return;
        }
        int[] iArrB = b(i, i2);
        activityA.setPictureInPictureParams(z62.a().setAspectRatio(new Rational(iArrB[0], iArrB[1])).build());
    }
}
