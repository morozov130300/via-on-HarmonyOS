package com.tuyafeng.wormhole;

import defpackage.uh3;
import defpackage.y61;
import java.io.BufferedWriter;
import java.io.IOException;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class AndroidBookmarkHtml$writeDocument$1$1 extends FunctionReferenceImpl implements y61 {
    public AndroidBookmarkHtml$writeDocument$1$1(Object obj) {
        super(1, obj, BufferedWriter.class, "write", "write(Ljava/lang/String;)V", 0);
    }

    @Override // defpackage.y61
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws IOException {
        invoke((String) obj);
        return uh3.a;
    }

    public final void invoke(String str) throws IOException {
        ((BufferedWriter) this.receiver).write(str);
    }
}
