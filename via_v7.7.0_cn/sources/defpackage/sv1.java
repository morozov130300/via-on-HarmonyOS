package defpackage;

import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class sv1 {
    public static final Object a = new Object();
    public static final Object b = new Object();

    public static Bundle a(tu1.a aVar) {
        Bundle bundle = new Bundle();
        IconCompat iconCompatD = aVar.d();
        bundle.putInt("icon", iconCompatD != null ? iconCompatD.h() : 0);
        bundle.putCharSequence("title", aVar.h());
        bundle.putParcelable("actionIntent", aVar.a());
        Bundle bundle2 = aVar.c() != null ? new Bundle(aVar.c()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", c(aVar.e()));
        bundle.putBoolean("showsUserInterface", aVar.g());
        bundle.putInt("semanticAction", aVar.f());
        return bundle;
    }

    public static Bundle b(kg2 kg2Var) {
        new Bundle();
        throw null;
    }

    public static Bundle[] c(kg2[] kg2VarArr) {
        if (kg2VarArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[kg2VarArr.length];
        for (int i = 0; i < kg2VarArr.length; i++) {
            kg2 kg2Var = kg2VarArr[i];
            bundleArr[i] = b(null);
        }
        return bundleArr;
    }
}
