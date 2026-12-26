package defpackage;

import android.graphics.Typeface;
import android.util.LruCache;
import android.webkit.WebResourceResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class f41 {
    public final String a;
    public final LruCache b = new LruCache(4);

    public f41(String str) {
        this.a = (str == null || str.isEmpty()) ? null : str;
    }

    public static /* synthetic */ boolean a(File file, String str) {
        return str.endsWith(".ttf") || str.endsWith(".otf") || str.endsWith(".woff") || str.endsWith(".woff2");
    }

    public c41 c(String str) {
        if (this.a == null || str == null || str.isEmpty()) {
            return null;
        }
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        if (!this.a.equals(file.getParent()) && !t11.a(file, new File(this.a))) {
            return null;
        }
        this.b.remove(file.getName());
        return new c41(new File(this.a, file.getName()).getAbsolutePath());
    }

    public boolean d(String str) {
        File fileI = i(str);
        if (fileI == null || !fileI.isFile() || !fileI.delete()) {
            return false;
        }
        this.b.remove(str);
        return true;
    }

    public WebResourceResponse e(String str) {
        File fileI = i(str);
        if (fileI != null && fileI.isFile()) {
            try {
                FileInputStream fileInputStream = new FileInputStream(fileI);
                String strC = et1.c(t11.s(str), "font/ttf");
                WebResourceResponse webResourceResponse = new WebResourceResponse(strC, "UTF-8", fileInputStream);
                HashMap map = new HashMap();
                map.put("Cache-Control", "immutable");
                map.put("Access-Control-Allow-Origin", "*");
                map.put("Content-Type", strC);
                webResourceResponse.setResponseHeaders(map);
                return webResourceResponse;
            } catch (Exception e) {
                he3.b(e);
            }
        }
        return null;
    }

    public Typeface f(String str) {
        if (this.a == null || str == null || str.isEmpty()) {
            return Typeface.DEFAULT;
        }
        Typeface typefaceCreateFromFile = (Typeface) this.b.get(str);
        if (typefaceCreateFromFile == null) {
            File file = new File(this.a, str);
            if (!file.exists()) {
                return null;
            }
            try {
                typefaceCreateFromFile = Typeface.createFromFile(file);
            } catch (Exception e) {
                he3.b(e);
            }
            if (typefaceCreateFromFile == null) {
                typefaceCreateFromFile = Typeface.DEFAULT;
            }
            this.b.put(str, typefaceCreateFromFile);
        }
        return typefaceCreateFromFile;
    }

    public List g() {
        File[] fileArrListFiles;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new c41(""));
        if (this.a != null && (fileArrListFiles = new File(this.a).listFiles(new FilenameFilter() { // from class: d41
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return f41.a(file, str);
            }
        })) != null && fileArrListFiles.length != 0) {
            Arrays.sort(fileArrListFiles, new Comparator() { // from class: e41
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ((File) obj).getName().compareToIgnoreCase(((File) obj2).getName());
                }
            });
            for (File file : fileArrListFiles) {
                arrayList.add(new c41(file.getAbsolutePath()));
            }
        }
        return arrayList;
    }

    public c41 h(String str, String str2) {
        File fileI = i(str);
        if (fileI != null && str2 != null && !str2.isEmpty() && !str.equals(str2) && fileI.isFile()) {
            String str3 = this.a;
            File file = new File(str3, t11.J(str3, t11.n(str2)));
            if (fileI.renameTo(file)) {
                return new c41(file.getAbsolutePath());
            }
        }
        return null;
    }

    public File i(String str) {
        if (this.a == null || str == null || str.isEmpty()) {
            return null;
        }
        return new File(this.a, str);
    }
}
