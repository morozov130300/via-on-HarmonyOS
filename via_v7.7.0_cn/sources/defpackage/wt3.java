package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.zzas;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class wt3 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final zzas f;

    public wt3(p54 p54Var, String str, String str2, String str3, long j, long j2, Bundle bundle) {
        zzas zzasVar;
        c82.d(str2);
        c82.d(str3);
        this.a = str2;
        this.b = str3;
        this.c = true == TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.e = j2;
        if (j2 != 0 && j2 > j) {
            p54Var.d().w().b("Event created with reverse previous/current timestamps. appId", w24.z(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            zzasVar = new zzas(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    p54Var.d().r().a("Param name can't be null");
                    it.remove();
                } else {
                    Object objO = p54Var.N().o(next, bundle2.get(next));
                    if (objO == null) {
                        p54Var.d().w().b("Param value can't be null", p54Var.D().e(next));
                        it.remove();
                    } else {
                        p54Var.N().D(bundle2, next, objO);
                    }
                }
            }
            zzasVar = new zzas(bundle2);
        }
        this.f = zzasVar;
    }

    public final wt3 a(p54 p54Var, long j) {
        return new wt3(p54Var, this.c, this.a, this.b, this.d, j, this.f);
    }

    public final String toString() {
        return "Event{appId='" + this.a + "', name='" + this.b + "', params=" + this.f.toString() + "}";
    }

    public wt3(p54 p54Var, String str, String str2, String str3, long j, long j2, zzas zzasVar) {
        c82.d(str2);
        c82.d(str3);
        c82.h(zzasVar);
        this.a = str2;
        this.b = str3;
        this.c = true == TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.e = j2;
        if (j2 != 0 && j2 > j) {
            p54Var.d().w().c("Event created with reverse previous/current timestamps. appId, name", w24.z(str2), w24.z(str3));
        }
        this.f = zzasVar;
    }
}
