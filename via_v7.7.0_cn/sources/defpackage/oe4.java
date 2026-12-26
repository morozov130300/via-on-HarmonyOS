package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class oe4 implements z24 {
    public final /* synthetic */ String a;
    public final /* synthetic */ if4 b;

    public oe4(if4 if4Var, String str) {
        this.b = if4Var;
        this.a = str;
    }

    @Override // defpackage.z24
    public final void a(String str, int i, Throwable th, byte[] bArr, Map map) {
        this.b.p(i, th, bArr, this.a);
    }
}
