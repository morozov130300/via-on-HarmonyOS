package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class bf2 extends ph2 {
    public final String c;
    public final long e;
    public final ev m;

    public bf2(String str, long j, ev evVar) {
        this.c = str;
        this.e = j;
        this.m = evVar;
    }

    @Override // defpackage.ph2
    public long e() {
        return this.e;
    }

    @Override // defpackage.ph2
    public bs1 f() {
        String str = this.c;
        if (str != null) {
            return bs1.d(str);
        }
        return null;
    }

    @Override // defpackage.ph2
    public ev j() {
        return this.m;
    }
}
