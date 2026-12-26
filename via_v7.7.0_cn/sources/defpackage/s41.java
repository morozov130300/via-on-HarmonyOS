package defpackage;

import com.google.android.datatransport.Priority;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class s41 {
    public static void a(ig3 ig3Var, Priority priority) {
        if (!(ig3Var instanceof ng3)) {
            op1.g("ForcedSender", "Expected instance of `TransportImpl`, got `%s`.", ig3Var);
        } else {
            pg3.c().e().l(((ng3) ig3Var).b().f(priority), 1);
        }
    }
}
