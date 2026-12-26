package defpackage;

import android.os.Build;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class v4 implements x10 {
    public static final Set c = new HashSet();
    public final String a;
    public final String b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a {
        public static final Set a = new HashSet(Arrays.asList(pp3.d().a()));
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b extends v4 {
        public b(String str, String str2) {
            super(str, str2);
        }

        @Override // defpackage.v4
        public final boolean c() {
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class c extends v4 {
        public c(String str, String str2) {
            super(str, str2);
        }

        @Override // defpackage.v4
        public final boolean c() {
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class d extends v4 {
        public d(String str, String str2) {
            super(str, str2);
        }

        @Override // defpackage.v4
        public final boolean c() {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class e extends v4 {
        public e(String str) {
            super("IMPLEMENTATION_ONLY_FEATURE", str);
        }

        @Override // defpackage.v4
        public final boolean c() {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class f extends v4 {
        public f(String str, String str2) {
            super(str, str2);
        }

        @Override // defpackage.v4
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 26;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class g extends v4 {
        public g(String str, String str2) {
            super(str, str2);
        }

        @Override // defpackage.v4
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 27;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class h extends v4 {
        public h(String str, String str2) {
            super(str, str2);
        }

        @Override // defpackage.v4
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 28;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class i extends v4 {
        public i(String str, String str2) {
            super(str, str2);
        }

        @Override // defpackage.v4
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 29;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class j extends v4 {
        public j(String str, String str2) {
            super(str, str2);
        }

        @Override // defpackage.v4
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 33;
        }
    }

    public v4(String str, String str2) {
        this.a = str;
        this.b = str2;
        c.add(this);
    }

    public static Set e() {
        return Collections.unmodifiableSet(c);
    }

    @Override // defpackage.x10
    public String a() {
        return this.a;
    }

    @Override // defpackage.x10
    public boolean b() {
        return c() || d();
    }

    public abstract boolean c();

    public boolean d() {
        return uj.b(a.a, this.b);
    }
}
