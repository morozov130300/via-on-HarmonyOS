package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class jl4 extends bs3 implements IInterface {
    public jl4(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final ff1 Y(ff1 ff1Var, String str, int i, ff1 ff1Var2) {
        Parcel parcelX = X();
        jx3.e(parcelX, ff1Var);
        parcelX.writeString(str);
        parcelX.writeInt(i);
        jx3.e(parcelX, ff1Var2);
        Parcel parcelW = W(2, parcelX);
        ff1 ff1VarX = ff1.a.X(parcelW.readStrongBinder());
        parcelW.recycle();
        return ff1VarX;
    }

    public final ff1 Z(ff1 ff1Var, String str, int i, ff1 ff1Var2) {
        Parcel parcelX = X();
        jx3.e(parcelX, ff1Var);
        parcelX.writeString(str);
        parcelX.writeInt(i);
        jx3.e(parcelX, ff1Var2);
        Parcel parcelW = W(3, parcelX);
        ff1 ff1VarX = ff1.a.X(parcelW.readStrongBinder());
        parcelW.recycle();
        return ff1VarX;
    }
}
