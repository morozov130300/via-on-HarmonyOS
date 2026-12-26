package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.internal.zzj;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class js3 extends bv3 implements af1 {
    public js3() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // defpackage.bv3
    public final boolean W(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            int i3 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) jx3.a(parcel, Bundle.CREATOR);
            jx3.b(parcel);
            E(i3, strongBinder, bundle);
        } else if (i == 2) {
            int i4 = parcel.readInt();
            Bundle bundle2 = (Bundle) jx3.a(parcel, Bundle.CREATOR);
            jx3.b(parcel);
            s(i4, bundle2);
        } else {
            if (i != 3) {
                return false;
            }
            int i5 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            zzj zzjVar = (zzj) jx3.a(parcel, zzj.CREATOR);
            jx3.b(parcel);
            I(i5, strongBinder2, zzjVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
