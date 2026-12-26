package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class j22 {
    public static final j22 a = new j22();

    public final String a(String str, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder("<!DOCTYPE html><html><head><meta content=\"text/html; charset=utf-8\" http-equiv=\"Content-Type\"/><meta name=\"color-scheme\" content=\"light dark\"><meta name=\"viewport\" content=\"width=device-width, initial-scale=1, user-scalable=no, minimal-ui\">");
        if (str == null || str.length() == 0) {
            str3 = "";
        } else {
            str3 = "<title>" + str + "</title>";
        }
        sb.append(str3);
        if (str2 == null || str2.length() == 0) {
            str2 = "";
        }
        sb.append(str2);
        sb.append("</head>");
        return sb.toString();
    }
}
