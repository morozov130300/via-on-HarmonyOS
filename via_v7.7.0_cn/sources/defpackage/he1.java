package defpackage;

import android.webkit.CookieManager;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class he1 implements Runnable {
    public static final String s = "he1";
    public final Executor c;
    public boolean e;
    public FutureTask m;
    public URL n;
    public b o;
    public int p = 20000;
    public int q = 20000;
    public boolean r = false;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Runnable {
        public final /* synthetic */ HttpURLConnection c;

        public a(HttpURLConnection httpURLConnection) {
            this.c = httpURLConnection;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.disconnect();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        void a();

        void b(String str, boolean z);

        void c(HttpURLConnection httpURLConnection, int i, String str);

        void d(HttpURLConnection httpURLConnection);

        void e(IOException iOException);
    }

    public he1(String str, Executor executor) {
        this.n = new URL(str);
        this.c = executor;
    }

    public synchronized void a() {
        if (this.e) {
            return;
        }
        this.e = true;
        FutureTask futureTask = this.m;
        if (futureTask != null) {
            this.c.execute(futureTask);
        }
    }

    public final synchronized void b() {
        if (this.e) {
            throw new InterruptedIOException("Download cancelled");
        }
    }

    public void c(b bVar) {
        this.o = bVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        FutureTask futureTask;
        HttpURLConnection httpURLConnection;
        int responseCode;
        boolean z;
        boolean z2 = false;
        int i = 0;
        while (true) {
            boolean z3 = false;
            while (true) {
                i++;
                if (i >= 5) {
                    b bVar = this.o;
                    if (bVar != null) {
                        bVar.a();
                        return;
                    }
                    return;
                }
                try {
                    gz2.b(s, "request url: %s", this.n);
                    b();
                    httpURLConnection = (HttpURLConnection) this.n.openConnection();
                    futureTask = new FutureTask(new a(httpURLConnection), null);
                    try {
                        try {
                            httpURLConnection.setInstanceFollowRedirects(false);
                            httpURLConnection.setConnectTimeout(this.p);
                            httpURLConnection.setReadTimeout(this.q);
                            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                            try {
                                String cookie = CookieManager.getInstance().getCookie(this.n.toString());
                                if (cookie != null) {
                                    httpURLConnection.setRequestProperty("Cookie", cookie);
                                }
                                while (true) {
                                    try {
                                        futureTask.get();
                                    } catch (InterruptedException unused) {
                                        z = true;
                                    } catch (ExecutionException e) {
                                        gz2.c(s, "Could not disconnect", e.getCause());
                                    }
                                    if (z) {
                                        Thread.currentThread().interrupt();
                                    }
                                }
                            } catch (Exception unused2) {
                            }
                            if (z3) {
                                httpURLConnection.setRequestProperty("Range", "bytes=0-");
                            }
                            pn0.c(httpURLConnection);
                            b bVar2 = this.o;
                            if (bVar2 != null) {
                                bVar2.d(httpURLConnection);
                            }
                            synchronized (this) {
                                b();
                                this.m = futureTask;
                            }
                            b();
                            responseCode = httpURLConnection.getResponseCode();
                            b();
                            if (responseCode != 307 && responseCode != 308) {
                                switch (responseCode) {
                                    case 301:
                                    case 302:
                                    case 303:
                                        break;
                                    default:
                                        if (!z3) {
                                            if (this.r) {
                                                boolean z4 = httpURLConnection.getHeaderField("Content-Length") == null;
                                                if ("chunked".equals(httpURLConnection.getHeaderField("Transfer-Encoding")) && z4) {
                                                    synchronized (this) {
                                                        this.m = null;
                                                        break;
                                                    }
                                                    futureTask.run();
                                                    boolean z5 = false;
                                                    while (true) {
                                                        try {
                                                            futureTask.get();
                                                        } catch (InterruptedException unused3) {
                                                            z5 = true;
                                                        } catch (ExecutionException e2) {
                                                            gz2.c(s, "Could not disconnect", e2.getCause());
                                                        }
                                                        if (z5) {
                                                            Thread.currentThread().interrupt();
                                                        }
                                                        z3 = true;
                                                    }
                                                }
                                            }
                                        } else if (responseCode != 200 && responseCode != 206) {
                                            synchronized (this) {
                                                this.m = null;
                                                break;
                                            }
                                            futureTask.run();
                                            boolean z6 = false;
                                            while (true) {
                                                try {
                                                    futureTask.get();
                                                } catch (InterruptedException unused4) {
                                                    z6 = true;
                                                } catch (ExecutionException e3) {
                                                    gz2.c(s, "Could not disconnect", e3.getCause());
                                                }
                                                if (z6) {
                                                    Thread.currentThread().interrupt();
                                                }
                                                i = i;
                                            }
                                        }
                                        break;
                                }
                            }
                            URL url = new URL(this.n, httpURLConnection.getHeaderField("Location"));
                            this.n = url;
                            b bVar3 = this.o;
                            if (bVar3 != null) {
                                bVar3.b(url.toString(), responseCode == 301 || responseCode == 308);
                            }
                            synchronized (this) {
                                this.m = null;
                            }
                            futureTask.run();
                            z = false;
                        } catch (Throwable th) {
                            th = th;
                            synchronized (this) {
                                this.m = null;
                            }
                            if (futureTask != null) {
                                futureTask.run();
                                while (true) {
                                    try {
                                        futureTask.get();
                                    } catch (InterruptedException unused5) {
                                        z2 = true;
                                    } catch (ExecutionException e4) {
                                        gz2.c(s, "Could not disconnect", e4.getCause());
                                    }
                                    if (z2) {
                                        Thread.currentThread().interrupt();
                                    }
                                }
                            }
                            throw th;
                        }
                    } catch (IOException e5) {
                        e = e5;
                        gz2.c(s, e.getMessage(), e);
                        b bVar4 = this.o;
                        if (bVar4 != null) {
                            bVar4.e(e);
                        }
                        synchronized (this) {
                            this.m = null;
                        }
                        if (futureTask == null) {
                            return;
                        }
                        futureTask.run();
                        while (true) {
                            try {
                                futureTask.get();
                            } catch (InterruptedException unused6) {
                                z2 = true;
                            } catch (ExecutionException e6) {
                                gz2.c(s, "Could not disconnect", e6.getCause());
                            }
                            if (!z2) {
                                return;
                            }
                        }
                    }
                } catch (IOException e7) {
                    e = e7;
                    futureTask = null;
                } catch (Throwable th2) {
                    th = th2;
                    futureTask = null;
                }
            }
        }
        b bVar5 = this.o;
        if (bVar5 != null) {
            bVar5.c(httpURLConnection, responseCode, httpURLConnection.getResponseMessage());
        }
        synchronized (this) {
            this.m = null;
        }
        futureTask.run();
        while (true) {
            try {
                futureTask.get();
            } catch (InterruptedException unused7) {
                z2 = true;
            } catch (ExecutionException e8) {
                gz2.c(s, "Could not disconnect", e8.getCause());
            }
            if (!z2) {
                return;
            }
            Thread.currentThread().interrupt();
            return;
        }
    }
}
