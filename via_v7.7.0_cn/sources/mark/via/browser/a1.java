package mark.via.browser;

import defpackage.qy1;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class a1 {
    public final Map a = new HashMap();
    public final Map b = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public final File a;
        public final long b;
        public final long c = System.currentTimeMillis();

        public a(File file) {
            this.a = file;
            this.b = file.length();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b {
        public String a;
        public String b;
        public int c;
        public boolean d;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface c {
        void a(File file);
    }

    public static File h(File file, String str, c cVar) throws IOException {
        if (!file.isDirectory() && !file.mkdirs() && !file.isDirectory()) {
            qy1.a("Cannot create image cache directory");
            return null;
        }
        File fileCreateTempFile = File.createTempFile("image-", ((str == null || str.isEmpty()) ? "" : ".".concat(str)).concat(".part"), file);
        File file2 = new File(file, fileCreateTempFile.getName().substring(0, fileCreateTempFile.getName().length() - 5));
        try {
            cVar.a(fileCreateTempFile);
            if (!fileCreateTempFile.isFile() || !fileCreateTempFile.canRead() || fileCreateTempFile.length() == 0) {
                throw new IOException("Empty or unreadable image");
            }
            if (!fileCreateTempFile.renameTo(file2)) {
                throw new IOException("Cannot publish image cache file");
            }
            if (fileCreateTempFile.exists()) {
                fileCreateTempFile.delete();
            }
            return file2;
        } catch (Throwable th) {
            if (fileCreateTempFile.exists()) {
                fileCreateTempFile.delete();
            }
            throw th;
        }
    }

    public void a(String str, File file) {
        this.b.put(str, new a(file));
    }

    public void b() {
        this.a.clear();
    }

    public int c(String str) {
        b bVar = (b) this.a.remove(str);
        if (bVar == null) {
            return 0;
        }
        return bVar.c;
    }

    public File d(String str) {
        a aVar = (a) this.b.get(str);
        if (aVar == null) {
            return null;
        }
        if (aVar.a.isFile() && aVar.a.canRead() && aVar.b > 0 && aVar.a.length() == aVar.b && System.currentTimeMillis() - aVar.c < 86400000) {
            return aVar.a;
        }
        this.b.remove(str);
        return null;
    }

    public int e(String str) {
        b bVar = (b) this.a.get(str);
        if (bVar == null) {
            return 0;
        }
        return bVar.c;
    }

    public b f(String str, int i) {
        b bVar = (b) this.a.get(str);
        if (bVar != null) {
            bVar.c |= i;
            return null;
        }
        b bVar2 = new b();
        bVar2.c = i;
        this.a.put(str, bVar2);
        return bVar2;
    }

    public b g(String str) {
        b bVar = (b) this.a.get(str);
        if (bVar == null || bVar.d) {
            return null;
        }
        bVar.d = true;
        return bVar;
    }
}
