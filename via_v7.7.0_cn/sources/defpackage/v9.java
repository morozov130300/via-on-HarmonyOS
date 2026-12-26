package defpackage;

import android.window.BackEvent;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class v9 {
    public static final a e = new a(null);
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    /* JADX WARN: Illegal instructions before constructor call */
    public v9(BackEvent backEvent) {
        backEvent.getClass();
        s4 s4Var = s4.a;
        this(s4Var.d(backEvent), s4Var.e(backEvent), s4Var.b(backEvent), s4Var.c(backEvent));
    }

    public final float a() {
        return this.c;
    }

    public String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public /* synthetic */ a(xe0 xe0Var) {
            this();
        }

        public a() {
        }
    }

    public v9(float f, float f2, float f3, int i) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = i;
    }
}
