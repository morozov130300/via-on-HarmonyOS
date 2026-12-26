package defpackage;

import android.content.Context;
import android.text.format.DateUtils;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class le3 {
    public static String a(Context context, long j) {
        return ((int) (((System.currentTimeMillis() - j) / 1000) / 60)) < 1 ? context.getString(dc2.t7) : DateUtils.getRelativeTimeSpanString(j, System.currentTimeMillis(), 60000L, 65552).toString();
    }
}
