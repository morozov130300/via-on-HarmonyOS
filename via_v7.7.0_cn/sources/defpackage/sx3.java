package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.zzcl;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class sx3 extends ew3 implements ux3 {
    public sx3() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static ux3 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof ux3 ? (ux3) iInterfaceQueryLocalInterface : new qx3(iBinder);
    }

    @Override // defpackage.ew3
    public final boolean W(int i, Parcel parcel, Parcel parcel2, int i2) {
        ay3 wx3Var = null;
        ay3 wx3Var2 = null;
        ay3 wx3Var3 = null;
        ay3 wx3Var4 = null;
        gy3 cy3Var = null;
        gy3 cy3Var2 = null;
        gy3 cy3Var3 = null;
        ay3 wx3Var5 = null;
        ay3 wx3Var6 = null;
        ay3 wx3Var7 = null;
        ay3 wx3Var8 = null;
        ay3 wx3Var9 = null;
        ay3 wx3Var10 = null;
        ky3 iy3Var = null;
        ay3 wx3Var11 = null;
        ay3 wx3Var12 = null;
        ay3 wx3Var13 = null;
        ay3 wx3Var14 = null;
        ay3 wx3Var15 = null;
        switch (i) {
            case 1:
                ff1 ff1VarX = ff1.a.X(parcel.readStrongBinder());
                zzcl zzclVar = (zzcl) gw3.a(parcel, zzcl.CREATOR);
                long j = parcel.readLong();
                gw3.c(parcel);
                initialize(ff1VarX, zzclVar, j);
                break;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) gw3.a(parcel, Bundle.CREATOR);
                boolean zF = gw3.f(parcel);
                boolean zF2 = gw3.f(parcel);
                long j2 = parcel.readLong();
                gw3.c(parcel);
                logEvent(string, string2, bundle, zF, zF2, j2);
                break;
            case 3:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                Bundle bundle2 = (Bundle) gw3.a(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    wx3Var = iInterfaceQueryLocalInterface instanceof ay3 ? (ay3) iInterfaceQueryLocalInterface : new wx3(strongBinder);
                }
                long j3 = parcel.readLong();
                gw3.c(parcel);
                logEventAndBundle(string3, string4, bundle2, wx3Var, j3);
                break;
            case 4:
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                ff1 ff1VarX2 = ff1.a.X(parcel.readStrongBinder());
                boolean zF3 = gw3.f(parcel);
                long j4 = parcel.readLong();
                gw3.c(parcel);
                setUserProperty(string5, string6, ff1VarX2, zF3, j4);
                break;
            case 5:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zF4 = gw3.f(parcel);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    wx3Var15 = iInterfaceQueryLocalInterface2 instanceof ay3 ? (ay3) iInterfaceQueryLocalInterface2 : new wx3(strongBinder2);
                }
                gw3.c(parcel);
                getUserProperties(string7, string8, zF4, wx3Var15);
                break;
            case 6:
                String string9 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    wx3Var14 = iInterfaceQueryLocalInterface3 instanceof ay3 ? (ay3) iInterfaceQueryLocalInterface3 : new wx3(strongBinder3);
                }
                gw3.c(parcel);
                getMaxUserProperties(string9, wx3Var14);
                break;
            case 7:
                String string10 = parcel.readString();
                long j5 = parcel.readLong();
                gw3.c(parcel);
                setUserId(string10, j5);
                break;
            case 8:
                Bundle bundle3 = (Bundle) gw3.a(parcel, Bundle.CREATOR);
                long j6 = parcel.readLong();
                gw3.c(parcel);
                setConditionalUserProperty(bundle3, j6);
                break;
            case 9:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                Bundle bundle4 = (Bundle) gw3.a(parcel, Bundle.CREATOR);
                gw3.c(parcel);
                clearConditionalUserProperty(string11, string12, bundle4);
                break;
            case 10:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    wx3Var13 = iInterfaceQueryLocalInterface4 instanceof ay3 ? (ay3) iInterfaceQueryLocalInterface4 : new wx3(strongBinder4);
                }
                gw3.c(parcel);
                getConditionalUserProperties(string13, string14, wx3Var13);
                break;
            case 11:
                boolean zF5 = gw3.f(parcel);
                long j7 = parcel.readLong();
                gw3.c(parcel);
                setMeasurementEnabled(zF5, j7);
                break;
            case 12:
                long j8 = parcel.readLong();
                gw3.c(parcel);
                resetAnalyticsData(j8);
                break;
            case 13:
                long j9 = parcel.readLong();
                gw3.c(parcel);
                setMinimumSessionDuration(j9);
                break;
            case 14:
                long j10 = parcel.readLong();
                gw3.c(parcel);
                setSessionTimeoutDuration(j10);
                break;
            case 15:
                ff1 ff1VarX3 = ff1.a.X(parcel.readStrongBinder());
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                long j11 = parcel.readLong();
                gw3.c(parcel);
                setCurrentScreen(ff1VarX3, string15, string16, j11);
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    wx3Var12 = iInterfaceQueryLocalInterface5 instanceof ay3 ? (ay3) iInterfaceQueryLocalInterface5 : new wx3(strongBinder5);
                }
                gw3.c(parcel);
                getCurrentScreenName(wx3Var12);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    wx3Var11 = iInterfaceQueryLocalInterface6 instanceof ay3 ? (ay3) iInterfaceQueryLocalInterface6 : new wx3(strongBinder6);
                }
                gw3.c(parcel);
                getCurrentScreenClass(wx3Var11);
                break;
            case 18:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    iy3Var = iInterfaceQueryLocalInterface7 instanceof ky3 ? (ky3) iInterfaceQueryLocalInterface7 : new iy3(strongBinder7);
                }
                gw3.c(parcel);
                setInstanceIdProvider(iy3Var);
                break;
            case 19:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    wx3Var10 = iInterfaceQueryLocalInterface8 instanceof ay3 ? (ay3) iInterfaceQueryLocalInterface8 : new wx3(strongBinder8);
                }
                gw3.c(parcel);
                getCachedAppInstanceId(wx3Var10);
                break;
            case 20:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    wx3Var9 = iInterfaceQueryLocalInterface9 instanceof ay3 ? (ay3) iInterfaceQueryLocalInterface9 : new wx3(strongBinder9);
                }
                gw3.c(parcel);
                getAppInstanceId(wx3Var9);
                break;
            case 21:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    wx3Var8 = iInterfaceQueryLocalInterface10 instanceof ay3 ? (ay3) iInterfaceQueryLocalInterface10 : new wx3(strongBinder10);
                }
                gw3.c(parcel);
                getGmpAppId(wx3Var8);
                break;
            case 22:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    wx3Var7 = iInterfaceQueryLocalInterface11 instanceof ay3 ? (ay3) iInterfaceQueryLocalInterface11 : new wx3(strongBinder11);
                }
                gw3.c(parcel);
                generateEventId(wx3Var7);
                break;
            case 23:
                String string17 = parcel.readString();
                long j12 = parcel.readLong();
                gw3.c(parcel);
                beginAdUnitExposure(string17, j12);
                break;
            case 24:
                String string18 = parcel.readString();
                long j13 = parcel.readLong();
                gw3.c(parcel);
                endAdUnitExposure(string18, j13);
                break;
            case 25:
                ff1 ff1VarX4 = ff1.a.X(parcel.readStrongBinder());
                long j14 = parcel.readLong();
                gw3.c(parcel);
                onActivityStarted(ff1VarX4, j14);
                break;
            case 26:
                ff1 ff1VarX5 = ff1.a.X(parcel.readStrongBinder());
                long j15 = parcel.readLong();
                gw3.c(parcel);
                onActivityStopped(ff1VarX5, j15);
                break;
            case 27:
                ff1 ff1VarX6 = ff1.a.X(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) gw3.a(parcel, Bundle.CREATOR);
                long j16 = parcel.readLong();
                gw3.c(parcel);
                onActivityCreated(ff1VarX6, bundle5, j16);
                break;
            case 28:
                ff1 ff1VarX7 = ff1.a.X(parcel.readStrongBinder());
                long j17 = parcel.readLong();
                gw3.c(parcel);
                onActivityDestroyed(ff1VarX7, j17);
                break;
            case 29:
                ff1 ff1VarX8 = ff1.a.X(parcel.readStrongBinder());
                long j18 = parcel.readLong();
                gw3.c(parcel);
                onActivityPaused(ff1VarX8, j18);
                break;
            case 30:
                ff1 ff1VarX9 = ff1.a.X(parcel.readStrongBinder());
                long j19 = parcel.readLong();
                gw3.c(parcel);
                onActivityResumed(ff1VarX9, j19);
                break;
            case 31:
                ff1 ff1VarX10 = ff1.a.X(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    wx3Var6 = iInterfaceQueryLocalInterface12 instanceof ay3 ? (ay3) iInterfaceQueryLocalInterface12 : new wx3(strongBinder12);
                }
                long j20 = parcel.readLong();
                gw3.c(parcel);
                onActivitySaveInstanceState(ff1VarX10, wx3Var6, j20);
                break;
            case 32:
                Bundle bundle6 = (Bundle) gw3.a(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    wx3Var5 = iInterfaceQueryLocalInterface13 instanceof ay3 ? (ay3) iInterfaceQueryLocalInterface13 : new wx3(strongBinder13);
                }
                long j21 = parcel.readLong();
                gw3.c(parcel);
                performAction(bundle6, wx3Var5, j21);
                break;
            case 33:
                int i3 = parcel.readInt();
                String string19 = parcel.readString();
                ff1 ff1VarX11 = ff1.a.X(parcel.readStrongBinder());
                ff1 ff1VarX12 = ff1.a.X(parcel.readStrongBinder());
                ff1 ff1VarX13 = ff1.a.X(parcel.readStrongBinder());
                gw3.c(parcel);
                logHealthData(i3, string19, ff1VarX11, ff1VarX12, ff1VarX13);
                break;
            case 34:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    cy3Var3 = iInterfaceQueryLocalInterface14 instanceof gy3 ? (gy3) iInterfaceQueryLocalInterface14 : new cy3(strongBinder14);
                }
                gw3.c(parcel);
                setEventInterceptor(cy3Var3);
                break;
            case 35:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    cy3Var2 = iInterfaceQueryLocalInterface15 instanceof gy3 ? (gy3) iInterfaceQueryLocalInterface15 : new cy3(strongBinder15);
                }
                gw3.c(parcel);
                registerOnMeasurementEventListener(cy3Var2);
                break;
            case 36:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    cy3Var = iInterfaceQueryLocalInterface16 instanceof gy3 ? (gy3) iInterfaceQueryLocalInterface16 : new cy3(strongBinder16);
                }
                gw3.c(parcel);
                unregisterOnMeasurementEventListener(cy3Var);
                break;
            case 37:
                HashMap mapB = gw3.b(parcel);
                gw3.c(parcel);
                initForTests(mapB);
                break;
            case 38:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    wx3Var4 = iInterfaceQueryLocalInterface17 instanceof ay3 ? (ay3) iInterfaceQueryLocalInterface17 : new wx3(strongBinder17);
                }
                int i4 = parcel.readInt();
                gw3.c(parcel);
                getTestFlag(wx3Var4, i4);
                break;
            case 39:
                boolean zF6 = gw3.f(parcel);
                gw3.c(parcel);
                setDataCollectionEnabled(zF6);
                break;
            case 40:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    wx3Var3 = iInterfaceQueryLocalInterface18 instanceof ay3 ? (ay3) iInterfaceQueryLocalInterface18 : new wx3(strongBinder18);
                }
                gw3.c(parcel);
                isDataCollectionEnabled(wx3Var3);
                break;
            case 41:
            default:
                return false;
            case 42:
                Bundle bundle7 = (Bundle) gw3.a(parcel, Bundle.CREATOR);
                gw3.c(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case 43:
                long j22 = parcel.readLong();
                gw3.c(parcel);
                clearMeasurementEnabled(j22);
                break;
            case 44:
                Bundle bundle8 = (Bundle) gw3.a(parcel, Bundle.CREATOR);
                long j23 = parcel.readLong();
                gw3.c(parcel);
                setConsent(bundle8, j23);
                break;
            case 45:
                Bundle bundle9 = (Bundle) gw3.a(parcel, Bundle.CREATOR);
                long j24 = parcel.readLong();
                gw3.c(parcel);
                setConsentThirdParty(bundle9, j24);
                break;
            case 46:
                IBinder strongBinder19 = parcel.readStrongBinder();
                if (strongBinder19 != null) {
                    IInterface iInterfaceQueryLocalInterface19 = strongBinder19.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    wx3Var2 = iInterfaceQueryLocalInterface19 instanceof ay3 ? (ay3) iInterfaceQueryLocalInterface19 : new wx3(strongBinder19);
                }
                gw3.c(parcel);
                getSessionId(wx3Var2);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
