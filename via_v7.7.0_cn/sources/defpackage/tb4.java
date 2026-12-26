package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class tb4 implements pg4 {
    @Override // defpackage.pg4
    public final /* synthetic */ pg4 b(byte[] bArr, wd4 wd4Var) {
        return j(bArr, 0, bArr.length, wd4Var);
    }

    @Override // defpackage.pg4
    public final /* synthetic */ pg4 e(byte[] bArr) {
        return i(bArr, 0, bArr.length);
    }

    public abstract tb4 i(byte[] bArr, int i, int i2);

    public abstract tb4 j(byte[] bArr, int i, int i2, wd4 wd4Var);
}
