package defpackage;

import java.util.Iterator;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class iv2 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements fv2 {
        public final /* synthetic */ m71 a;

        public a(m71 m71Var) {
            this.a = m71Var;
        }

        @Override // defpackage.fv2
        public Iterator iterator() {
            return iv2.a(this.a);
        }
    }

    public static final Iterator a(m71 m71Var) {
        m71Var.getClass();
        gv2 gv2Var = new gv2();
        gv2Var.d(IntrinsicsKt__IntrinsicsJvmKt.a(m71Var, gv2Var, gv2Var));
        return gv2Var;
    }

    public static fv2 b(m71 m71Var) {
        m71Var.getClass();
        return new a(m71Var);
    }
}
