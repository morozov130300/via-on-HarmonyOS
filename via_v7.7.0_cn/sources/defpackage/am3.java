package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class am3 extends zl3 {
    public final SparseIntArray d;
    public final Parcel e;
    public final int f;
    public final int g;
    public final String h;
    public int i;
    public int j;
    public int k;

    public am3(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new w6(), new w6(), new w6());
    }

    @Override // defpackage.zl3
    public void A(byte[] bArr) {
        Parcel parcel = this.e;
        if (bArr == null) {
            parcel.writeInt(-1);
        } else {
            parcel.writeInt(bArr.length);
            this.e.writeByteArray(bArr);
        }
    }

    @Override // defpackage.zl3
    public void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.e, 0);
    }

    @Override // defpackage.zl3
    public void E(int i) {
        this.e.writeInt(i);
    }

    @Override // defpackage.zl3
    public void G(Parcelable parcelable) {
        this.e.writeParcelable(parcelable, 0);
    }

    @Override // defpackage.zl3
    public void I(String str) {
        this.e.writeString(str);
    }

    @Override // defpackage.zl3
    public void a() {
        int i = this.i;
        if (i >= 0) {
            int i2 = this.d.get(i);
            int iDataPosition = this.e.dataPosition();
            this.e.setDataPosition(i2);
            this.e.writeInt(iDataPosition - i2);
            this.e.setDataPosition(iDataPosition);
        }
    }

    @Override // defpackage.zl3
    public zl3 b() {
        Parcel parcel = this.e;
        int iDataPosition = parcel.dataPosition();
        int i = this.j;
        if (i == this.f) {
            i = this.g;
        }
        return new am3(parcel, iDataPosition, i, this.h + "  ", this.a, this.b, this.c);
    }

    @Override // defpackage.zl3
    public boolean g() {
        return this.e.readInt() != 0;
    }

    @Override // defpackage.zl3
    public byte[] i() {
        int i = this.e.readInt();
        if (i < 0) {
            return null;
        }
        byte[] bArr = new byte[i];
        this.e.readByteArray(bArr);
        return bArr;
    }

    @Override // defpackage.zl3
    public CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.e);
    }

    @Override // defpackage.zl3
    public boolean m(int i) {
        while (true) {
            int i2 = this.j;
            int i3 = this.g;
            int i4 = this.k;
            if (i2 >= i3) {
                return i4 == i;
            }
            if (i4 == i) {
                return true;
            }
            if (String.valueOf(i4).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            this.e.setDataPosition(this.j);
            int i5 = this.e.readInt();
            this.k = this.e.readInt();
            this.j += i5;
        }
    }

    @Override // defpackage.zl3
    public int o() {
        return this.e.readInt();
    }

    @Override // defpackage.zl3
    public Parcelable q() {
        return this.e.readParcelable(getClass().getClassLoader());
    }

    @Override // defpackage.zl3
    public String s() {
        return this.e.readString();
    }

    @Override // defpackage.zl3
    public void w(int i) {
        a();
        this.i = i;
        this.d.put(i, this.e.dataPosition());
        E(0);
        E(i);
    }

    @Override // defpackage.zl3
    public void y(boolean z) {
        this.e.writeInt(z ? 1 : 0);
    }

    public am3(Parcel parcel, int i, int i2, String str, w6 w6Var, w6 w6Var2, w6 w6Var3) {
        super(w6Var, w6Var2, w6Var3);
        this.d = new SparseIntArray();
        this.i = -1;
        this.k = -1;
        this.e = parcel;
        this.f = i;
        this.g = i2;
        this.j = i;
        this.h = str;
    }
}
