package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class j90 {
    public final Drawable a;
    public final String b;

    public j90(Drawable drawable, String str) {
        this.a = drawable;
        this.b = str;
    }

    public Drawable a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return dw1.a(this.b, ((j90) obj).b);
    }

    public int hashCode() {
        return dw1.b(this.b);
    }
}
