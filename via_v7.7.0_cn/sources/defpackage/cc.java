package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class cc implements gb1, Cloneable {
    public final String c;
    public final String e;
    public final yt1[] m;

    public cc(String str, String str2, yt1[] yt1VarArr) {
        if (str == null) {
            py1.a("Name may not be null");
            throw null;
        }
        this.c = str;
        this.e = str2;
        if (yt1VarArr != null) {
            this.m = yt1VarArr;
        } else {
            this.m = new yt1[0];
        }
    }

    public Object clone() {
        return super.clone();
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gb1)) {
            return false;
        }
        cc ccVar = (cc) obj;
        return this.c.equals(ccVar.c) && pk1.a(this.e, ccVar.e) && pk1.b(this.m, ccVar.m);
    }

    @Override // defpackage.gb1
    public String getName() {
        return this.c;
    }

    @Override // defpackage.gb1
    public String getValue() {
        return this.e;
    }

    public int hashCode() {
        int iD = pk1.d(pk1.d(17, this.c), this.e);
        int i = 0;
        while (true) {
            yt1[] yt1VarArr = this.m;
            if (i >= yt1VarArr.length) {
                return iD;
            }
            iD = pk1.d(iD, yt1VarArr[i]);
            i++;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append(this.c);
        if (this.e != null) {
            sb.append("=");
            sb.append(this.e);
        }
        for (int i = 0; i < this.m.length; i++) {
            sb.append("; ");
            sb.append(this.m[i]);
        }
        return sb.toString();
    }
}
