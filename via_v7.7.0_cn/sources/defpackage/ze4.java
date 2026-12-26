package defpackage;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ze4 implements rf4 {
    public final /* synthetic */ if4 a;

    public ze4(if4 if4Var) {
        this.a = if4Var;
    }

    @Override // defpackage.rf4
    public final void a(String str, String str2, Bundle bundle) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if4 if4Var = this.a;
        if (!zIsEmpty) {
            if4Var.f().z(new ye4(this, str, "_err", bundle));
        } else if (if4Var.l != null) {
            if4Var.l.d().r().b("AppId not known when logging event", "_err");
        }
    }
}
