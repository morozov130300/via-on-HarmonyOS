package defpackage;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public interface ye1 extends IInterface {
    public static final String b = "android$support$customtabs$ICustomTabsService".replace('$', '.');

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b {
        public static Object c(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        public static void d(Parcel parcel, Parcelable parcelable, int i) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i);
            }
        }
    }

    boolean A(xe1 xe1Var, Bundle bundle);

    boolean B(xe1 xe1Var, IBinder iBinder, Bundle bundle);

    boolean F(xe1 xe1Var, Uri uri, int i, Bundle bundle);

    boolean J(xe1 xe1Var, Uri uri);

    boolean K(xe1 xe1Var, Uri uri, Bundle bundle, List list);

    boolean N(xe1 xe1Var, Bundle bundle);

    boolean Q(xe1 xe1Var, int i, Uri uri, Bundle bundle);

    boolean U(xe1 xe1Var, Bundle bundle);

    boolean d(xe1 xe1Var, Uri uri, Bundle bundle);

    int k(xe1 xe1Var, String str, Bundle bundle);

    boolean t(xe1 xe1Var);

    Bundle u(String str, Bundle bundle);

    boolean y(long j);

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class a extends Binder implements ye1 {
        public a() {
            attachInterface(this, ye1.b);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = ye1.b;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i) {
                case 2:
                    boolean zY = y(parcel.readLong());
                    parcel2.writeNoException();
                    parcel2.writeInt(zY ? 1 : 0);
                    return true;
                case 3:
                    boolean zT = t(xe1.a.W(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zT ? 1 : 0);
                    return true;
                case 4:
                    xe1 xe1VarW = xe1.a.W(parcel.readStrongBinder());
                    Uri uri = (Uri) b.c(parcel, Uri.CREATOR);
                    Parcelable.Creator creator = Bundle.CREATOR;
                    boolean zK = K(xe1VarW, uri, (Bundle) b.c(parcel, creator), parcel.createTypedArrayList(creator));
                    parcel2.writeNoException();
                    parcel2.writeInt(zK ? 1 : 0);
                    return true;
                case 5:
                    Bundle bundleU = u(parcel.readString(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    b.d(parcel2, bundleU, 1);
                    return true;
                case 6:
                    boolean zU = U(xe1.a.W(parcel.readStrongBinder()), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zU ? 1 : 0);
                    return true;
                case 7:
                    boolean zJ = J(xe1.a.W(parcel.readStrongBinder()), (Uri) b.c(parcel, Uri.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zJ ? 1 : 0);
                    return true;
                case 8:
                    int iK = k(xe1.a.W(parcel.readStrongBinder()), parcel.readString(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(iK);
                    return true;
                case 9:
                    boolean zQ = Q(xe1.a.W(parcel.readStrongBinder()), parcel.readInt(), (Uri) b.c(parcel, Uri.CREATOR), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zQ ? 1 : 0);
                    return true;
                case 10:
                    boolean zA = A(xe1.a.W(parcel.readStrongBinder()), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zA ? 1 : 0);
                    return true;
                case 11:
                    boolean zD = d(xe1.a.W(parcel.readStrongBinder()), (Uri) b.c(parcel, Uri.CREATOR), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zD ? 1 : 0);
                    return true;
                case 12:
                    boolean zF = F(xe1.a.W(parcel.readStrongBinder()), (Uri) b.c(parcel, Uri.CREATOR), parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zF ? 1 : 0);
                    return true;
                case 13:
                    boolean zN = N(xe1.a.W(parcel.readStrongBinder()), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zN ? 1 : 0);
                    return true;
                case 14:
                    boolean zB = B(xe1.a.W(parcel.readStrongBinder()), parcel.readStrongBinder(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zB ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
