package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.content.UriPermission;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class q01 {
    public static boolean a(Context context, Uri uri) {
        if (uri != null && uri.getPath() != null && !uri.getPath().isEmpty()) {
            if (q(uri)) {
                try {
                    return new File(uri.getPath()).canWrite();
                } catch (Exception e) {
                    e.printStackTrace();
                    return false;
                }
            }
            for (UriPermission uriPermission : context.getContentResolver().getPersistedUriPermissions()) {
                if (uri.equals(uriPermission.getUri()) && uriPermission.isWritePermission()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean b(Context context, Uri uri, Uri uri2) throws Throwable {
        OutputStream outputStream;
        boolean z = false;
        if (uri == null || uri2 == null || uri.getPath() == null || uri.getPath().isEmpty() || uri2.getPath() == null || uri2.getPath().isEmpty()) {
            he3.i("Can not rename null file or rename to null file", new Object[0]);
            return false;
        }
        if (uri.equals(uri2)) {
            he3.i("Can not rename file with itself", new Object[0]);
            return false;
        }
        InputStream inputStream = null;
        outputStreamL = null;
        OutputStream outputStreamL = null;
        inputStream = null;
        try {
            InputStream inputStreamI = i(context, uri);
            try {
                outputStreamL = l(context, uri2);
                if (inputStreamI != null && outputStreamL != null) {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i = inputStreamI.read(bArr);
                        if (i <= 0) {
                            break;
                        }
                        outputStreamL.write(bArr, 0, i);
                        outputStreamL.flush();
                    }
                    z = true;
                }
                df1.a(inputStreamI);
                df1.a(outputStreamL);
                return z;
            } catch (Exception e) {
                e = e;
                OutputStream outputStream2 = outputStreamL;
                inputStream = inputStreamI;
                outputStream = outputStream2;
                try {
                    he3.j(e);
                    df1.a(inputStream);
                    df1.a(outputStream);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    df1.a(inputStream);
                    df1.a(outputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                OutputStream outputStream3 = outputStreamL;
                inputStream = inputStreamI;
                outputStream = outputStream3;
                df1.a(inputStream);
                df1.a(outputStream);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            outputStream = null;
        } catch (Throwable th3) {
            th = th3;
            outputStream = null;
        }
    }

    public static Uri c(Context context, String str, String str2, String str3) {
        gk0 gk0VarA;
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
            he3.i("Can not create a file with null or empty path", new Object[0]);
            return null;
        }
        if (str3 == null || str3.isEmpty()) {
            str3 = "application/octet-stream";
        }
        if (str.startsWith("content://")) {
            gk0 gk0VarD = gk0.d(context, Uri.parse(str));
            if (gk0VarD != null && (gk0VarA = gk0VarD.a(str3, u(context, gk0VarD.f(), str2))) != null) {
                return gk0VarA.f();
            }
            he3.i("Can not create a file with path: %s", str);
            return null;
        }
        char cCharAt = str.charAt(0);
        char c = File.separatorChar;
        boolean z = cCharAt == c;
        int i = Build.VERSION.SDK_INT;
        if (i < 29 || z) {
            if (!z) {
                str = Environment.getExternalStorageDirectory().getAbsolutePath() + c + str;
            }
            File file = new File(str, t11.J(str, str2));
            return i >= 24 ? FileProvider.f(context, "mark.via.provider", file) : Uri.fromFile(file);
        }
        Uri contentUri = MediaStore.Downloads.getContentUri("external");
        String strT = t(context, contentUri, str2, str);
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", strT);
        contentValues.put("mime_type", str3);
        contentValues.put("relative_path", str);
        try {
            return context.getApplicationContext().getContentResolver().insert(contentUri, contentValues);
        } catch (Exception e) {
            he3.b(e);
            return null;
        }
    }

    public static boolean d(Context context, Uri uri) {
        OutputStream outputStreamL;
        if (uri != null && uri.getPath() != null) {
            if (!q(uri)) {
                if (!n(uri) || (outputStreamL = l(context, uri)) == null) {
                    return false;
                }
                df1.a(outputStreamL);
                return true;
            }
            File file = new File(uri.getPath());
            if (file.exists()) {
                return true;
            }
            try {
                return file.createNewFile();
            } catch (Exception e) {
                he3.j(e);
                return false;
            }
        }
        return false;
    }

    public static boolean e(Context context, Uri uri) {
        boolean z;
        boolean z2 = false;
        if (context == null || uri == null) {
            return false;
        }
        if (q(uri)) {
            return uri.getPath() != null && new File(uri.getPath()).delete();
        }
        try {
            z = context.getApplicationContext().getContentResolver().delete(uri, null, null) > 0;
        } catch (Exception e) {
            he3.b(e);
        }
        if (z) {
            return z;
        }
        gk0 gk0VarC = gk0.c(context, uri);
        if (gk0VarC != null && gk0VarC.b()) {
            z2 = true;
        }
        return z2;
    }

    public static String f(Set set, String str, String str2, String str3) {
        int i = 1;
        while (set.contains(str3)) {
            str3 = str + " (" + i + ")." + str2;
            i++;
        }
        return str3;
    }

    public static Set g(Context context, Uri uri, String str, String str2) {
        HashSet hashSet = new HashSet();
        String strReplace = str.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_");
        if (!str2.endsWith("/")) {
            str2 = str2.concat("/");
        }
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name"}, "relative_path = ? AND _display_name LIKE ? ESCAPE '\\'", new String[]{str2, strReplace + "%"}, null);
            if (cursorQuery != null) {
                try {
                    int columnIndex = cursorQuery.getColumnIndex("_display_name");
                    if (columnIndex >= 0) {
                        while (cursorQuery.moveToNext()) {
                            String string = cursorQuery.getString(columnIndex);
                            if (string != null) {
                                hashSet.add(string);
                            }
                        }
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
            } else if (cursorQuery == null) {
                return hashSet;
            }
            cursorQuery.close();
            return hashSet;
        } catch (Exception e) {
            he3.b(e);
            return hashSet;
        }
    }

    public static Set h(Context context, Uri uri, String str) {
        HashSet hashSet = new HashSet();
        try {
            Cursor cursorQuery = context.getContentResolver().query(DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri)), new String[]{"_display_name"}, null, null, null);
            if (cursorQuery != null) {
                try {
                    int columnIndex = cursorQuery.getColumnIndex("_display_name");
                    if (columnIndex >= 0) {
                        while (cursorQuery.moveToNext()) {
                            String string = cursorQuery.getString(columnIndex);
                            if (string != null && string.startsWith(str)) {
                                hashSet.add(string);
                            }
                        }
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
            } else if (cursorQuery == null) {
                return hashSet;
            }
            cursorQuery.close();
            return hashSet;
        } catch (Exception e) {
            he3.b(e);
            return hashSet;
        }
    }

    public static InputStream i(Context context, Uri uri) {
        if (uri == null) {
            he3.i("Can not get output stream from null", new Object[0]);
            return null;
        }
        if (q(uri)) {
            try {
                return new FileInputStream(uri.getPath());
            } catch (Exception e) {
                he3.j(e);
                return null;
            }
        }
        try {
            return context.getApplicationContext().getContentResolver().openInputStream(uri);
        } catch (Exception e2) {
            he3.j(e2);
            return null;
        }
    }

    public static long j(Context context, Uri uri) {
        long j = -1;
        if (uri == null) {
            return -1L;
        }
        if (q(uri)) {
            if (uri.getPath() == null) {
                return 0L;
            }
            return new File(uri.getPath()).length();
        }
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_size"}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        j = cursorQuery.getLong(0);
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
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return j;
        } catch (Exception e) {
            he3.j(e);
            return j;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x004c  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    public static String k(Context context, Uri uri) {
        Uri uri2;
        String string = null;
        if (uri == null) {
            return null;
        }
        if (q(uri)) {
            return uri.getLastPathSegment();
        }
        try {
            uri2 = uri;
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri2, new String[]{"_display_name"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            string = cursorQuery.getString(0);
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
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception e) {
                e = e;
                he3.j(e);
                if (string == null) {
                    return uri2.getLastPathSegment();
                }
                return string;
            }
        } catch (Exception e2) {
            e = e2;
            uri2 = uri;
        }
        if (string == null) {
            return uri2.getLastPathSegment();
        }
        return string;
    }

    public static OutputStream l(Context context, Uri uri) {
        if (uri == null) {
            he3.i("Can not get output stream from null", new Object[0]);
            return null;
        }
        if (q(uri)) {
            try {
                return new FileOutputStream(uri.getPath());
            } catch (Exception e) {
                he3.j(e);
                return null;
            }
        }
        try {
            return context.getApplicationContext().getContentResolver().openOutputStream(uri);
        } catch (Exception e2) {
            he3.j(e2);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x005a  */
    public static String m(Context context, Uri uri) {
        Uri uri2;
        gk0 gk0VarC;
        String string = null;
        if (uri == null) {
            return null;
        }
        if (q(uri)) {
            return uri.getPath();
        }
        try {
            uri2 = uri;
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri2, new String[]{"_data"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            string = cursorQuery.getString(0);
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
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception unused) {
                if (string == null) {
                }
                gk0VarC = gk0.c(context, uri2);
                if (gk0VarC != null) {
                    gk0VarC = gk0.d(context, uri2);
                } else {
                    gk0VarC = gk0.d(context, uri2);
                }
                if (gk0VarC != null) {
                }
            }
        } catch (Exception unused2) {
            uri2 = uri;
        }
        if (string == null && !string.isEmpty()) {
            return string;
        }
        gk0VarC = gk0.c(context, uri2);
        if (gk0VarC != null || gk0VarC.e() == null) {
            gk0VarC = gk0.d(context, uri2);
        }
        return (gk0VarC != null || gk0VarC.e() == null) ? uri2.toString() : gk0VarC.e();
    }

    public static boolean n(Uri uri) {
        return uri != null && "content".equalsIgnoreCase(uri.getScheme());
    }

    public static boolean o(String str) {
        return str != null && str.startsWith("content://");
    }

    public static boolean p(Context context, Uri uri) {
        if (uri != null && context != null) {
            if (q(uri)) {
                return uri.getPath() != null && new File(uri.getPath()).exists();
            }
            try {
                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static boolean q(Uri uri) {
        return uri != null && "file".equalsIgnoreCase(uri.getScheme());
    }

    public static boolean r(Context context, Uri uri, Uri uri2) throws Throwable {
        OutputStream outputStream;
        boolean z = false;
        if (uri == null || uri2 == null || uri.getPath() == null || uri.getPath().isEmpty() || uri2.getPath() == null || uri2.getPath().isEmpty()) {
            he3.i("Can not rename null file or rename to null file", new Object[0]);
            return false;
        }
        if (uri.equals(uri2)) {
            he3.i("Can not rename file with itself", new Object[0]);
            return false;
        }
        if (q(uri) && q(uri2)) {
            return new File(uri.getPath()).renameTo(new File(uri2.getPath()));
        }
        InputStream inputStream = null;
        outputStreamL = null;
        OutputStream outputStreamL = null;
        inputStream = null;
        try {
            InputStream inputStreamI = i(context, uri);
            try {
                outputStreamL = l(context, uri2);
                if (inputStreamI != null && outputStreamL != null) {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i = inputStreamI.read(bArr);
                        if (i <= 0) {
                            break;
                        }
                        outputStreamL.write(bArr, 0, i);
                        outputStreamL.flush();
                    }
                    z = true;
                }
                df1.a(inputStreamI);
                df1.a(outputStreamL);
            } catch (Exception e) {
                e = e;
                outputStream = outputStreamL;
                inputStream = inputStreamI;
                try {
                    he3.j(e);
                    df1.a(inputStream);
                    df1.a(outputStream);
                } catch (Throwable th) {
                    th = th;
                    df1.a(inputStream);
                    df1.a(outputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                outputStream = outputStreamL;
                inputStream = inputStreamI;
                df1.a(inputStream);
                df1.a(outputStream);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            outputStream = null;
        } catch (Throwable th3) {
            th = th3;
            outputStream = null;
        }
        if (!z) {
            uri = uri2;
        }
        e(context, uri);
        return z;
    }

    public static boolean s(Context context, Uri uri, String str) {
        if (uri == null || uri.getPath() == null || uri.getPath().isEmpty() || str == null || str.isEmpty()) {
            he3.i("Can not rename null file or rename to null", new Object[0]);
            return false;
        }
        if (q(uri)) {
            return new File(uri.getPath()).renameTo(new File(new File(uri.getPath()).getParentFile(), str));
        }
        gk0 gk0VarC = gk0.c(context, uri);
        if (gk0VarC != null) {
            try {
                if (gk0VarC.g(str)) {
                    return true;
                }
            } catch (Exception e) {
                he3.b(e);
            }
        }
        return false;
    }

    public static String t(Context context, Uri uri, String str, String str2) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf > 0 && iLastIndexOf < str.length() - 1) {
            String strSubstring = str.substring(iLastIndexOf + 1);
            if (!sj3.a.k(strSubstring)) {
                String strSubstring2 = str.substring(0, iLastIndexOf);
                return f(g(context, uri, strSubstring2, str2), strSubstring2, strSubstring, str);
            }
        }
        return str;
    }

    public static String u(Context context, Uri uri, String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf > 0 && iLastIndexOf < str.length() - 1) {
            String strSubstring = str.substring(iLastIndexOf + 1);
            if (!sj3.a.k(strSubstring)) {
                String strSubstring2 = str.substring(0, iLastIndexOf);
                return f(h(context, uri, strSubstring2), strSubstring2, strSubstring, str);
            }
        }
        return str;
    }
}
