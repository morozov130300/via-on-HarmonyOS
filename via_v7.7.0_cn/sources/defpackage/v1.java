package defpackage;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class v1 extends p1 {
    @Override // defpackage.p1
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, String str) {
        context.getClass();
        str.getClass();
        return u1.a.a(new String[]{str});
    }

    @Override // defpackage.p1
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public p1.a b(Context context, String str) {
        context.getClass();
        str.getClass();
        if (q20.a(context, str) == 0) {
            return new p1.a(Boolean.TRUE);
        }
        return null;
    }

    @Override // defpackage.p1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Boolean c(int i, Intent intent) {
        if (intent == null || i != -1) {
            return Boolean.FALSE;
        }
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        boolean z = false;
        if (intArrayExtra != null) {
            for (int i2 : intArrayExtra) {
                if (i2 == 0) {
                    z = true;
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
