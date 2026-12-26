package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class x93 {
    public static boolean a(Context context) {
        return Build.VERSION.SDK_INT < 36 || context.getResources().getConfiguration().smallestScreenWidthDp < 600;
    }

    public static int b(Context context) {
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            return 255;
        }
        for (Field field : powerManager.getClass().getDeclaredFields()) {
            if ("BRIGHTNESS_ON".equals(field.getName())) {
                try {
                    field.setAccessible(true);
                    return ((Integer) field.get(powerManager)).intValue();
                } catch (IllegalAccessException | SecurityException unused) {
                    return 255;
                }
            }
        }
        return 255;
    }

    public static int c(Context context) {
        try {
            Resources resources = context.getResources();
            return resources.getInteger(resources.getIdentifier("config_screenBrightnessSettingMinimum", "integer", "android"));
        } catch (Exception unused) {
            return 0;
        }
    }

    public static float d(Context context) {
        int i = Settings.System.getInt(context.getContentResolver(), "screen_brightness", 10);
        int iB = b(context);
        int iC = c(context);
        return (i - iC) / (iB - iC);
    }

    public static float e(Context context) {
        return s20.a(context).getWindow().getAttributes().screenBrightness;
    }

    public static int f(Context context) {
        Display display = Build.VERSION.SDK_INT >= 30 ? context.getDisplay() : s20.a(context).getWindowManager().getDefaultDisplay();
        if (display == null) {
            return -1;
        }
        int rotation = display.getRotation();
        if (rotation == 0) {
            return 1;
        }
        if (rotation == 2) {
            return 9;
        }
        if (rotation == 1) {
            return 0;
        }
        return rotation == 3 ? 8 : -1;
    }

    public static boolean g(Context context) {
        return h(context) && sg1.j().u().m();
    }

    public static boolean h(Context context) {
        return context.getResources().getBoolean(hb2.a) && !ej0.j();
    }

    public static void i(Context context, int i) {
        Activity activityA = s20.a(context);
        if (activityA == null || !a(context) || activityA.getRequestedOrientation() == i) {
            return;
        }
        activityA.setRequestedOrientation(i);
    }

    public static void j(Context context, float f) {
        Window window = s20.a(context).getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.screenBrightness = f;
        window.setAttributes(attributes);
    }
}
