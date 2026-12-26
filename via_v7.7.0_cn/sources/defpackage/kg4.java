package defpackage;

import com.google.android.gms.internal.measurement.g0;
import com.google.android.gms.internal.measurement.i0;
import com.google.android.gms.internal.measurement.j0;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class kg4 implements zg4 {
    public static final og4 b = new cg4();
    public final og4 a;

    public kg4() {
        og4 og4Var;
        le4 le4VarC = le4.c();
        try {
            og4Var = (og4) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            og4Var = b;
        }
        dg4 dg4Var = new dg4(le4VarC, og4Var);
        Charset charset = nf4.a;
        this.a = dg4Var;
    }

    public static boolean b(ng4 ng4Var) {
        return ng4Var.b() == 1;
    }

    @Override // defpackage.zg4
    public final yg4 a(Class cls) {
        ah4.c(cls);
        ng4 ng4VarA = this.a.a(cls);
        if (ng4VarA.a()) {
            return g0.class.isAssignableFrom(cls) ? j0.j(ah4.V(), ce4.b(), ng4VarA.zza()) : j0.j(ah4.U(), ce4.a(), ng4VarA.zza());
        }
        if (g0.class.isAssignableFrom(cls)) {
            return b(ng4VarA) ? i0.H(cls, ng4VarA, tg4.b(), ag4.d(), ah4.V(), ce4.b(), mg4.b()) : i0.H(cls, ng4VarA, tg4.b(), ag4.d(), ah4.V(), null, mg4.b());
        }
        return b(ng4VarA) ? i0.H(cls, ng4VarA, tg4.a(), ag4.c(), ah4.U(), ce4.a(), mg4.a()) : i0.H(cls, ng4VarA, tg4.a(), ag4.c(), ah4.U(), null, mg4.a());
    }
}
