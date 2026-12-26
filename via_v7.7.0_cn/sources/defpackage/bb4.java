package defpackage;

import com.google.android.gms.internal.measurement.zzja;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class bb4 extends qa4 {
    public final zzja m;

    public bb4(zzja zzjaVar, int i) {
        super(zzjaVar.size(), i);
        this.m = zzjaVar;
    }

    @Override // defpackage.qa4
    public final Object a(int i) {
        return this.m.get(i);
    }
}
