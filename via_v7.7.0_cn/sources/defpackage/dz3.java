package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.measurement.zzcl;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class dz3 extends x04 {
    public final /* synthetic */ String o;
    public final /* synthetic */ String p;
    public final /* synthetic */ Context q;
    public final /* synthetic */ Bundle r;
    public final /* synthetic */ z14 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dz3(z14 z14Var, String str, String str2, Context context, Bundle bundle) {
        super(z14Var, true);
        this.s = z14Var;
        this.o = str;
        this.p = str2;
        this.q = context;
        this.r = bundle;
    }

    @Override // defpackage.x04
    public final void a() {
        String str;
        String str2;
        String str3;
        try {
            if (this.s.k(this.o, this.p)) {
                str3 = this.p;
                str2 = this.o;
                str = this.s.a;
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            c82.h(this.q);
            z14 z14Var = this.s;
            z14Var.i = z14Var.p(this.q, true);
            if (this.s.i == null) {
                Log.w(this.s.a, "Failed to connect to measurement client.");
                return;
            }
            int iA = DynamiteModule.a(this.q, ModuleDescriptor.MODULE_ID);
            int iB = DynamiteModule.b(this.q, ModuleDescriptor.MODULE_ID);
            ((ux3) c82.h(this.s.i)).initialize(ew1.Z(this.q), new zzcl(79000L, Math.max(iA, iB), iB < iA, str, str2, str3, this.r, x44.a(this.q)), this.c);
        } catch (Exception e) {
            this.s.h(e, true, false);
        }
    }
}
