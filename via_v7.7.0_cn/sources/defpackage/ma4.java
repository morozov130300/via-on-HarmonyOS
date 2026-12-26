package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ma4 implements ha4 {
    public static final ha4 m = new ha4() { // from class: ka4
        @Override // defpackage.ha4
        public final Object zza() {
            throw new IllegalStateException();
        }
    };
    public volatile ha4 c;
    public Object e;

    public ma4(ha4 ha4Var) {
        ha4Var.getClass();
        this.c = ha4Var;
    }

    public final String toString() {
        Object obj = this.c;
        if (obj == m) {
            obj = "<supplier that returned " + String.valueOf(this.e) + ">";
        }
        return "Suppliers.memoize(" + String.valueOf(obj) + ")";
    }

    @Override // defpackage.ha4
    public final Object zza() {
        ha4 ha4Var = this.c;
        ha4 ha4Var2 = m;
        if (ha4Var != ha4Var2) {
            synchronized (this) {
                try {
                    if (this.c != ha4Var2) {
                        Object objZza = this.c.zza();
                        this.e = objZza;
                        this.c = ha4Var2;
                        return objZza;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.e;
    }
}
