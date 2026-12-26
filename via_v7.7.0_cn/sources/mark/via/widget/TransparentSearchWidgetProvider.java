package mark.via.widget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.widget.RemoteViews;
import defpackage.ub2;
import defpackage.yb2;
import mark.via.Shell;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class TransparentSearchWidgetProvider extends AppWidgetProvider {
    public static final int a;

    static {
        a = Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728;
    }

    public final PendingIntent a(Context context) {
        Intent intent = new Intent(context, (Class<?>) Shell.class);
        intent.setAction("mark.via.SEARCH");
        intent.setPackage(context.getPackageName());
        return PendingIntent.getActivity(context, 0, intent, a);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        super.onUpdate(context, appWidgetManager, iArr);
        PendingIntent pendingIntentA = a(context);
        for (int i : iArr) {
            if (i != 0) {
                RemoteViews remoteViews = new RemoteViews(context.getPackageName(), yb2.q);
                remoteViews.setOnClickPendingIntent(ub2.V, pendingIntentA);
                appWidgetManager.updateAppWidget(i, remoteViews);
            }
        }
    }
}
