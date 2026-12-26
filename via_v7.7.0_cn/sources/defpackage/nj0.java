package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class nj0 {
    public final float a;

    public nj0(float f) {
        this.a = f;
    }

    public static nj0 a(Context context) {
        return new nj0(context.getResources().getDisplayMetrics().density);
    }

    public int b(int i) {
        return (int) ((i * this.a) + 0.5f);
    }
}
