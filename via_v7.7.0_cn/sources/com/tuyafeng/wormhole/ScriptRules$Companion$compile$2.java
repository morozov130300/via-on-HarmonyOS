package com.tuyafeng.wormhole;

import defpackage.y61;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class ScriptRules$Companion$compile$2 extends FunctionReferenceImpl implements y61 {
    public ScriptRules$Companion$compile$2(Object obj) {
        super(1, obj, Regex.class, "matches", "matches(Ljava/lang/CharSequence;)Z", 0);
    }

    @Override // defpackage.y61
    public final Boolean invoke(CharSequence charSequence) {
        charSequence.getClass();
        return Boolean.valueOf(((Regex) this.receiver).matches(charSequence));
    }
}
