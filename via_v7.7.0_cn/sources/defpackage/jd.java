package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class jd {
    public static final jd a = new jd();

    public final String a() {
        return hd.a.a("[secret, command.url, command.transfer, false, false]");
    }

    public final String b(String str, String str2, String str3, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        hd hdVar = hd.a;
        StringBuilder sb = new StringBuilder("[");
        dl3 dl3Var = dl3.a;
        sb.append(dl3Var.o(str));
        sb.append(',');
        sb.append(dl3Var.o(str2));
        sb.append(',');
        sb.append(dl3Var.o(str3));
        sb.append(',');
        sb.append(z);
        sb.append(',');
        sb.append(z2);
        sb.append(']');
        return hdVar.a(sb.toString());
    }

    public final String c(String str, boolean z) {
        str.getClass();
        return hd.a.b("[" + dl3.a.o(str) + ',' + z + ']');
    }
}
