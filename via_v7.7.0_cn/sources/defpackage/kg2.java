package defpackage;

import android.app.RemoteInput;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class kg2 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a {
        public static void a(Object obj, Intent intent, Bundle bundle) {
            RemoteInput.addResultsToIntent((RemoteInput[]) obj, intent, bundle);
        }

        public static RemoteInput b(kg2 kg2Var) {
            throw null;
        }

        public static Bundle c(Intent intent) {
            return RemoteInput.getResultsFromIntent(intent);
        }
    }

    public static RemoteInput a(kg2 kg2Var) {
        return a.b(kg2Var);
    }

    public static RemoteInput[] b(kg2[] kg2VarArr) {
        if (kg2VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[kg2VarArr.length];
        for (int i = 0; i < kg2VarArr.length; i++) {
            kg2 kg2Var = kg2VarArr[i];
            remoteInputArr[i] = a(null);
        }
        return remoteInputArr;
    }
}
