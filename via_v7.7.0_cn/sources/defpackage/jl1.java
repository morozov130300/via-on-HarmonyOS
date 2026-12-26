package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class jl1 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        String a(Object obj);
    }

    public static u00 b(String str, String str2) {
        return u00.l(hl1.a(str, str2), hl1.class);
    }

    public static u00 c(final String str, final a aVar) {
        return u00.m(hl1.class).b(ki0.j(Context.class)).e(new i10() { // from class: il1
            @Override // defpackage.i10
            public final Object a(c10 c10Var) {
                return hl1.a(str, aVar.a((Context) c10Var.a(Context.class)));
            }
        }).c();
    }
}
