package defpackage;

import android.content.Intent;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class l02 {
    public final CharSequence a;
    public final Drawable b;
    public final int c;
    public final Intent d;

    public l02(CharSequence charSequence, Drawable drawable, int i, Intent intent) {
        this.a = charSequence;
        this.b = drawable;
        this.c = i;
        this.d = intent;
    }

    public Drawable a() {
        return this.b;
    }

    public Intent b() {
        return this.d;
    }

    public CharSequence c() {
        return this.a;
    }

    public int d() {
        return this.c;
    }

    public l02(CharSequence charSequence, Drawable drawable, Intent intent) {
        this(charSequence, drawable, 1, intent);
    }
}
