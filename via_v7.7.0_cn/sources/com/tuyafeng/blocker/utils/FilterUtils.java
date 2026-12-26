package com.tuyafeng.blocker.utils;

import android.webkit.MimeTypeMap;
import android.webkit.WebResourceRequest;
import defpackage.ah2;
import defpackage.c21;
import defpackage.hv0;
import defpackage.x11;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.LineNumberReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class FilterUtils {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public enum DownloadResult {
        FAILED,
        UNCHANGED,
        CHANGED
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements b {
        public final /* synthetic */ List a;

        public a(List list) {
            this.a = list;
        }

        @Override // com.tuyafeng.blocker.utils.FilterUtils.b
        public void a(String str) {
            x11 x11VarW = FilterUtils.w(str);
            if (x11VarW != null) {
                this.a.add(x11VarW);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        void a(String str);
    }

    public static String A(String str, String str2) {
        String strJ;
        if (str2 == null || str2.isEmpty() || (strJ = j(str)) == null || strJ.isEmpty()) {
            return null;
        }
        return String.format("%s##%s", strJ, str2.trim());
    }

    public static String B(String str, boolean z) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        if (!z) {
            return String.format("|%s", str);
        }
        String strJ = j(str);
        if (strJ == null) {
            return null;
        }
        return String.format("||%s^", strJ);
    }

    public static void a(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    public static c21 b(c21 c21Var) throws Throwable {
        String line;
        if (c21Var != null && c21Var.c() != null) {
            File file = new File(c21Var.c());
            if (file.exists()) {
                LineNumberReader lineNumberReader = null;
                try {
                    try {
                        LineNumberReader lineNumberReader2 = new LineNumberReader(new FileReader(file));
                        try {
                            String[] strArr = {"Title:", "Homepage:", "License:"};
                            int i = 20;
                            while (true) {
                                int i2 = i - 1;
                                if (i <= 0 || (line = lineNumberReader2.readLine()) == null) {
                                    break;
                                }
                                if (!line.isEmpty()) {
                                    if (line.charAt(0) == '!') {
                                        for (int i3 = 0; i3 < 3; i3++) {
                                            int iIndexOf = line.indexOf(strArr[i3]);
                                            if (iIndexOf >= 0) {
                                                line = line.substring(iIndexOf + strArr[i3].length()).trim();
                                                if (i3 == 0) {
                                                    c21Var.o(line);
                                                } else if (i3 == 1) {
                                                    c21Var.l(line);
                                                } else if (i3 == 2) {
                                                    c21Var.m(line);
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i2;
                            }
                            lineNumberReader2.skip(Long.MAX_VALUE);
                            c21Var.n(lineNumberReader2.getLineNumber() + 1);
                            a(lineNumberReader2);
                            return c21Var;
                        } catch (IOException e) {
                            e = e;
                            lineNumberReader = lineNumberReader2;
                            e.printStackTrace();
                            a(lineNumberReader);
                            return c21Var;
                        } catch (Throwable th) {
                            th = th;
                            lineNumberReader = lineNumberReader2;
                            a(lineNumberReader);
                            throw th;
                        }
                    } catch (IOException e2) {
                        e = e2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        return c21Var;
    }

    public static DownloadResult c(String str, String str2) throws Throwable {
        String strF;
        DownloadResult downloadResultD = d(str, str2);
        return (downloadResultD == DownloadResult.FAILED && (strF = f(str)) != null) ? d(strF, str2) : downloadResultD;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x013d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0142  */
    /* JADX WARN: Code duplicated, block: B:118:0x0121 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.net.HttpURLConnection] */
    public static DownloadResult d(String str, String str2) throws Throwable {
        HttpURLConnection httpURLConnection;
        String line;
        DownloadResult downloadResult;
        if (str == 0 || str.isEmpty() || str2 == null || str2.isEmpty()) {
            return DownloadResult.FAILED;
        }
        File file = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                try {
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_4) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/83.0.4103.116 Safari/537.36");
                    httpURLConnection.setReadTimeout(15000);
                    if (httpURLConnection.getResponseCode() != 200) {
                        DownloadResult downloadResult2 = DownloadResult.FAILED;
                        httpURLConnection.disconnect();
                        return downloadResult2;
                    }
                    File absoluteFile = new File(str2).getAbsoluteFile();
                    File fileCreateTempFile = File.createTempFile("subscription-", ".tmp", absoluteFile.getParentFile());
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                        try {
                            byte[] bArr = new byte[8192];
                            while (true) {
                                int i = inputStream.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i);
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable th) {
                                        th.addSuppressed(th);
                                    }
                                }
                                throw th;
                            }
                            fileOutputStream.close();
                            inputStream.close();
                            int contentLength = httpURLConnection.getContentLength();
                            if (contentLength < 0 || fileCreateTempFile.length() == contentLength) {
                                BufferedReader bufferedReader = new BufferedReader(new FileReader(fileCreateTempFile));
                                do {
                                    try {
                                        line = bufferedReader.readLine();
                                        if (line == null) {
                                            break;
                                        }
                                        line = line.trim();
                                        if (line.startsWith("<") && line.indexOf(62) >= 0) {
                                            DownloadResult downloadResult3 = DownloadResult.FAILED;
                                            bufferedReader.close();
                                            if (fileCreateTempFile != null) {
                                                fileCreateTempFile.delete();
                                            }
                                            httpURLConnection.disconnect();
                                            return downloadResult3;
                                        }
                                    } catch (Throwable th2) {
                                        try {
                                            bufferedReader.close();
                                        } catch (Throwable th3) {
                                            th2.addSuppressed(th3);
                                        }
                                        throw th2;
                                    }
                                } while (w(line) == null);
                                bufferedReader.close();
                                if (line == null) {
                                    DownloadResult downloadResult4 = DownloadResult.FAILED;
                                    if (fileCreateTempFile != null) {
                                        fileCreateTempFile.delete();
                                    }
                                    httpURLConnection.disconnect();
                                    return downloadResult4;
                                }
                                if (y(fileCreateTempFile, absoluteFile)) {
                                    if (!absoluteFile.setLastModified(System.currentTimeMillis()) && !fileCreateTempFile.renameTo(absoluteFile)) {
                                        downloadResult = DownloadResult.FAILED;
                                    }
                                    DownloadResult downloadResult5 = DownloadResult.UNCHANGED;
                                    if (fileCreateTempFile != null) {
                                        fileCreateTempFile.delete();
                                    }
                                    httpURLConnection.disconnect();
                                    return downloadResult5;
                                }
                                downloadResult = fileCreateTempFile.renameTo(absoluteFile) ? DownloadResult.CHANGED : DownloadResult.FAILED;
                            } else {
                                downloadResult = DownloadResult.FAILED;
                            }
                            fileCreateTempFile.delete();
                            httpURLConnection.disconnect();
                            return downloadResult;
                        } catch (Throwable th4) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                            }
                            throw th4;
                        }
                    } catch (Throwable th6) {
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        throw th6;
                    }
                } catch (Exception unused) {
                    DownloadResult downloadResult6 = DownloadResult.FAILED;
                    if (0 != 0) {
                        file.delete();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return downloadResult6;
                }
            } catch (Throwable th7) {
                th = th7;
                if (0 != 0) {
                    file.delete();
                }
                if (str != 0) {
                    str.disconnect();
                }
                throw th;
            }
        } catch (Exception unused2) {
            httpURLConnection = null;
        } catch (Throwable th8) {
            th = th8;
            str = 0;
            if (0 != 0) {
                file.delete();
            }
            if (str != 0) {
                str.disconnect();
            }
            throw th;
        }
    }

    public static String[] e(String str, char c) {
        int length = str == null ? 0 : str.length();
        if (length == 0) {
            return new String[0];
        }
        boolean z = false;
        int i = 0;
        boolean z2 = false;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) == c) {
                if (z) {
                    i++;
                    z = false;
                }
                z2 = true;
            } else {
                z = true;
            }
        }
        if (z) {
            i++;
        }
        if (!z2) {
            return new String[]{str};
        }
        if (i == 0) {
            return new String[0];
        }
        String[] strArr = new String[i];
        int i3 = 0;
        int i4 = -1;
        for (int i5 = 0; i5 < length; i5++) {
            if (str.charAt(i5) == c) {
                if (i4 >= 0) {
                    strArr[i3] = str.substring(i4, i5);
                    i3++;
                    i4 = -1;
                }
            } else if (i4 < 0) {
                i4 = i5;
            }
        }
        if (i4 >= 0) {
            strArr[i3] = str.substring(i4, length);
        }
        return strArr;
    }

    public static String f(String str) {
        int iIndexOf;
        if (str != null && !str.isEmpty() && !str.startsWith("https://fastly.jsdelivr.net/")) {
            if (str.length() > 25 && str.startsWith("https://cdn.jsdelivr.net/")) {
                return "https://fastly.jsdelivr.net/".concat(str.substring(25));
            }
            if (str.length() > 34 && str.startsWith("https://raw.githubusercontent.com/")) {
                int iIndexOf2 = str.indexOf(47, 34);
                if (iIndexOf2 < 0 || (iIndexOf = str.indexOf(47, iIndexOf2 + 1)) <= 0) {
                    return null;
                }
                return "https://fastly.jsdelivr.net/gh/" + str.substring(34, iIndexOf) + '@' + str.substring(iIndexOf + 1);
            }
            if (str.length() > 19 && str.startsWith("https://github.com/")) {
                return "https://fastly.jsdelivr.net/gh/" + str.substring(19).replace("/blob/", "@");
            }
            if (str.length() > 18 && str.startsWith("https://unpkg.com/")) {
                return "https://fastly.jsdelivr.net/npm/".concat(str.substring(18));
            }
        }
        return null;
    }

    public static int g(WebResourceRequest webResourceRequest, String str) {
        boolean z;
        int i;
        String string = webResourceRequest.getUrl().toString();
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        if (webResourceRequest.isForMainFrame() && string.equals(str)) {
            z = true;
            i = 512;
        } else {
            z = false;
            i = 0;
        }
        if (string.startsWith("ws")) {
            i |= 8192;
        }
        if (requestHeaders != null && "XMLHttpRequest".equals(requestHeaders.get("X-Requested-With"))) {
            i |= 16384;
        }
        String strK = k(string);
        if ("js".equals(strK)) {
            return i | 32;
        }
        if ("css".equals(strK)) {
            return i | 128;
        }
        if ("otf".equals(strK) || "ttf".equals(strK) || "ttc".equals(strK) || "woff".equals(strK) || "woff2".equals(strK)) {
            return i | 2048;
        }
        if (!"php".equals(strK)) {
            String strL = l(strK);
            if (!"application/octet-stream".equals(strL)) {
                return i(strL) | i;
            }
        }
        if (z) {
            return i | 16;
        }
        String strTrim = requestHeaders == null ? null : requestHeaders.get("Accept");
        if (strTrim == null || "*/*".equals(strTrim)) {
            return i | 3312;
        }
        int iIndexOf = strTrim.indexOf(44);
        if (iIndexOf > 0) {
            strTrim = strTrim.substring(0, iIndexOf).trim();
        }
        return i(strTrim) | i;
    }

    public static int h(String str, String str2) {
        boolean z;
        int i;
        if (str.equals(str2)) {
            z = true;
            i = 512;
        } else {
            z = false;
            i = 0;
        }
        if (str.startsWith("ws")) {
            i |= 8192;
        }
        String strK = k(str);
        if ("js".equals(strK)) {
            return i | 32;
        }
        if ("css".equals(strK)) {
            return i | 128;
        }
        if ("otf".equals(strK) || "ttf".equals(strK) || "ttc".equals(strK) || "woff".equals(strK) || "woff2".equals(strK)) {
            return i | 2048;
        }
        if (!"php".equals(strK)) {
            String strL = l(strK);
            if (!"application/octet-stream".equals(strL)) {
                return i(strL) | i;
            }
        }
        return z ? i | 16 : i | 3312;
    }

    public static int i(String str) {
        if (str == null || str.isEmpty()) {
            return 16;
        }
        if ("application/javascript".equals(str) || "application/x-javascript".equals(str) || "text/javascript".equals(str) || "application/json".equals(str)) {
            return 32;
        }
        if ("text/css".equals(str)) {
            return 128;
        }
        if (str.startsWith("image/")) {
            return 64;
        }
        if (str.startsWith("video/") || str.startsWith("audio/")) {
            return 1024;
        }
        return str.startsWith("font/") ? 2048 : 16;
    }

    public static String j(String str) {
        int iO;
        int iN;
        if (str == null || str.isEmpty() || iO >= (iN = n(str, (iO = o(str))))) {
            return null;
        }
        return str.substring(iO, iN);
    }

    public static String k(String str) {
        if (str != null && !str.isEmpty()) {
            int iIndexOf = str.indexOf(63);
            if (iIndexOf > 0) {
                str = str.substring(0, iIndexOf);
            }
            int iLastIndexOf = str.lastIndexOf(47);
            if (iLastIndexOf > 0) {
                str = str.substring(iLastIndexOf + 1);
            }
            int iIndexOf2 = str.indexOf(46);
            if (iIndexOf2 > 0) {
                String lowerCase = str.substring(iIndexOf2 + 1).toLowerCase(Locale.ROOT);
                if (!lowerCase.isEmpty() && lowerCase.length() <= 8) {
                    return lowerCase;
                }
            }
        }
        return null;
    }

    public static String l(String str) {
        if ("js".equals(str)) {
            return "application/javascript";
        }
        if ("mhtml".equals(str) || "mht".equals(str)) {
            return "multipart/related";
        }
        if ("json".equals(str)) {
            return "application/json";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(str);
        return (mimeTypeFromExtension == null || mimeTypeFromExtension.isEmpty()) ? "application/octet-stream" : mimeTypeFromExtension;
    }

    public static String m(String str) {
        int iLastIndexOf;
        int iLastIndexOf2;
        if (str.isEmpty() || (iLastIndexOf = str.lastIndexOf(46)) < 0 || (iLastIndexOf2 = str.lastIndexOf(46, iLastIndexOf - 1)) < 0) {
            return str;
        }
        if ("|com|net|org|gov|co|".contains("|" + str.substring(iLastIndexOf2 + 1, iLastIndexOf) + "|")) {
            iLastIndexOf2 = str.lastIndexOf(".", iLastIndexOf2 - 1);
        }
        return str.substring(iLastIndexOf2 + 1);
    }

    public static int n(String str, int i) {
        char cCharAt;
        if (i < str.length() && str.charAt(i) == '[') {
            int iIndexOf = str.indexOf(93, i);
            if (iIndexOf < 0) {
                return i;
            }
            i = iIndexOf + 1;
        }
        while (i < str.length() && (cCharAt = str.charAt(i)) != ':' && cCharAt != '/' && cCharAt != '?' && cCharAt != '#') {
            i++;
        }
        return i;
    }

    public static int o(String str) {
        int i;
        char cCharAt;
        char cCharAt2;
        if (!str.startsWith("//")) {
            int i2 = 0;
            while (true) {
                if (i2 < str.length() && (cCharAt = str.charAt(i2)) != '/' && cCharAt != '?' && cCharAt != '#' && cCharAt != '[') {
                    if (cCharAt == ':') {
                        int i3 = i2 + 1;
                        if (str.startsWith("//", i3)) {
                            i = i2 + 3;
                            break;
                        }
                        int i4 = i3;
                        while (i4 < str.length() && str.charAt(i4) >= '0' && str.charAt(i4) <= '9') {
                            i4++;
                        }
                        if (i4 == i3 || (i4 < str.length() && "/?#".indexOf(str.charAt(i4)) < 0)) {
                            return str.length();
                        }
                    } else {
                        i2++;
                    }
                }
                i = 0;
                break;
            }
        }
        i = 2;
        int i5 = i;
        while (i < str.length() && (cCharAt2 = str.charAt(i)) != '/' && cCharAt2 != '?' && cCharAt2 != '#') {
            if (cCharAt2 == '@') {
                i5 = i + 1;
            }
            i++;
        }
        return i5;
    }

    public static boolean p(char c) {
        return c == '/' || c == '.';
    }

    public static boolean q(char c) {
        if (c >= '0' && c <= '9') {
            return false;
        }
        if (c < 'A' || c > 'Z') {
            return ((c >= 'a' && c <= 'z') || c == '_' || c == '-' || c == '.' || c == '%') ? false : true;
        }
        return false;
    }

    public static boolean r(String str, String str2) {
        return (str == null || str2 == null || str.equals(str2) || str.contains(m(str2))) ? false : true;
    }

    public static List s(String str) {
        ArrayList arrayList = new ArrayList();
        x(str, new a(arrayList));
        return arrayList;
    }

    public static boolean t(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return true;
        }
        if (str.charAt(0) != '|') {
            return (str.indexOf(42) >= 0 || str.indexOf(94) >= 0 || str.indexOf(124) >= 0) ? u(z(str), str2) : str2.contains(str);
        }
        int iO = o(str2);
        int iN = n(str2, iO);
        for (int i = iO; i < iN; i++) {
            if ((i == iO || str2.charAt(i - 1) == '.') && v(str, str2, 1, i, iN)) {
                return true;
            }
        }
        return false;
    }

    public static boolean u(String str, String str2) {
        return v(str, str2, 0, 0, -1);
    }

    public static boolean v(String str, String str2, int i, int i2, int i3) {
        int length = str2.length();
        int i4 = -1;
        int i5 = -1;
        while (true) {
            boolean z = false;
            if (i2 >= str2.length()) {
                while (i < str.length() && (str.charAt(i) == '*' || str.charAt(i) == '^')) {
                    i++;
                }
                return i == str.length();
            }
            if (i3 >= 0 && i == str.length()) {
                return true;
            }
            if (i < str.length() && ((str.charAt(i) == '^' && q(str2.charAt(i2))) || ((str.charAt(i) == '|' && p(str2.charAt(i2))) || str.charAt(i) == str2.charAt(i2)))) {
                i2++;
                i++;
            } else if (i < str.length() && str.charAt(i) == '*') {
                int i6 = i + 1;
                if (i6 < str.length() && str.charAt(i6) == '/') {
                    z = true;
                }
                i4 = i;
                i = i6;
                length = (i2 > i3 || z) ? str2.length() : i3;
                i5 = i2;
            } else {
                if (i4 == -1 || i5 >= length) {
                    return false;
                }
                i = i4 + 1;
                i5++;
                i2 = i5;
            }
        }
    }

    public static x11 w(String str) {
        if (str == null || str.isEmpty() || str.charAt(0) == '!') {
            return null;
        }
        return (str.contains("##") || str.contains("#@#")) ? hv0.d(str) : ah2.i(str);
    }

    public static void x(String str, b bVar) {
        int iMin;
        if (str == null || str.isEmpty()) {
            return;
        }
        File file = new File(str);
        if (file.isFile() && (iMin = (int) Math.min(file.length(), 65536L)) != 0) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file), iMin);
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            bufferedReader.close();
                            return;
                        }
                        bVar.a(line);
                    } catch (Throwable th) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                    e.printStackTrace();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static boolean y(File file, File file2) throws IOException {
        long length = file.length();
        if (length != file2.length()) {
            return false;
        }
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            DataInputStream dataInputStream2 = new DataInputStream(new FileInputStream(file2));
            try {
                byte[] bArr = new byte[8192];
                byte[] bArr2 = new byte[8192];
                while (length > 0) {
                    int iMin = (int) Math.min(length, 8192L);
                    dataInputStream.readFully(bArr, 0, iMin);
                    dataInputStream2.readFully(bArr2, 0, iMin);
                    if (!Arrays.equals(bArr, bArr2)) {
                        dataInputStream2.close();
                        dataInputStream.close();
                        return false;
                    }
                    length -= (long) iMin;
                }
                dataInputStream2.close();
                dataInputStream.close();
                return true;
            } catch (Throwable th) {
                try {
                    dataInputStream2.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                dataInputStream.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static String z(String str) {
        if (str.isEmpty()) {
            return str;
        }
        if (str.charAt(0) != '*') {
            str = "*".concat(str);
        }
        return str.charAt(str.length() + (-1)) != '*' ? str.concat("*") : str;
    }
}
