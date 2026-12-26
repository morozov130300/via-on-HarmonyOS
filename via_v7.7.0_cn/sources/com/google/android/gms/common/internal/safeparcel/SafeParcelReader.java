package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class SafeParcelReader {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class ParseException extends RuntimeException {
        public ParseException(String str, Parcel parcel) {
            super(str + " Parcel: pos=" + parcel.dataPosition() + " size=" + parcel.dataSize());
        }
    }

    public static Bundle a(Parcel parcel, int i) {
        int iS = s(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iS == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iS);
        return bundle;
    }

    public static int[] b(Parcel parcel, int i) {
        int iS = s(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iS == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iS);
        return iArrCreateIntArray;
    }

    public static Parcelable c(Parcel parcel, int i, Parcelable.Creator creator) {
        int iS = s(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iS == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iS);
        return parcelable;
    }

    public static String d(Parcel parcel, int i) {
        int iS = s(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iS == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iS);
        return string;
    }

    public static ArrayList e(Parcel parcel, int i) {
        int iS = s(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iS == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iS);
        return arrayListCreateStringArrayList;
    }

    public static Object[] f(Parcel parcel, int i, Parcelable.Creator creator) {
        int iS = s(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iS == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iS);
        return objArrCreateTypedArray;
    }

    public static void g(Parcel parcel, int i) {
        if (parcel.dataPosition() == i) {
            return;
        }
        throw new ParseException("Overread allowed size end=" + i, parcel);
    }

    public static int h(int i) {
        return (char) i;
    }

    public static boolean i(Parcel parcel, int i) {
        w(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    public static Boolean j(Parcel parcel, int i) {
        int iS = s(parcel, i);
        if (iS == 0) {
            return null;
        }
        v(parcel, i, iS, 4);
        return Boolean.valueOf(parcel.readInt() != 0);
    }

    public static Double k(Parcel parcel, int i) {
        int iS = s(parcel, i);
        if (iS == 0) {
            return null;
        }
        v(parcel, i, iS, 8);
        return Double.valueOf(parcel.readDouble());
    }

    public static float l(Parcel parcel, int i) {
        w(parcel, i, 4);
        return parcel.readFloat();
    }

    public static Float m(Parcel parcel, int i) {
        int iS = s(parcel, i);
        if (iS == 0) {
            return null;
        }
        v(parcel, i, iS, 4);
        return Float.valueOf(parcel.readFloat());
    }

    public static int n(Parcel parcel) {
        return parcel.readInt();
    }

    public static IBinder o(Parcel parcel, int i) {
        int iS = s(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iS == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iS);
        return strongBinder;
    }

    public static int p(Parcel parcel, int i) {
        w(parcel, i, 4);
        return parcel.readInt();
    }

    public static long q(Parcel parcel, int i) {
        w(parcel, i, 8);
        return parcel.readLong();
    }

    public static Long r(Parcel parcel, int i) {
        int iS = s(parcel, i);
        if (iS == 0) {
            return null;
        }
        v(parcel, i, iS, 8);
        return Long.valueOf(parcel.readLong());
    }

    public static int s(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    public static void t(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + s(parcel, i));
    }

    public static int u(Parcel parcel) {
        int iN = n(parcel);
        int iS = s(parcel, iN);
        int iDataPosition = parcel.dataPosition();
        if (h(iN) != 20293) {
            throw new ParseException("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(iN))), parcel);
        }
        int i = iS + iDataPosition;
        if (i >= iDataPosition && i <= parcel.dataSize()) {
            return i;
        }
        throw new ParseException("Size read is invalid start=" + iDataPosition + " end=" + i, parcel);
    }

    public static void v(Parcel parcel, int i, int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        throw new ParseException("Expected size " + i3 + " got " + i2 + " (0x" + Integer.toHexString(i2) + ")", parcel);
    }

    public static void w(Parcel parcel, int i, int i2) {
        int iS = s(parcel, i);
        if (iS == i2) {
            return;
        }
        throw new ParseException("Expected size " + i2 + " got " + iS + " (0x" + Integer.toHexString(iS) + ")", parcel);
    }
}
