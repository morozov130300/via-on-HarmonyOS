package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class qj0 {
    public static void a(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(context.getCacheDir());
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            arrayList.add(externalCacheDir);
        }
        File codeCacheDir = context.getCodeCacheDir();
        if (codeCacheDir != null) {
            arrayList.add(codeCacheDir);
        }
        arrayList.add(new File(context.getFilesDir(), "chunks"));
        File externalFilesDir = context.getExternalFilesDir("chunks");
        if (externalFilesDir != null) {
            arrayList.add(externalFilesDir);
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            File file = (File) obj;
            if (file != null && file.exists()) {
                c(file);
            }
        }
    }

    public static void b(Context context, r82 r82Var) {
        File[] fileArrListFiles;
        boolean z;
        int iIndexOf;
        int iIndexOf2;
        int iIndexOf3;
        he3.a("clear unused content files", new Object[0]);
        File file = new File(t11.k(context));
        if (!file.exists() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
            return;
        }
        HashSet hashSet = new HashSet();
        String strO = r82Var.o();
        if (sj3.a.m(strO)) {
            Uri uri = Uri.parse(strO);
            if (uri.getPath() != null) {
                hashSet.add(uri.getLastPathSegment());
            }
        }
        String strD = r82Var.d();
        if (strD == null || strD.isEmpty()) {
            z = false;
        } else {
            hashSet.add(new File(strD).getName());
            z = true;
        }
        String strW = r82Var.W();
        if (strW != null && !strW.isEmpty() && (iIndexOf = strW.indexOf("<img")) >= 0 && (iIndexOf2 = strW.indexOf(" src=\"", iIndexOf)) > 0 && (iIndexOf3 = strW.indexOf("\"", iIndexOf2 + 6)) > iIndexOf2) {
            Uri uri2 = Uri.parse(strW.substring(iIndexOf2, iIndexOf3));
            if (uri2.getPath() != null) {
                hashSet.add(uri2.getLastPathSegment());
            }
        }
        for (File file2 : fileArrListFiles) {
            if (file2 != null && !hashSet.contains(file2.getName()) && (!z || !file2.getName().startsWith("background-"))) {
                c(file2);
            }
        }
    }

    public static boolean c(File file) {
        int i;
        String[] list;
        if (file == null || !file.exists()) {
            return true;
        }
        if (!file.isDirectory() || (list = file.list()) == null || list.length <= 0) {
            i = 0;
        } else {
            i = 0;
            for (String str : list) {
                if (!c(new File(file, str))) {
                    i++;
                }
            }
        }
        return i == 0 && file.delete();
    }
}
