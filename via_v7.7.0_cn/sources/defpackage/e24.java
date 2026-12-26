package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.measurement.internal.zzac;
import com.google.android.gms.measurement.internal.zzau;
import com.google.android.gms.measurement.internal.zzlk;
import com.google.android.gms.measurement.internal.zzq;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class e24 extends ew3 implements f24 {
    public e24() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // defpackage.ew3
    public final boolean W(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 1:
                zzau zzauVar = (zzau) gw3.a(parcel, zzau.CREATOR);
                zzq zzqVar = (zzq) gw3.a(parcel, zzq.CREATOR);
                gw3.c(parcel);
                q(zzauVar, zzqVar);
                parcel2.writeNoException();
                return true;
            case 2:
                zzlk zzlkVar = (zzlk) gw3.a(parcel, zzlk.CREATOR);
                zzq zzqVar2 = (zzq) gw3.a(parcel, zzq.CREATOR);
                gw3.c(parcel);
                T(zzlkVar, zzqVar2);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            default:
                return false;
            case 4:
                zzq zzqVar3 = (zzq) gw3.a(parcel, zzq.CREATOR);
                gw3.c(parcel);
                C(zzqVar3);
                parcel2.writeNoException();
                return true;
            case 5:
                zzau zzauVar2 = (zzau) gw3.a(parcel, zzau.CREATOR);
                String string = parcel.readString();
                String string2 = parcel.readString();
                gw3.c(parcel);
                h(zzauVar2, string, string2);
                parcel2.writeNoException();
                return true;
            case 6:
                zzq zzqVar4 = (zzq) gw3.a(parcel, zzq.CREATOR);
                gw3.c(parcel);
                g(zzqVar4);
                parcel2.writeNoException();
                return true;
            case 7:
                zzq zzqVar5 = (zzq) gw3.a(parcel, zzq.CREATOR);
                boolean zF = gw3.f(parcel);
                gw3.c(parcel);
                List listM = m(zzqVar5, zF);
                parcel2.writeNoException();
                parcel2.writeTypedList(listM);
                return true;
            case 9:
                zzau zzauVar3 = (zzau) gw3.a(parcel, zzau.CREATOR);
                String string3 = parcel.readString();
                gw3.c(parcel);
                byte[] bArrS = S(zzauVar3, string3);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrS);
                return true;
            case 10:
                long j = parcel.readLong();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                gw3.c(parcel);
                G(j, string4, string5, string6);
                parcel2.writeNoException();
                return true;
            case 11:
                zzq zzqVar6 = (zzq) gw3.a(parcel, zzq.CREATOR);
                gw3.c(parcel);
                String strO = o(zzqVar6);
                parcel2.writeNoException();
                parcel2.writeString(strO);
                return true;
            case 12:
                zzac zzacVar = (zzac) gw3.a(parcel, zzac.CREATOR);
                zzq zzqVar7 = (zzq) gw3.a(parcel, zzq.CREATOR);
                gw3.c(parcel);
                P(zzacVar, zzqVar7);
                parcel2.writeNoException();
                return true;
            case 13:
                zzac zzacVar2 = (zzac) gw3.a(parcel, zzac.CREATOR);
                gw3.c(parcel);
                l(zzacVar2);
                parcel2.writeNoException();
                return true;
            case 14:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zF2 = gw3.f(parcel);
                zzq zzqVar8 = (zzq) gw3.a(parcel, zzq.CREATOR);
                gw3.c(parcel);
                List listM2 = M(string7, string8, zF2, zzqVar8);
                parcel2.writeNoException();
                parcel2.writeTypedList(listM2);
                return true;
            case 15:
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                boolean zF3 = gw3.f(parcel);
                gw3.c(parcel);
                List listJ = j(string9, string10, string11, zF3);
                parcel2.writeNoException();
                parcel2.writeTypedList(listJ);
                return true;
            case 16:
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                zzq zzqVar9 = (zzq) gw3.a(parcel, zzq.CREATOR);
                gw3.c(parcel);
                List listD = D(string12, string13, zzqVar9);
                parcel2.writeNoException();
                parcel2.writeTypedList(listD);
                return true;
            case 17:
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                gw3.c(parcel);
                List listR = r(string14, string15, string16);
                parcel2.writeNoException();
                parcel2.writeTypedList(listR);
                return true;
            case 18:
                zzq zzqVar10 = (zzq) gw3.a(parcel, zzq.CREATOR);
                gw3.c(parcel);
                O(zzqVar10);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) gw3.a(parcel, Bundle.CREATOR);
                zzq zzqVar11 = (zzq) gw3.a(parcel, zzq.CREATOR);
                gw3.c(parcel);
                i(bundle, zzqVar11);
                parcel2.writeNoException();
                return true;
            case 20:
                zzq zzqVar12 = (zzq) gw3.a(parcel, zzq.CREATOR);
                gw3.c(parcel);
                L(zzqVar12);
                parcel2.writeNoException();
                return true;
        }
    }
}
