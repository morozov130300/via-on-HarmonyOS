package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class b extends f {
    public b(tc tcVar) {
        super(tcVar);
    }

    @Override // defpackage.i
    public void h(StringBuilder sb, int i) {
        if (i < 10000) {
            sb.append("(3202)");
        } else {
            sb.append("(3203)");
        }
    }

    @Override // defpackage.i
    public int i(int i) {
        return i < 10000 ? i : i - 10000;
    }
}
