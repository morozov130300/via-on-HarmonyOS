package defpackage;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class d94 implements rf4 {
    public final /* synthetic */ da4 a;

    public d94(da4 da4Var) {
        this.a = da4Var;
    }

    @Override // defpackage.rf4
    public final void a(String str, String str2, Bundle bundle) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        da4 da4Var = this.a;
        if (zIsEmpty) {
            da4Var.r("auto", "_err", bundle);
        } else {
            da4Var.t("auto", "_err", bundle, str);
        }
    }
}
