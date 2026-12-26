package defpackage;

import java.net.URI;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class is1 {
    public final String a;
    public final String b;
    public final URI c;

    public is1(String str, String str2, URI uri) {
        this.a = str;
        this.b = str2;
        this.c = uri;
    }

    public String a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            is1 is1Var = (is1) obj;
            String str = this.a;
            String str2 = is1Var.a;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            String str3 = this.b;
            String str4 = is1Var.b;
            if (str3 == null ? str4 != null : !str3.equals(str4)) {
                return false;
            }
            URI uri = this.c;
            URI uri2 = is1Var.c;
            if (uri == null ? uri2 == null : uri.equals(uri2)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        URI uri = this.c;
        return iHashCode2 + (uri != null ? uri.hashCode() : 0);
    }
}
