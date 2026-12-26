package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class g implements DynamiteModule.a {
    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0023a interfaceC0023a) {
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        bVar.a = interfaceC0023a.b(context, str);
        int iA = interfaceC0023a.a(context, str, true);
        bVar.b = iA;
        int i = bVar.a;
        if (i == 0) {
            i = 0;
            if (iA == 0) {
                bVar.c = 0;
                return bVar;
            }
        }
        if (iA >= i) {
            bVar.c = 1;
            return bVar;
        }
        bVar.c = -1;
        return bVar;
    }
}
