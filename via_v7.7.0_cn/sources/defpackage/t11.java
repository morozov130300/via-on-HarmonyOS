package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.webkit.URLUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class t11 {
    public static String A(Context context) {
        return w(context, "opened");
    }

    public static String B(Context context, Uri uri) {
        if (uri == null) {
            return "";
        }
        if (!uri.toString().startsWith("file://")) {
            return DocumentsContract.isDocumentUri(context, uri) ? r(context, uri) : l(context, uri);
        }
        String string = uri.toString();
        return string.substring(string.indexOf("file://") + 7);
    }

    public static String C(Context context) {
        return w(context, "offline");
    }

    public static String D(Context context) {
        return w(context, "settings");
    }

    public static String E(Context context) {
        return w(context, "skins");
    }

    public static String F(Context context, String str) {
        return x(context, "skins", str);
    }

    public static String G(Context context) {
        return y(context, "subscribed.txt");
    }

    public static String H(Context context) {
        return w(context, "tabs");
    }

    public static String I(Context context, String str) {
        return x(context, "tabs", str);
    }

    public static String J(String str, String str2) {
        int iLastIndexOf = str2.lastIndexOf(46);
        return iLastIndexOf < 0 ? K(str, str2, "") : K(str, str2.substring(0, iLastIndexOf), str2.substring(iLastIndexOf));
    }

    public static String K(String str, String str2, String str3) {
        if (!str.endsWith("/")) {
            str = str.concat("/");
        }
        File file = new File(str);
        boolean zExists = file.exists();
        if (!zExists) {
            zExists = file.mkdirs();
        }
        String str4 = str2 + str3;
        if (zExists) {
            File file2 = new File(file, str4);
            int i = 0;
            while (file2.exists()) {
                i++;
                str4 = str2 + " (" + i + ")" + str3;
                file2 = new File(file, str4);
            }
        }
        return str4;
    }

    public static boolean L(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            if (file.isDirectory()) {
                return true;
            }
            if (!file.delete()) {
                return false;
            }
        }
        return file.mkdirs();
    }

    public static String M(File file) throws Throwable {
        BufferedReader bufferedReader = null;
        if (file == null || !file.isFile()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                        sb.append("\n");
                    } catch (Exception e) {
                        e = e;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        df1.a(bufferedReader);
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        df1.a(bufferedReader);
                        throw th;
                    }
                }
                df1.a(bufferedReader2);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        return sb.toString().trim();
    }

    public static List N(File file) throws Throwable {
        BufferedReader bufferedReader = null;
        if (file == null || !file.isFile()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            df1.a(bufferedReader2);
                            return arrayList;
                        }
                        String strTrim = line.trim();
                        if (!strTrim.isEmpty()) {
                            arrayList.add(strTrim);
                        }
                    } catch (Exception e) {
                        e = e;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        df1.a(bufferedReader);
                        return arrayList;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        df1.a(bufferedReader);
                        throw th;
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean O(File file, String str) throws Throwable {
        OutputStreamWriter outputStreamWriter = null;
        try {
            try {
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream(file), j20.a);
                try {
                    outputStreamWriter2.write(str);
                    try {
                        outputStreamWriter2.close();
                        return true;
                    } catch (Exception e) {
                        he3.b(e);
                        return true;
                    }
                } catch (Exception e2) {
                    e = e2;
                    outputStreamWriter = outputStreamWriter2;
                    he3.b(e);
                    if (outputStreamWriter == null) {
                        return false;
                    }
                    try {
                        outputStreamWriter.close();
                        return false;
                    } catch (Exception e3) {
                        he3.b(e3);
                        return false;
                    }
                } catch (Throwable th) {
                    th = th;
                    outputStreamWriter = outputStreamWriter2;
                    if (outputStreamWriter != null) {
                        try {
                            outputStreamWriter.close();
                        } catch (Exception e4) {
                            he3.b(e4);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e5) {
            e = e5;
        }
    }

    public static boolean P(File file, List list) throws Throwable {
        OutputStreamWriter outputStreamWriter = null;
        try {
            try {
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream(file), j20.a);
                try {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (!str.isEmpty()) {
                            outputStreamWriter2.write(str);
                            outputStreamWriter2.write(10);
                        }
                    }
                    df1.a(outputStreamWriter2);
                    return true;
                } catch (Exception e) {
                    e = e;
                    outputStreamWriter = outputStreamWriter2;
                    he3.b(e);
                    df1.a(outputStreamWriter);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    outputStreamWriter = outputStreamWriter2;
                    df1.a(outputStreamWriter);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0048, code lost:
    
        if (r4.delete() == false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(java.io.File r3, java.io.File r4) {
        /*
            r0 = 0
            if (r3 == 0) goto L93
            boolean r1 = r3.canRead()
            if (r1 == 0) goto L93
            boolean r1 = r3.exists()
            if (r1 == 0) goto L93
            if (r4 != 0) goto L13
            goto L93
        L13:
            boolean r1 = r4.exists()
            if (r1 == 0) goto L4b
            boolean r1 = r4.canRead()
            if (r1 == 0) goto L4a
            boolean r1 = r4.canWrite()
            if (r1 != 0) goto L26
            goto L4a
        L26:
            boolean r1 = r4.isDirectory()
            if (r1 == 0) goto L44
            java.io.File r1 = new java.io.File
            java.lang.String r2 = r3.getName()
            r1.<init>(r4, r2)
            boolean r4 = r1.exists()
            if (r4 == 0) goto L42
            boolean r4 = r1.delete()
            if (r4 != 0) goto L42
            return r0
        L42:
            r4 = r1
            goto L4b
        L44:
            boolean r1 = r4.delete()
            if (r1 != 0) goto L4b
        L4a:
            return r0
        L4b:
            java.io.BufferedInputStream r1 = new java.io.BufferedInputStream     // Catch: java.lang.Exception -> L7a
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L7a
            r2.<init>(r3)     // Catch: java.lang.Exception -> L7a
            r1.<init>(r2)     // Catch: java.lang.Exception -> L7a
            java.io.BufferedOutputStream r3 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L7c
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L7c
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L7c
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L7c
            r4 = 1024(0x400, float:1.435E-42)
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L70
        L63:
            int r2 = r1.read(r4)     // Catch: java.lang.Throwable -> L70
            if (r2 <= 0) goto L72
            r3.write(r4, r0, r2)     // Catch: java.lang.Throwable -> L70
            r3.flush()     // Catch: java.lang.Throwable -> L70
            goto L63
        L70:
            r4 = move-exception
            goto L7e
        L72:
            r3.close()     // Catch: java.lang.Throwable -> L7c
            r3 = 1
            r1.close()     // Catch: java.lang.Exception -> L7a
            return r3
        L7a:
            r3 = move-exception
            goto L90
        L7c:
            r3 = move-exception
            goto L87
        L7e:
            r3.close()     // Catch: java.lang.Throwable -> L82
            goto L86
        L82:
            r3 = move-exception
            r4.addSuppressed(r3)     // Catch: java.lang.Throwable -> L7c
        L86:
            throw r4     // Catch: java.lang.Throwable -> L7c
        L87:
            r1.close()     // Catch: java.lang.Throwable -> L8b
            goto L8f
        L8b:
            r4 = move-exception
            r3.addSuppressed(r4)     // Catch: java.lang.Exception -> L7a
        L8f:
            throw r3     // Catch: java.lang.Exception -> L7a
        L90:
            r3.printStackTrace()
        L93:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t11.a(java.io.File, java.io.File):boolean");
    }

    public static String b(Context context, Uri uri, File file) {
        String path = null;
        if (uri != null && uri.getAuthority() != null && file != null) {
            try {
                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                try {
                    File fileE = e(inputStreamOpenInputStream, file);
                    if (fileE != null) {
                        path = fileE.getPath();
                    }
                    if (inputStreamOpenInputStream == null) {
                        return path;
                    }
                    inputStreamOpenInputStream.close();
                    return path;
                } catch (Throwable th) {
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (IOException e) {
                he3.e(e);
            }
        }
        return path;
    }

    public static boolean c(File file) {
        if (file == null) {
            return false;
        }
        if (!file.exists()) {
            return file.mkdirs();
        }
        if (file.isDirectory()) {
            return true;
        }
        return file.delete() && file.mkdirs();
    }

    public static boolean d(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return c(new File(str));
    }

    public static File e(InputStream inputStream, File file) {
        if (inputStream == null || !d(file.getParent()) || (file.exists() && !file.delete())) {
            return null;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i != -1) {
                        fileOutputStream.write(bArr, 0, i);
                    } else {
                        fileOutputStream.flush();
                        try {
                            fileOutputStream.close();
                            return file;
                        } catch (IOException e) {
                            e = e;
                        }
                    }
                    e = e;
                    file = null;
                    he3.e(e);
                    return file;
                }
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            file = null;
        }
    }

    public static boolean f(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists()) {
            return true;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (!f(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    public static boolean g(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return f(new File(str));
    }

    public static void h(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        File file = new File(str);
        if (file.isDirectory()) {
            return;
        }
        L(file);
    }

    public static String i(Context context, String str) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir == null) {
            externalCacheDir = context.getCacheDir();
        }
        File file = new File(externalCacheDir, str);
        if (file.exists() || file.mkdirs()) {
            return file.toString();
        }
        return null;
    }

    public static String j(Context context, String str, String str2) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir == null) {
            externalCacheDir = context.getCacheDir();
        }
        File file = new File(externalCacheDir, str);
        if (file.exists() || file.mkdirs()) {
            return new File(file, str2).getAbsolutePath();
        }
        return null;
    }

    public static String k(Context context) {
        return w(context, "content");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    public static String l(Context context, Uri uri) {
        Exception exc;
        String string;
        String[] strArr = {"_data"};
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, strArr, null, null, null);
            if (cursorQuery != null) {
                try {
                    cursorQuery.moveToFirst();
                    string = cursorQuery.getString(cursorQuery.getColumnIndex(strArr[0]));
                } catch (Throwable th) {
                    try {
                        cursorQuery.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } else {
                string = "";
            }
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Exception e) {
                    exc = e;
                    exc.printStackTrace();
                }
            }
        } catch (Exception e2) {
            exc = e2;
            string = "";
            exc.printStackTrace();
            if (string == null) {
                return "";
            }
            return string;
        }
        if (string == null) {
            return "";
        }
        return string;
    }

    public static String m(String str) {
        if (str != null) {
            String strTrim = str.trim();
            if (!strTrim.isEmpty()) {
                String strReplaceAll = strTrim.replaceAll("[\\\\:*?\"<>|]", "");
                do {
                    strReplaceAll = strReplaceAll.replace("//", "/");
                } while (strReplaceAll.indexOf("//") >= 0);
                return strReplaceAll;
            }
        }
        return "";
    }

    public static String n(String str) {
        if (str == null) {
            return "";
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return "";
        }
        String strReplaceAll = strTrim.replaceAll("[/\\\\:*?\"<>|]", "-");
        if (strReplaceAll.length() > 200) {
            strReplaceAll = strReplaceAll.substring(0, 200);
        }
        try {
            if (strReplaceAll.getBytes("UTF-8").length <= 200) {
                return strReplaceAll;
            }
            int length = strReplaceAll.length();
            int i = 0;
            while (i < length) {
                int i2 = ((i + length) + 1) / 2;
                if (strReplaceAll.substring(0, i2).getBytes("UTF-8").length <= 200) {
                    i = i2;
                } else {
                    length = i2 - 1;
                }
            }
            return strReplaceAll.substring(0, i);
        } catch (UnsupportedEncodingException e) {
            he3.j(e);
            return strReplaceAll;
        }
    }

    public static String o(Context context) {
        return y(context, "custom.txt");
    }

    public static String p(String str) {
        String absolutePath;
        if (Build.VERSION.SDK_INT >= 29) {
            absolutePath = File.separator + "sdcard";
        } else {
            absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
        }
        String str2 = absolutePath + File.separator;
        return (str == null || str.isEmpty()) ? str2 : str2.concat(str);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static String q(String str, String str2) {
        char c;
        StringBuilder sb = new StringBuilder();
        if (str == null || str.isEmpty()) {
            if (Build.VERSION.SDK_INT >= 29) {
                sb.append(File.separatorChar);
                sb.append("sdcard");
            } else {
                sb.append(Environment.getExternalStorageDirectory().getAbsolutePath());
            }
            c = File.separatorChar;
            sb.append(c);
        } else {
            char cCharAt = str.charAt(0);
            c = File.separatorChar;
            if (cCharAt != c) {
                if (Build.VERSION.SDK_INT >= 29) {
                    sb.append(File.separatorChar);
                    sb.append("sdcard");
                } else {
                    sb.append(Environment.getExternalStorageDirectory().getAbsolutePath());
                }
                c = File.separatorChar;
                sb.append(c);
            }
        }
        if (str != null && !str.isEmpty()) {
            sb.append(str);
            if (str.charAt(str.length() - 1) != c) {
                sb.append(c);
            }
        }
        if (str2 != null && !str2.isEmpty()) {
            sb.append(str2);
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    public static String r(Context context, Uri uri) {
        String string;
        try {
            String[] strArr = {"_data"};
            Cursor cursorQuery = context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, "_id=?", new String[]{DocumentsContract.getDocumentId(uri).split(":")[1]}, null);
            if (cursorQuery != null) {
                try {
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(strArr[0]);
                    if (cursorQuery.moveToFirst()) {
                        string = cursorQuery.getString(columnIndexOrThrow);
                    } else {
                        string = "";
                    }
                } catch (Throwable th) {
                    try {
                        cursorQuery.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } else {
                string = "";
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return string == null ? "" : string;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String s(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf < 0 || iLastIndexOf == str.length() - 1) {
            return null;
        }
        return str.substring(iLastIndexOf + 1);
    }

    public static long t(String str) {
        if (str == null || str.isEmpty()) {
            return 0L;
        }
        return new File(str).lastModified();
    }

    public static List u(String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null && !str.isEmpty()) {
            File file = new File(str);
            if (file.exists() && !file.isDirectory()) {
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream);
                    BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (!line.isEmpty()) {
                            arrayList.add(line);
                        }
                    }
                    bufferedReader.close();
                    inputStreamReader.close();
                    fileInputStream.close();
                } catch (IOException unused) {
                }
            }
        }
        return arrayList;
    }

    public static String v(String str) {
        int length;
        if (str == null || str.isEmpty()) {
            return null;
        }
        char c = File.separatorChar;
        int iLastIndexOf = str.lastIndexOf(c);
        if (iLastIndexOf < 0) {
            return str;
        }
        if (iLastIndexOf == str.length() - 1) {
            iLastIndexOf = Math.max(0, str.lastIndexOf(c, iLastIndexOf - 1));
            length = iLastIndexOf;
        } else {
            length = str.length();
        }
        return str.substring(iLastIndexOf + 1, length);
    }

    public static String w(Context context, String str) {
        File externalFilesDir = context.getExternalFilesDir(str);
        if (externalFilesDir == null) {
            externalFilesDir = new File(context.getFilesDir(), str);
        }
        if (externalFilesDir.exists() || externalFilesDir.mkdirs()) {
            return externalFilesDir.toString();
        }
        return null;
    }

    public static String x(Context context, String str, String str2) {
        File externalFilesDir = context.getExternalFilesDir(str);
        if (externalFilesDir == null) {
            externalFilesDir = new File(context.getFilesDir(), str);
        }
        if (externalFilesDir.exists() || externalFilesDir.mkdirs()) {
            return new File(externalFilesDir, str2).toString();
        }
        return null;
    }

    public static String y(Context context, String str) {
        return (str == null || str.isEmpty()) ? w(context, "filters") : x(context, "filters", str);
    }

    public static String z(Context context, String str) {
        if (!URLUtil.isContentUrl(str)) {
            return null;
        }
        Uri uri = Uri.parse(str);
        String strK = q01.k(context, uri);
        if (strK == null || strK.isEmpty()) {
            strK = UUID.randomUUID() + ".html";
        }
        String strA = A(context);
        if (strA == null) {
            return null;
        }
        return b(context, uri, new File(strA, strK));
    }
}
