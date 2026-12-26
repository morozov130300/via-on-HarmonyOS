package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class w84 extends o94 {
    public w84(c94 c94Var, String str, Boolean bool, boolean z) {
        super(c94Var, str, bool, true, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.o94
    public final /* synthetic */ Object a(Object obj) {
        if (g74.c.matcher(obj).matches()) {
            return Boolean.TRUE;
        }
        if (g74.d.matcher(obj).matches()) {
            return Boolean.FALSE;
        }
        Log.e("PhenotypeFlag", "Invalid boolean value for " + this.b + ": " + ((String) obj));
        return null;
    }
}
