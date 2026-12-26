package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class xg4 implements ng4 {
    public final qg4 a;
    public final String b;
    public final Object[] c;
    public final int d;

    public xg4(qg4 qg4Var, String str, Object[] objArr) {
        this.a = qg4Var;
        this.b = str;
        this.c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 1;
        int i3 = 13;
        while (true) {
            int i4 = i2 + 1;
            char cCharAt2 = str.charAt(i2);
            if (cCharAt2 < 55296) {
                this.d = i | (cCharAt2 << i3);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i3;
                i3 += 13;
                i2 = i4;
            }
        }
    }

    @Override // defpackage.ng4
    public final boolean a() {
        return (this.d & 2) == 2;
    }

    @Override // defpackage.ng4
    public final int b() {
        return (this.d & 1) == 1 ? 1 : 2;
    }

    public final String c() {
        return this.b;
    }

    public final Object[] d() {
        return this.c;
    }

    @Override // defpackage.ng4
    public final qg4 zza() {
        return this.a;
    }
}
