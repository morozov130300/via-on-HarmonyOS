package defpackage;

import android.content.Context;
import android.os.Build;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class so1 {
    public static Locale a(Context context) {
        if (context == null) {
            return Locale.getDefault();
        }
        return Build.VERSION.SDK_INT >= 24 ? context.getResources().getConfiguration().getLocales().get(0) : context.getResources().getConfiguration().locale;
    }

    public static boolean b(Context context) {
        return c(a(context));
    }

    public static boolean c(Locale locale) {
        return dd3.a(locale) == 1;
    }
}
