package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class yu2 extends oi {
    public final boolean d;

    public yu2(ni niVar, int i, boolean z, boolean z2) {
        super(niVar, i, z);
        this.d = z2;
    }

    public boolean e() {
        return this.d;
    }

    @Override // defpackage.oi
    public boolean equals(Object obj) {
        return super.equals(obj) && this.d == ((yu2) obj).d;
    }

    @Override // defpackage.oi
    public int hashCode() {
        return (super.hashCode() * 31) + (this.d ? 1 : 0);
    }
}
