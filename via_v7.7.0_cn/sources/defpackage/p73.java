package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class p73 extends p1 {
    public final t1 a;

    public p73() {
        this.a = Build.VERSION.SDK_INT >= 36 ? new t1() : null;
    }

    @Override // defpackage.p1
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, Void r3) {
        if (Build.VERSION.SDK_INT < 36 || this.a == null) {
            return new Intent("android.intent.action.PICK").setType("image/*");
        }
        return this.a.a(context, new v52.a().b(t1.c.a).a());
    }

    @Override // defpackage.p1
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Uri c(int i, Intent intent) {
        t1 t1Var;
        if (Build.VERSION.SDK_INT >= 36 && (t1Var = this.a) != null) {
            return t1Var.c(i, intent);
        }
        if (intent == null || i != -1) {
            return null;
        }
        return intent.getData();
    }
}
