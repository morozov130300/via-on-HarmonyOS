package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ut1 extends o90 {
    public ut1(o90 o90Var) {
        o90Var.getClass();
        b().putAll(o90Var.b());
    }

    @Override // defpackage.o90
    public Object a(o90.b bVar) {
        bVar.getClass();
        return b().get(bVar);
    }

    public final void c(o90.b bVar, Object obj) {
        bVar.getClass();
        b().put(bVar, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ut1() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ ut1(o90 o90Var, int i, xe0 xe0Var) {
        this((i & 1) != 0 ? o90.a.b : o90Var);
    }
}
