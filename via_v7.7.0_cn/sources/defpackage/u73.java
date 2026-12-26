package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class u73 extends jc3 {
    public boolean g;
    public String h;
    public String i;

    public u73(int i, String str, String str2, String str3, boolean z) {
        this(i, str, str2, str3, z, false);
    }

    @Override // defpackage.jc3
    public String e() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        return this.g ? this.h : this.i;
    }

    @Override // defpackage.jc3, defpackage.rb
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && super.equals(obj) && this.g == ((u73) obj).g;
    }

    @Override // defpackage.jc3, defpackage.rb
    public int hashCode() {
        return (super.hashCode() * 31) + (this.g ? 1 : 0);
    }

    public boolean j() {
        return this.g;
    }

    public void k(boolean z) {
        this.g = z;
    }

    public u73(int i, int i2, String str, boolean z) {
        super(i, i2, str);
        this.g = z;
    }

    public u73(int i, String str, String str2, boolean z) {
        this(i, str, str2, z, false);
    }

    public u73(int i, String str, boolean z) {
        this(i, str, (String) null, z);
    }

    public u73(int i, String str, String str2, boolean z, boolean z2) {
        super(i, str, str2, z2);
        this.g = z;
    }

    public u73(int i, String str, String str2, String str3, boolean z, boolean z2) {
        super(i, str, null, z2);
        this.g = z;
        this.h = str2;
        this.i = str3;
    }
}
