package defpackage;

import downloader.DownloaderException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class yk0 {
    public final int a;
    public final Throwable b;

    public yk0(int i, Throwable th) {
        this.a = i;
        this.b = th;
    }

    public static String b(int i) {
        if (i == 1) {
            return "User Cancel";
        }
        if (i == 2) {
            return "Unsupported Protocol";
        }
        if (i == 11) {
            return "Can Not Create File";
        }
        if (i == 12) {
            return "Can Not Write File";
        }
        if (i == 40) {
            return "Decode Error";
        }
        switch (i) {
            case 20:
                return "Http Data Error";
            case 21:
                return "Http Bad Request";
            case 22:
                return "Certificate Error";
            case 23:
                return "Network Timeout";
            case 24:
                return "Non Resumable";
            case 25:
                return "Too Many Redirects";
            default:
                switch (i) {
                    case 30:
                        return "Task Submit Failed";
                    case 31:
                        return "Chunk Verify Failed";
                    case 32:
                        return "No Network Connection";
                    default:
                        return null;
                }
        }
    }

    public static yk0 f(int i) {
        return g(i, null, null);
    }

    public static yk0 g(int i, String str, Throwable th) {
        if (str == null) {
            str = b(i);
        }
        return new yk0(i, new DownloaderException(str, th));
    }

    public static yk0 h(int i, Throwable th) {
        return g(i, null, th);
    }

    public static yk0 i(int i, String str) {
        return g(i, "HTTP Error: " + i + " " + str, null);
    }

    public int a() {
        return this.a;
    }

    public String c() {
        Throwable th = this.b;
        if (th == null || th.getMessage() == null) {
            return null;
        }
        return this.b.getMessage();
    }

    public Throwable d() {
        return this.b;
    }

    public boolean e() {
        int i = this.a;
        return i == 503 || i == 500 || i == 20 || i == 23 || i == 31;
    }

    public String toString() {
        return "DownloadError{code=" + this.a + ", throwable=" + this.b + '}';
    }
}
