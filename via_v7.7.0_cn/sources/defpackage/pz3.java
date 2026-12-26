package defpackage;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzjb;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class pz3 implements v5.a {
    public final /* synthetic */ m14 a;

    public pz3(m14 m14Var) {
        this.a = m14Var;
    }

    @Override // defpackage.s74
    public final void a(String str, String str2, Bundle bundle, long j) {
        if (this.a.a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            zzjb zzjbVar = ex3.a;
            String strA = k74.a(str2);
            if (strA != null) {
                str2 = strA;
            }
            bundle2.putString("events", str2);
            this.a.b.a(2, bundle2);
        }
    }
}
