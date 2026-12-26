package defpackage;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class kn1 implements ly1 {
    public static final String c;
    public final Context a;
    public final String[] b;

    static {
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.DIRECTORY_DOWNLOADS);
        char c2 = File.separatorChar;
        sb.append(c2);
        sb.append("mark.via");
        sb.append(c2);
        sb.append("offline");
        c = sb.toString();
    }

    public kn1(Context context) {
        this.a = context.getApplicationContext();
        int i = Build.VERSION.SDK_INT;
        String[] strArr = i >= 29 ? new String[1] : new String[2];
        this.b = strArr;
        strArr[0] = t11.C(context);
        if (i < 29) {
            strArr[1] = t11.q(Environment.DIRECTORY_DOWNLOADS, null);
        }
    }

    public static /* synthetic */ int c(jy1 jy1Var, jy1 jy1Var2) {
        if (jy1Var.b() == jy1Var2.b()) {
            return 0;
        }
        return jy1Var.b() > jy1Var2.b() ? -1 : 1;
    }

    @Override // defpackage.ly1
    public boolean a(jy1 jy1Var) {
        if (jy1Var == null || jy1Var.a() == null) {
            return false;
        }
        return q01.e(this.a, jy1Var.a());
    }

    @Override // defpackage.ly1
    public List b() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.b) {
            if (str.charAt(0) == File.separatorChar) {
                arrayList.addAll(f(str));
            } else {
                arrayList.addAll(e(str));
            }
        }
        Collections.sort(arrayList, new Comparator() { // from class: jn1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return kn1.c((jy1) obj, (jy1) obj2);
            }
        });
        return arrayList;
    }

    public final jy1 d(Uri uri, String str, String str2, long j, long j2) {
        boolean z;
        if (uri == null) {
            return null;
        }
        if (str == null || str.isEmpty()) {
            str = q01.k(this.a, uri);
        }
        if (str == null || str.isEmpty()) {
            str = "Untitled";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        String lowerCase = iLastIndexOf >= 0 ? str.substring(iLastIndexOf + 1).toLowerCase(Locale.ROOT) : null;
        if ("multipart/related".equals(str2) || "mht".equals(lowerCase)) {
            z = true;
        } else {
            if (!"application/pdf".equals(str2) && !"pdf".equals(lowerCase)) {
                return null;
            }
            z = false;
        }
        jy1 jy1Var = new jy1(uri);
        if (iLastIndexOf > 0) {
            str = str.substring(0, iLastIndexOf);
        }
        jy1Var.j(str);
        jy1Var.i(z ? "multipart/related" : "application/pdf");
        jy1Var.k(j2);
        jy1Var.h(j);
        return jy1Var;
    }

    public final List e(String str) {
        kn1 kn1Var = this;
        if (kn1Var.a == null || Build.VERSION.SDK_INT < 29) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Uri contentUri = MediaStore.Downloads.getContentUri("external");
        try {
            Cursor cursorQuery = kn1Var.a.getApplicationContext().getContentResolver().query(contentUri, new String[]{"_id", "_display_name", "date_added", "mime_type", "_size"}, "relative_path like ?", new String[]{str + "%"}, "date_added DESC");
            if (cursorQuery != null) {
                try {
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_id");
                    int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("_display_name");
                    int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("date_added");
                    int columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow("mime_type");
                    int columnIndexOrThrow5 = cursorQuery.getColumnIndexOrThrow("_size");
                    while (cursorQuery.moveToNext()) {
                        long j = cursorQuery.getLong(columnIndexOrThrow);
                        jy1 jy1VarD = kn1Var.d(ContentUris.withAppendedId(contentUri, j), cursorQuery.getString(columnIndexOrThrow2), cursorQuery.getString(columnIndexOrThrow4), cursorQuery.getLong(columnIndexOrThrow3) * 1000, cursorQuery.getLong(columnIndexOrThrow5));
                        if (jy1VarD != null) {
                            arrayList.add(jy1VarD);
                        }
                        kn1Var = this;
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
                return arrayList;
            }
            cursorQuery.close();
            return arrayList;
        } catch (Exception e) {
            he3.j(e);
            return arrayList;
        }
    }

    public final List f(String str) {
        File[] fileArrListFiles;
        ArrayList arrayList = new ArrayList();
        if (str != null && !str.isEmpty()) {
            if (str.charAt(0) == File.separatorChar) {
                File file = new File(str);
                if (file.canRead() && file.exists() && !file.isFile() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                    boolean zContains = str.contains("mark.via");
                    for (File file2 : fileArrListFiles) {
                        jy1 jy1VarD = d(Uri.fromFile(file2), file2.getName(), null, file2.lastModified(), file2.length());
                        if (jy1VarD != null && (zContains || "application/pdf".equals(jy1VarD.c()))) {
                            arrayList.add(jy1VarD);
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
