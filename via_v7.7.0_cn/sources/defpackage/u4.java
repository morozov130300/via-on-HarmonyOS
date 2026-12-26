package defpackage;

import android.app.ActivityOptions;
import android.os.Build;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class u4 {
    public static int a() {
        try {
            Field declaredField = ActivityOptions.class.getDeclaredField("MODE_BACKGROUND_ACTIVITY_START_ALLOW_ALWAYS");
            declaredField.setAccessible(true);
            return declaredField.getInt(null);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            throw new RuntimeException("Background start mode cannot be found.", e);
        }
    }

    public static void b(ActivityOptions activityOptions) {
        int i = Build.VERSION.SDK_INT;
        if (i < 34) {
            return;
        }
        if (i <= 35) {
            activityOptions.setPendingIntentBackgroundActivityStartMode(1);
        } else {
            activityOptions.setPendingIntentBackgroundActivityStartMode(a());
        }
    }
}
