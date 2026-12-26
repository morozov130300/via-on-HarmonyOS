package com.tuyafeng.wormhole;

import defpackage.w61;
import java.io.BufferedReader;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class AndroidPasswordCsv$read$1 extends FunctionReferenceImpl implements w61 {
    public AndroidPasswordCsv$read$1(Object obj) {
        super(0, obj, BufferedReader.class, "read", "read()I", 0);
    }

    @Override // defpackage.w61
    public final Integer invoke() {
        return Integer.valueOf(((BufferedReader) this.receiver).read());
    }
}
