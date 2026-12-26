package defpackage;

import com.google.android.gms.internal.measurement.zzka;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class hc4 extends lc4 {
    public int c = 0;
    public final int e;
    public final /* synthetic */ zzka m;

    public hc4(zzka zzkaVar) {
        this.m = zzkaVar;
        this.e = zzkaVar.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c < this.e;
    }

    @Override // defpackage.oc4
    public final byte zza() {
        int i = this.c;
        if (i >= this.e) {
            throw new NoSuchElementException();
        }
        this.c = i + 1;
        return this.m.zzb(i);
    }
}
