package com.google.android.datatransport.cct;

import defpackage.jg3;
import defpackage.l90;
import defpackage.y9;
import defpackage.yw;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class CctBackendFactory implements y9 {
    @Override // defpackage.y9
    public jg3 create(l90 l90Var) {
        return new yw(l90Var.b(), l90Var.e(), l90Var.d());
    }
}
