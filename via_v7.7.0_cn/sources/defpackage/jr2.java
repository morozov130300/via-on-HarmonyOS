package defpackage;

import java.util.Scanner;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class jr2 {
    public static String a(String str) {
        int iIndexOf;
        if (str == null) {
            return "";
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return "";
        }
        if (strTrim.startsWith("/*")) {
            int iIndexOf2 = strTrim.indexOf("*/");
            if (iIndexOf2 > 0) {
                strTrim = strTrim.substring(0, iIndexOf2 + 2);
            }
            String[] strArr = {"name:", "title:", "name ", "title "};
            int iIndexOf3 = -1;
            for (int i = 0; iIndexOf3 < 0 && i < 4; i++) {
                iIndexOf3 = strTrim.indexOf(strArr[i]);
                if (iIndexOf3 >= 0) {
                    iIndexOf3 += strArr[i].length();
                }
            }
            int iMax = Math.max(2, iIndexOf3);
            int iIndexOf4 = strTrim.indexOf("\n", iMax);
            if (iIndexOf4 < 0) {
                iIndexOf4 = strTrim.length() - 2;
            }
            return strTrim.substring(iMax, iIndexOf4).trim();
        }
        try {
            Scanner scanner = new Scanner(strTrim);
            boolean z = false;
            while (scanner.hasNextLine()) {
                try {
                    String strTrim2 = scanner.nextLine().trim();
                    if (!strTrim2.isEmpty()) {
                        if (!strTrim2.startsWith("//")) {
                            break;
                        }
                        if ("// ==UserScript==".equals(strTrim2)) {
                            z = true;
                        } else if (z && (iIndexOf = strTrim2.indexOf("@name")) > 0) {
                            String strTrim3 = strTrim2.substring(iIndexOf + 5).trim();
                            scanner.close();
                            return strTrim3;
                        }
                        if ("// ==/UserScript==".equals(strTrim2)) {
                            break;
                        }
                    }
                } catch (Throwable th) {
                    try {
                        scanner.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            scanner.close();
        } catch (Exception e) {
            he3.e(e);
        }
        if (strTrim.length() > 128) {
            strTrim = strTrim.substring(0, 128);
        }
        return strTrim.replace("\n", " ").trim();
    }
}
