package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.webkit.WebView;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class zp3 {
    public static final ThreadPoolExecutor A;
    public static final Semaphore y = new Semaphore(8);
    public static final Semaphore z = new Semaphore(1, true);
    public JSONObject a;
    public String b;
    public JSONObject c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public boolean n;
    public int o;
    public JSONObject p;
    public String q;
    public String r;
    public String s;
    public boolean t;
    public boolean u;
    public String v;
    public final WeakReference w;
    public final jb3.a x;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(8, 8, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(64));
        A = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public zp3(WebView webView, String str, jb3.a aVar) {
        this.w = new WeakReference(webView);
        this.x = aVar;
        this.u = false;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.d = jSONObject.optString("method", "GET").toUpperCase(Locale.ROOT);
            this.q = jSONObject.getString("url");
            this.u = true;
            this.a = jSONObject.optJSONObject("context");
            this.b = jSONObject.optString("data");
            this.c = jSONObject.optJSONObject("headers");
            this.e = jSONObject.optString("responseType");
            this.f = jSONObject.optString("onerror");
            this.g = jSONObject.optString("onload");
            this.h = jSONObject.optString("onloadstart");
            this.i = jSONObject.optString("onprogress");
            this.j = jSONObject.optString("onreadystatechange");
            this.k = jSONObject.optString("ontimeout");
            this.l = jSONObject.optString("overrideMimeType");
            this.n = jSONObject.optBoolean("synchronous");
            this.o = jSONObject.optInt("timeout");
            this.p = jSONObject.optJSONObject("upload");
            this.r = jSONObject.optString("user");
            this.m = jSONObject.optString("password");
            this.s = jSONObject.optString("cookie");
            this.t = jSONObject.optBoolean("anonymous", false);
            this.v = webView == null ? null : tk3.a(webView.getContext());
        } catch (JSONException unused) {
            he3.a("Invalid GM XHR request JSON", new Object[0]);
        }
    }

    public static /* synthetic */ void a(zp3 zp3Var, String str, boolean z2) {
        zp3Var.getClass();
        try {
            WebView webView = (WebView) zp3Var.w.get();
            if (webView != null) {
                jb3.a aVar = zp3Var.x;
                if (aVar != null) {
                    aVar.a(str);
                } else {
                    webView.evaluateJavascript(str, null);
                }
            }
        } finally {
            if (z2) {
                z.release();
            }
        }
    }

    public static /* synthetic */ void b(zp3 zp3Var) {
        zp3Var.getClass();
        y.acquireUninterruptibly();
        zp3Var.f();
    }

    public static List p(InputStream inputStream) throws IOException {
        int i;
        byte[] bArr = new byte[24576];
        ArrayList arrayList = new ArrayList();
        loop0: while (true) {
            i = 0;
            do {
                int i2 = inputStream.read(bArr, i, 24576 - i);
                if (i2 == -1) {
                    break loop0;
                }
                i += i2;
            } while (i != 24576);
            arrayList.add(Base64.encodeToString(bArr, 2));
        }
        if (i > 0) {
            arrayList.add(Base64.encodeToString(bArr, 0, i, 2));
        }
        return arrayList;
    }

    public static String q(InputStream inputStream, HttpURLConnection httpURLConnection) throws IOException {
        String upperCase;
        int iIndexOf;
        String contentEncoding = httpURLConnection.getContentEncoding();
        String contentType = httpURLConnection.getContentType();
        if (contentEncoding == null && contentType != null && (iIndexOf = (upperCase = contentType.toUpperCase(Locale.ROOT)).indexOf("CHARSET=")) >= 0) {
            int i = iIndexOf + 8;
            int iIndexOf2 = upperCase.indexOf(59, i);
            if (iIndexOf2 < 0) {
                iIndexOf2 = upperCase.length();
            }
            if (iIndexOf2 > i) {
                contentEncoding = upperCase.substring(i, iIndexOf2);
            }
        }
        th3 th3Var = new th3(inputStream, contentEncoding);
        char[] cArr = new char[4096];
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i2 = th3Var.read(cArr);
            if (i2 == -1) {
                return sb.toString();
            }
            sb.append(cArr, 0, i2);
        }
    }

    public aq3 d() {
        if (!this.u) {
            return null;
        }
        if (!this.n || this.x != null) {
            try {
                A.execute(new Runnable() { // from class: xp3
                    @Override // java.lang.Runnable
                    public final void run() {
                        zp3.b(this.c);
                    }
                });
                return new aq3(this.a);
            } catch (RejectedExecutionException unused) {
                he3.a("GM XHR queue is full", new Object[0]);
            }
        } else if (y.tryAcquire()) {
            return f();
        }
        aq3 aq3Var = new aq3(this.a);
        aq3Var.i(4);
        g(aq3Var);
        return aq3Var;
    }

    public final void e(String str, aq3 aq3Var, boolean z2) {
        if ((str == null || str.isEmpty()) && (!z2 || this.j.isEmpty())) {
            return;
        }
        String[] strArr = z2 ? new String[]{this.j, str} : new String[]{str};
        if (aq3Var != null) {
            aq3Var.g(this.i.equals(str));
        }
        final boolean z3 = aq3Var != null && aq3Var.c();
        if (z3) {
            z.acquireUninterruptibly();
        }
        try {
            final String strL = aq3Var == null ? dl3.a.l(strArr, null) : aq3Var.b(strArr);
            if (strL != null && !strL.isEmpty()) {
                boolean zPost = new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: yp3
                    @Override // java.lang.Runnable
                    public final void run() {
                        zp3.a(this.c, strL, z3);
                    }
                });
                if (!z3 || zPost) {
                    return;
                }
            } else if (!z3) {
                return;
            }
            z.release();
        } catch (Throwable th) {
            if (z3) {
                z.release();
            }
            throw th;
        }
    }

    public final aq3 f() {
        try {
            return r();
        } finally {
            y.release();
        }
    }

    public final void g(aq3 aq3Var) {
        e(this.f, aq3Var, true);
    }

    public final void h(aq3 aq3Var) {
        e(this.g, aq3Var, true);
    }

    public final void i(aq3 aq3Var) {
        e(this.h, aq3Var, true);
    }

    public final void j(aq3 aq3Var) {
        e(this.i, aq3Var, false);
    }

    public final void k(aq3 aq3Var) {
        e(this.j, aq3Var, false);
    }

    public final void l(aq3 aq3Var) {
        e(this.k, null, false);
    }

    public final void m(aq3 aq3Var) {
        JSONObject jSONObject = this.p;
        e((jSONObject == null || jSONObject.length() == 0) ? null : this.p.optString("onprogress"), aq3Var, false);
    }

    public byte[] n() {
        String str = this.b;
        if (str != null && !str.isEmpty()) {
            try {
                return this.b.getBytes("UTF-8");
            } catch (UnsupportedEncodingException unused) {
                he3.a("Unsupported GM XHR request encoding", new Object[0]);
            }
        }
        return null;
    }

    public Map o() {
        if (this.c == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = this.c.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                map.put(next, this.c.getString(next));
            } catch (JSONException unused) {
                return null;
            }
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:173:0x035e A[Catch: all -> 0x036e, TryCatch #9 {all -> 0x036e, blocks: (B:171:0x035a, B:173:0x035e, B:175:0x0362, B:178:0x036b, B:179:0x036d, B:182:0x0370, B:184:0x0383, B:191:0x039c), top: B:205:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:184:0x0383 A[Catch: all -> 0x036e, TRY_LEAVE, TryCatch #9 {all -> 0x036e, blocks: (B:171:0x035a, B:173:0x035e, B:175:0x0362, B:178:0x036b, B:179:0x036d, B:182:0x0370, B:184:0x0383, B:191:0x039c), top: B:205:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x038b A[PHI: r7
  0x038b: PHI (r7v6 java.net.HttpURLConnection) = (r7v5 java.net.HttpURLConnection), (r7v7 java.net.HttpURLConnection) binds: [B:192:0x03a6, B:185:0x0389] A[DONT_GENERATE, DONT_INLINE]] */
    public final aq3 r() throws Throwable {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        aq3 aq3Var;
        HttpURLConnection httpURLConnection3;
        boolean z2;
        String str;
        String str2;
        String headerField;
        String str3;
        String str4;
        aq3 aq3Var2 = new aq3(this.a);
        try {
            URL url = new URL(this.q);
            byte[] bArrN = n();
            try {
                try {
                    aq3Var2.i(1);
                    httpURLConnection3 = (HttpURLConnection) url.openConnection();
                    try {
                        try {
                            try {
                                try {
                                    httpURLConnection3.setRequestMethod(this.d);
                                    i(aq3Var2);
                                    if (this.b != null && bArrN != null) {
                                        httpURLConnection3.setDoOutput(true);
                                        httpURLConnection3.setDoInput(true);
                                        httpURLConnection3.setRequestProperty("Content-Length", String.valueOf(bArrN.length));
                                        httpURLConnection3.setRequestProperty("Content-Type", this.b.indexOf(61) > 0 ? "application/x-www-form-urlencoded;charset=UTF-8" : "text/plain;charset=UTF-8");
                                    }
                                    String str5 = this.r;
                                    if (str5 != null && !str5.isEmpty() && (str4 = this.m) != null && !str4.isEmpty()) {
                                        StringBuilder sb = new StringBuilder("Basic ");
                                        sb.append(Base64.encodeToString((this.r + ":" + this.m).getBytes("UTF-8"), 2));
                                        httpURLConnection3.setRequestProperty("Authorization", sb.toString());
                                    }
                                    Map mapO = o();
                                    if (mapO != null) {
                                        str = null;
                                        str2 = null;
                                        for (Map.Entry entry : mapO.entrySet()) {
                                            aq3Var = null;
                                            try {
                                                if ("cookie".equalsIgnoreCase((String) entry.getKey())) {
                                                    str2 = (String) entry.getValue();
                                                } else if ("user-agent".equalsIgnoreCase((String) entry.getKey())) {
                                                    str = (String) entry.getValue();
                                                } else {
                                                    httpURLConnection3.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                                                }
                                            } catch (UnsupportedEncodingException unused) {
                                                he3.a("Unable to get UTF-8 bytes for HTTP Basic Auth username/password", new Object[0]);
                                                if (httpURLConnection3 != null) {
                                                    httpURLConnection3.disconnect();
                                                }
                                                return aq3Var;
                                            }
                                        }
                                    } else {
                                        str = null;
                                        str2 = null;
                                    }
                                    if (str != null || ((str3 = this.v) != null && !str3.isEmpty())) {
                                        if (str == null) {
                                            str = this.v;
                                        }
                                        httpURLConnection3.setRequestProperty("User-Agent", str);
                                    }
                                    if (!this.t) {
                                        StringBuilder sb2 = new StringBuilder();
                                        if (str2 != null && !str2.isEmpty()) {
                                            if (sb2.length() > 0) {
                                                sb2.append(';');
                                            }
                                            sb2.append(str2);
                                        }
                                        String str6 = this.s;
                                        if (str6 != null && !str6.isEmpty()) {
                                            if (sb2.length() > 0) {
                                                sb2.append(';');
                                            }
                                            sb2.append(this.s);
                                        }
                                        if (sb2.length() > 0) {
                                            httpURLConnection3.setRequestProperty("Cookie", sb2.toString());
                                        }
                                    }
                                    if (!this.l.isEmpty()) {
                                        httpURLConnection3.setRequestProperty("Content-Type", this.l);
                                    }
                                    httpURLConnection3.setConnectTimeout(this.o);
                                    httpURLConnection3.setReadTimeout(this.o);
                                    httpURLConnection3.connect();
                                    if (bArrN != null) {
                                        try {
                                            OutputStream outputStream = httpURLConnection3.getOutputStream();
                                            outputStream.write(bArrN);
                                            outputStream.flush();
                                            outputStream.close();
                                            aq3Var2.e(true);
                                            aq3Var2.p(bArrN.length);
                                            aq3Var2.f(bArrN.length);
                                            aq3Var2.h(true);
                                            m(aq3Var2);
                                            aq3Var2.h(false);
                                        } catch (IOException | RuntimeException e) {
                                            e = e;
                                            httpURLConnection2 = httpURLConnection3;
                                            z2 = true;
                                            if (e instanceof RuntimeException) {
                                                throw ((RuntimeException) e);
                                            }
                                            he3.a("GM XHR transport failed (%s)", e.getClass().getSimpleName());
                                            if (!z2) {
                                                aq3Var2.i(4);
                                                g(aq3Var2);
                                            }
                                            if (httpURLConnection2 != null) {
                                                httpURLConnection2.disconnect();
                                            }
                                        }
                                    }
                                    int responseCode = httpURLConnection3.getResponseCode();
                                    aq3Var2.n(responseCode);
                                    aq3Var2.o(httpURLConnection3.getResponseMessage());
                                    aq3Var2.d(httpURLConnection3.getURL().toString());
                                    aq3Var2.i(2);
                                    k(aq3Var2);
                                    if (responseCode >= 200 && responseCode < 300) {
                                        StringBuilder sb3 = new StringBuilder();
                                        for (Map.Entry<String, List<String>> entry2 : httpURLConnection3.getHeaderFields().entrySet()) {
                                            if (entry2.getKey() != null && !entry2.getKey().isEmpty()) {
                                                sb3.append(entry2.getKey().toLowerCase(Locale.ROOT));
                                                sb3.append(": ");
                                                if (entry2.getValue() != null && !entry2.getValue().isEmpty()) {
                                                    if (entry2.getValue().size() == 1) {
                                                        sb3.append(entry2.getValue().get(0));
                                                    } else {
                                                        int size = entry2.getValue().size();
                                                        for (int i = 0; i < size; i++) {
                                                            sb3.append(entry2.getValue().get(i));
                                                            if (i != size - 1) {
                                                                sb3.append("; ");
                                                            }
                                                        }
                                                    }
                                                }
                                                sb3.append("\r\n");
                                            }
                                        }
                                        aq3Var2.k(sb3.toString());
                                        long contentLength = httpURLConnection3.getContentLength();
                                        if (contentLength < 0 && (headerField = httpURLConnection3.getHeaderField("Content-Length")) != null) {
                                            try {
                                                contentLength = Long.parseLong(headerField);
                                            } catch (NumberFormatException unused2) {
                                            }
                                        }
                                        aq3Var2.e(contentLength > 0);
                                        aq3Var2.p(contentLength > 0 ? contentLength : -1L);
                                        aq3Var2.i(3);
                                        k(aq3Var2);
                                        if (!"HEAD".equals(this.d)) {
                                            if (contentLength > 8388608) {
                                                throw new IOException("Response is too large");
                                            }
                                            a aVar = new a(httpURLConnection3.getInputStream(), aq3Var2);
                                            try {
                                                if ("blob".equals(this.e) || "stream".equals(this.e) || "arraybuffer".equals(this.e)) {
                                                    aq3Var2.j(httpURLConnection3.getContentType(), p(aVar));
                                                } else {
                                                    aq3Var2.l(q(aVar, httpURLConnection3));
                                                }
                                                aVar.close();
                                                j(aq3Var2);
                                                aq3Var2.m(this.e);
                                            } catch (Throwable th) {
                                                try {
                                                    aVar.close();
                                                    throw th;
                                                } catch (Throwable th2) {
                                                    th.addSuppressed(th2);
                                                    throw th;
                                                }
                                            }
                                        }
                                        aq3Var2.i(4);
                                        h(aq3Var2);
                                        httpURLConnection3.disconnect();
                                        return aq3Var2;
                                    }
                                    he3.a("GM XHR HTTP error: %d", Integer.valueOf(responseCode));
                                    g(aq3Var2);
                                    httpURLConnection3.disconnect();
                                    return aq3Var2;
                                } catch (SocketTimeoutException unused3) {
                                    httpURLConnection2 = httpURLConnection3;
                                    he3.a("GM XHR timed out", new Object[0]);
                                    l(aq3Var2);
                                    if (httpURLConnection2 != null) {
                                        httpURLConnection2.disconnect();
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                httpURLConnection = httpURLConnection3;
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                throw th;
                            }
                        } catch (UnsupportedEncodingException unused4) {
                            aq3Var = null;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        httpURLConnection2 = httpURLConnection3;
                        z2 = false;
                        if ((e instanceof RuntimeException) && !(e instanceof IllegalArgumentException) && !(e.getCause() instanceof URISyntaxException)) {
                            throw ((RuntimeException) e);
                        }
                        he3.a("GM XHR transport failed (%s)", e.getClass().getSimpleName());
                        if (!z2) {
                            aq3Var2.i(4);
                            g(aq3Var2);
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        return aq3Var2;
                    } catch (RuntimeException e3) {
                        e = e3;
                        httpURLConnection2 = httpURLConnection3;
                        z2 = false;
                        if (e instanceof RuntimeException) {
                            throw ((RuntimeException) e);
                        }
                        he3.a("GM XHR transport failed (%s)", e.getClass().getSimpleName());
                        if (!z2) {
                            aq3Var2.i(4);
                            g(aq3Var2);
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        return aq3Var2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (UnsupportedEncodingException unused5) {
                aq3Var = null;
                httpURLConnection3 = null;
            } catch (IOException e4) {
                e = e4;
                httpURLConnection2 = null;
                z2 = false;
                if (e instanceof RuntimeException) {
                    throw ((RuntimeException) e);
                }
                he3.a("GM XHR transport failed (%s)", e.getClass().getSimpleName());
                if (!z2) {
                    aq3Var2.i(4);
                    g(aq3Var2);
                }
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                return aq3Var2;
            } catch (RuntimeException e5) {
                e = e5;
                httpURLConnection2 = null;
                z2 = false;
                if (e instanceof RuntimeException) {
                    throw ((RuntimeException) e);
                }
                he3.a("GM XHR transport failed (%s)", e.getClass().getSimpleName());
                if (!z2) {
                    aq3Var2.i(4);
                    g(aq3Var2);
                }
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                return aq3Var2;
            } catch (SocketTimeoutException unused6) {
                httpURLConnection2 = null;
            } catch (Throwable th5) {
                th = th5;
                httpURLConnection = null;
            }
        } catch (Exception unused7) {
            he3.a("Invalid GM XHR URL", new Object[0]);
            g(aq3Var2);
            return aq3Var2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class a extends FilterInputStream {
        public final aq3 c;
        public int e;
        public int m;

        public a(InputStream inputStream, aq3 aq3Var) {
            super(inputStream);
            this.c = aq3Var;
        }

        public final void a(int i) throws IOException {
            int i2 = this.e + i;
            this.e = i2;
            if (i2 > 8388608) {
                qy1.a("Response is too large");
                return;
            }
            this.c.f(i2);
            if (this.e - this.m >= 32768) {
                zp3.this.j(this.c);
                this.m = this.e;
            }
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int i = super.read();
            if (i != -1) {
                a(1);
            }
            return i;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = super.read(bArr, i, i2);
            if (i3 > 0) {
                a(i3);
            }
            return i3;
        }
    }
}
