package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class di1 extends dq1 {
    public final dq1 c;

    public di1(dq1 dq1Var) {
        super(dq1Var.d(), dq1Var.a());
        this.c = dq1Var;
    }

    @Override // defpackage.dq1
    public byte[] b() {
        byte[] bArrB = this.c.b();
        int iD = d() * a();
        byte[] bArr = new byte[iD];
        for (int i = 0; i < iD; i++) {
            bArr[i] = (byte) (255 - (bArrB[i] & 255));
        }
        return bArr;
    }

    @Override // defpackage.dq1
    public byte[] c(int i, byte[] bArr) {
        byte[] bArrC = this.c.c(i, bArr);
        int iD = d();
        for (int i2 = 0; i2 < iD; i2++) {
            bArrC[i2] = (byte) (255 - (bArrC[i2] & 255));
        }
        return bArrC;
    }

    @Override // defpackage.dq1
    public dq1 e() {
        return this.c;
    }

    @Override // defpackage.dq1
    public boolean f() {
        return this.c.f();
    }

    @Override // defpackage.dq1
    public dq1 g() {
        return new di1(this.c.g());
    }
}
