package com.tuyafeng.wormhole;

import defpackage.qa;
import defpackage.sa;
import defpackage.y61;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class LegacyBackupFormat$readFavorites$3 extends FunctionReferenceImpl implements y61 {
    public LegacyBackupFormat$readFavorites$3(Object obj) {
        super(1, obj, sa.class, "readFavorite", "readFavorite(Ljava/lang/String;)Lcom/tuyafeng/wormhole/BackupFavorite;", 0);
    }

    @Override // defpackage.y61
    public final qa invoke(String str) {
        str.getClass();
        return ((sa) this.receiver).c(str);
    }
}
