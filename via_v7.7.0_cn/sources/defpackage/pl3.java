package defpackage;

import android.text.TextUtils;
import com.google.firebase.installations.local.b;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class pl3 {
    public static final long b = 3600;
    public static final Pattern c = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static pl3 d;
    public final ty a;

    public pl3(ty tyVar) {
        this.a = tyVar;
    }

    public static pl3 c() {
        return d(u93.b());
    }

    public static pl3 d(ty tyVar) {
        pl3 pl3Var = d;
        if (pl3Var != null) {
            return pl3Var;
        }
        pl3 pl3Var2 = new pl3(tyVar);
        d = pl3Var2;
        return pl3Var2;
    }

    public static boolean g(String str) {
        return c.matcher(str).matches();
    }

    public static boolean h(String str) {
        return str.contains(":");
    }

    public long a() {
        return this.a.a();
    }

    public long b() {
        return a() / 1000;
    }

    public long e() {
        return (long) (Math.random() * 1000.0d);
    }

    public boolean f(b bVar) {
        return TextUtils.isEmpty(bVar.b()) || bVar.h() + bVar.c() < b() + b;
    }
}
