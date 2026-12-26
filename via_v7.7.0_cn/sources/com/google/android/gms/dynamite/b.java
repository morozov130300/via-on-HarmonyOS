package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class b implements DynamiteModule.a {
    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0023a interfaceC0023a) {
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        int iA = interfaceC0023a.a(context, str, true);
        bVar.b = iA;
        if (iA != 0) {
            bVar.c = 1;
            return bVar;
        }
        int iB = interfaceC0023a.b(context, str);
        bVar.a = iB;
        if (iB != 0) {
            bVar.c = -1;
        }
        return bVar;
    }
}
