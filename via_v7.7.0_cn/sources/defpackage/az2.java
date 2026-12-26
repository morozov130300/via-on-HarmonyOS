package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class az2 implements rc {
    public final Context a;

    public az2(Context context) {
        this.a = context;
    }

    @Override // defpackage.rc
    public void a(String str) {
        ab2.s(this.a, str, mb2.r2);
    }

    @Override // defpackage.rc
    public void onCancel() {
    }
}
