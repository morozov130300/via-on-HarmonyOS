package com.tuyafeng.wormhole;

import defpackage.ai1;
import defpackage.y61;
import java.util.Map;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class SettingsSyncKt$wireIds$1$1$1 extends FunctionReferenceImpl implements y61 {
    final /* synthetic */ Map<Integer, Integer> $ids;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsSyncKt$wireIds$1$1$1(Map<Integer, Integer> map) {
        super(1, ai1.a.class, "remap", "wireIds$remap(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;", 0);
        this.$ids = map;
    }

    @Override // defpackage.y61
    public final String invoke(String str) {
        str.getClass();
        return SettingsSyncKt.w(this.$ids, str);
    }
}
