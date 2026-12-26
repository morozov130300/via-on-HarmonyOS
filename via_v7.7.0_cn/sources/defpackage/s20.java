package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class s20 {
    public static Activity a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static int b(Context context, int i) {
        return q20.c(context, i);
    }

    public static ColorStateList c(Context context, int i) {
        return q20.d(context, i);
    }

    public static int d(Context context, int i) {
        return context.getResources().getDimensionPixelSize(i);
    }

    public static Drawable e(Context context, int i) {
        return q20.e(context, i);
    }

    public static Object f(Context context, Class cls) {
        return q20.i(context, cls);
    }

    public static boolean g(Context context, String str) {
        return q20.a(context, str) == 0;
    }
}
