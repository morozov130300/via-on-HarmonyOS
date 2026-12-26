package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ek4 extends bs3 implements IInterface {
    public ek4(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int Y() {
        Parcel parcelW = W(6, X());
        int i = parcelW.readInt();
        parcelW.recycle();
        return i;
    }

    public final int Z(ff1 ff1Var, String str, boolean z) {
        Parcel parcelX = X();
        jx3.e(parcelX, ff1Var);
        parcelX.writeString(str);
        jx3.c(parcelX, z);
        Parcel parcelW = W(3, parcelX);
        int i = parcelW.readInt();
        parcelW.recycle();
        return i;
    }

    public final int a0(ff1 ff1Var, String str, boolean z) {
        Parcel parcelX = X();
        jx3.e(parcelX, ff1Var);
        parcelX.writeString(str);
        jx3.c(parcelX, z);
        Parcel parcelW = W(5, parcelX);
        int i = parcelW.readInt();
        parcelW.recycle();
        return i;
    }

    public final ff1 b0(ff1 ff1Var, String str, int i) {
        Parcel parcelX = X();
        jx3.e(parcelX, ff1Var);
        parcelX.writeString(str);
        parcelX.writeInt(i);
        Parcel parcelW = W(2, parcelX);
        ff1 ff1VarX = ff1.a.X(parcelW.readStrongBinder());
        parcelW.recycle();
        return ff1VarX;
    }

    public final ff1 c0(ff1 ff1Var, String str, int i, ff1 ff1Var2) {
        Parcel parcelX = X();
        jx3.e(parcelX, ff1Var);
        parcelX.writeString(str);
        parcelX.writeInt(i);
        jx3.e(parcelX, ff1Var2);
        Parcel parcelW = W(8, parcelX);
        ff1 ff1VarX = ff1.a.X(parcelW.readStrongBinder());
        parcelW.recycle();
        return ff1VarX;
    }

    public final ff1 d0(ff1 ff1Var, String str, int i) {
        Parcel parcelX = X();
        jx3.e(parcelX, ff1Var);
        parcelX.writeString(str);
        parcelX.writeInt(i);
        Parcel parcelW = W(4, parcelX);
        ff1 ff1VarX = ff1.a.X(parcelW.readStrongBinder());
        parcelW.recycle();
        return ff1VarX;
    }

    public final ff1 e0(ff1 ff1Var, String str, boolean z, long j) {
        Parcel parcelX = X();
        jx3.e(parcelX, ff1Var);
        parcelX.writeString(str);
        jx3.c(parcelX, z);
        parcelX.writeLong(j);
        Parcel parcelW = W(7, parcelX);
        ff1 ff1VarX = ff1.a.X(parcelW.readStrongBinder());
        parcelW.recycle();
        return ff1VarX;
    }
}
