package defpackage;

import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class fg2 {
    public ck1 b(Class cls) {
        return new dy(cls);
    }

    public dk1 c(Class cls, String str) {
        return new q12(cls, str);
    }

    public String d(x71 x71Var) {
        String string = x71Var.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String e(Lambda lambda) {
        return d(lambda);
    }

    public ek1 a(FunctionReference functionReference) {
        return functionReference;
    }
}
