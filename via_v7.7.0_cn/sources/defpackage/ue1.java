package defpackage;

import com.tuyafeng.wormhole.HttpTextEncoding;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ue1 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements fe1 {
        public volatile boolean a;
        public volatile HttpURLConnection b;
        public final /* synthetic */ oe1 c;

        public a(oe1 oe1Var) {
            this.c = oe1Var;
        }

        @Override // defpackage.fe1
        public qe1 a() {
            String strC;
            if (this.a) {
                return null;
            }
            try {
                URLConnection uRLConnectionOpenConnection = new URL(this.c.f()).openConnection();
                HttpURLConnection httpURLConnection = uRLConnectionOpenConnection instanceof HttpURLConnection ? (HttpURLConnection) uRLConnectionOpenConnection : null;
                if (httpURLConnection == null) {
                    HttpURLConnection httpURLConnection2 = this.b;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    this.b = null;
                    return null;
                }
                this.b = httpURLConnection;
                if (this.a) {
                    HttpURLConnection httpURLConnection3 = this.b;
                    if (httpURLConnection3 != null) {
                        httpURLConnection3.disconnect();
                    }
                    this.b = null;
                    return null;
                }
                httpURLConnection.setConnectTimeout(this.c.e());
                httpURLConnection.setReadTimeout(this.c.e());
                httpURLConnection.setRequestMethod(this.c.c());
                for (Map.Entry entry : this.c.b().entrySet()) {
                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                String strG = this.c.g();
                if (strG != null) {
                    httpURLConnection.setRequestProperty("User-Agent", strG);
                }
                String strA = this.c.a();
                if (strA != null) {
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    try {
                        byte[] bytes = strA.getBytes(kx.b);
                        bytes.getClass();
                        outputStream.write(bytes);
                        uh3 uh3Var = uh3.a;
                        vy.a(outputStream, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            vy.a(outputStream, th);
                            throw th2;
                        }
                    }
                }
                int responseCode = httpURLConnection.getResponseCode();
                InputStream errorStream = responseCode >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                Charset charsetForName = this.c.d() == HttpTextEncoding.GB2312 ? Charset.forName("GB2312") : kx.b;
                if (errorStream != null) {
                    charsetForName.getClass();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, charsetForName), 8192);
                    try {
                        strC = ad3.c(bufferedReader);
                        vy.a(bufferedReader, null);
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            vy.a(bufferedReader, th3);
                            throw th4;
                        }
                    }
                } else {
                    strC = null;
                }
                qe1 qe1Var = this.a ? null : new qe1(responseCode, strC);
                HttpURLConnection httpURLConnection4 = this.b;
                if (httpURLConnection4 != null) {
                    httpURLConnection4.disconnect();
                }
                this.b = null;
                return qe1Var;
            } catch (IOException unused) {
                HttpURLConnection httpURLConnection5 = this.b;
                if (httpURLConnection5 != null) {
                    httpURLConnection5.disconnect();
                }
                this.b = null;
                return null;
            } catch (Throwable th5) {
                HttpURLConnection httpURLConnection6 = this.b;
                if (httpURLConnection6 != null) {
                    httpURLConnection6.disconnect();
                }
                this.b = null;
                throw th5;
            }
        }
    }

    public static final fe1 a(oe1 oe1Var) {
        oe1Var.getClass();
        return new a(oe1Var);
    }
}
