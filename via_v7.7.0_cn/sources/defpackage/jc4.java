package defpackage;

import com.google.android.gms.internal.measurement.zzka;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class jc4 implements Comparator {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        zzka zzkaVar = (zzka) obj;
        zzka zzkaVar2 = (zzka) obj2;
        hc4 hc4Var = new hc4(zzkaVar);
        hc4 hc4Var2 = new hc4(zzkaVar2);
        while (hc4Var.hasNext() && hc4Var2.hasNext()) {
            int iCompareTo = Integer.valueOf(hc4Var.zza() & 255).compareTo(Integer.valueOf(hc4Var2.zza() & 255));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return Integer.valueOf(zzkaVar.zzd()).compareTo(Integer.valueOf(zzkaVar2.zzd()));
    }
}
