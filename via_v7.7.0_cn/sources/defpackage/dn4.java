package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class dn4 extends bv3 implements kn4 {
    public dn4() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    public static kn4 X(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        return iInterfaceQueryLocalInterface instanceof kn4 ? (kn4) iInterfaceQueryLocalInterface : new zm4(iBinder);
    }

    @Override // defpackage.bv3
    public final boolean W(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            ff1 ff1VarC = c();
            parcel2.writeNoException();
            jx3.e(parcel2, ff1VarC);
        } else {
            if (i != 2) {
                return false;
            }
            int iB = b();
            parcel2.writeNoException();
            parcel2.writeInt(iB);
        }
        return true;
    }
}
