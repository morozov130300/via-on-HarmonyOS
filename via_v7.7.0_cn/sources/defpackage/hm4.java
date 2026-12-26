package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class hm4 {
    public final p54 a;

    public hm4(p54 p54Var) {
        this.a = p54Var;
    }

    public final void a(String str, Bundle bundle) {
        String string;
        this.a.f().h();
        if (this.a.o()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            if (true == str.isEmpty()) {
                str = "auto";
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.a.F().v.b(string);
        this.a.F().w.b(this.a.a().a());
    }

    public final void b() {
        this.a.f().h();
        if (d()) {
            boolean zE = e();
            p54 p54Var = this.a;
            if (zE) {
                p54Var.F().v.b(null);
                Bundle bundle = new Bundle();
                bundle.putString("source", "(not set)");
                bundle.putString("medium", "(not set)");
                bundle.putString("_cis", "intent");
                bundle.putLong("_cc", 1L);
                this.a.I().u("auto", "_cmpx", bundle);
            } else {
                String strA = p54Var.F().v.a();
                boolean zIsEmpty = TextUtils.isEmpty(strA);
                p54 p54Var2 = this.a;
                if (zIsEmpty) {
                    p54Var2.d().t().a("Cache still valid but referrer not found");
                } else {
                    long jA = p54Var2.F().w.a() / 3600000;
                    Uri uri = Uri.parse(strA);
                    Bundle bundle2 = new Bundle();
                    Pair pair = new Pair(uri.getPath(), bundle2);
                    for (String str : uri.getQueryParameterNames()) {
                        bundle2.putString(str, uri.getQueryParameter(str));
                    }
                    ((Bundle) pair.second).putLong("_cc", (jA - 1) * 3600000);
                    Object obj = pair.first;
                    this.a.I().u(obj == null ? "app" : (String) obj, "_cmp", (Bundle) pair.second);
                }
                this.a.F().v.b(null);
            }
            this.a.F().w.b(0L);
        }
    }

    public final void c() {
        if (d() && e()) {
            this.a.F().v.b(null);
        }
    }

    public final boolean d() {
        return this.a.F().w.a() > 0;
    }

    public final boolean e() {
        return d() && this.a.a().a() - this.a.F().w.a() > this.a.z().r(null, a24.U);
    }
}
