package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzcl;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class v74 {
    public final Context a;
    public String b;
    public String c;
    public String d;
    public Boolean e;
    public long f;
    public zzcl g;
    public boolean h;
    public final Long i;
    public String j;

    public v74(Context context, zzcl zzclVar, Long l) {
        this.h = true;
        c82.h(context);
        Context applicationContext = context.getApplicationContext();
        c82.h(applicationContext);
        this.a = applicationContext;
        this.i = l;
        if (zzclVar != null) {
            this.g = zzclVar;
            this.b = zzclVar.p;
            this.c = zzclVar.o;
            this.d = zzclVar.n;
            this.h = zzclVar.m;
            this.f = zzclVar.e;
            this.j = zzclVar.r;
            Bundle bundle = zzclVar.q;
            if (bundle != null) {
                this.e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
