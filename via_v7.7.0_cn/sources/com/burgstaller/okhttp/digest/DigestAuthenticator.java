package com.burgstaller.okhttp.digest;

import com.burgstaller.okhttp.digest.fromhttpclient.BasicNameValuePair;
import com.burgstaller.okhttp.digest.fromhttpclient.UnsupportedDigestAlgorithmException;
import defpackage.dc;
import defpackage.ec;
import defpackage.ei2;
import defpackage.gb1;
import defpackage.gh2;
import defpackage.gh3;
import defpackage.hb1;
import defpackage.hx;
import defpackage.je1;
import defpackage.m7;
import defpackage.oh2;
import defpackage.py1;
import defpackage.q22;
import defpackage.q90;
import defpackage.r62;
import defpackage.yg2;
import defpackage.yt1;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Formatter;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class DigestAuthenticator implements m7 {
    public static final char[] k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public AtomicReference b = new AtomicReference();
    public Charset c = Charset.forName("ASCII");
    public final q90 d;
    public String e;
    public long f;
    public String g;
    public String h;
    public String i;
    public boolean j;

    public DigestAuthenticator(q90 q90Var) {
        this.d = q90Var;
    }

    public static String e() {
        byte[] bArr = new byte[8];
        new SecureRandom().nextBytes(bArr);
        return h(bArr);
    }

    public static MessageDigest g(String str) {
        try {
            return MessageDigest.getInstance(str);
        } catch (Exception e) {
            throw new IllegalArgumentException("Unsupported algorithm in HTTP Digest authentication: " + str, e);
        }
    }

    public static String h(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length * 2];
        for (int i = 0; i < length; i++) {
            byte b = bArr[i];
            int i2 = i * 2;
            char[] cArr2 = k;
            cArr[i2] = cArr2[(b & 240) >> 4];
            cArr[i2 + 1] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public static byte[] j(String str) {
        if (str == null) {
            py1.a("Parameter may not be null");
            return null;
        }
        try {
            return str.getBytes("US-ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new Error("HttpClient requires ASCII support", e);
        }
    }

    @Override // defpackage.m7
    public synchronized yg2 a(ei2 ei2Var, oh2 oh2Var) {
        ConcurrentHashMap concurrentHashMap;
        String strI = i(oh2Var.h(), n(oh2Var.d()));
        concurrentHashMap = new ConcurrentHashMap();
        q(strI, 7, strI.length() - 7, concurrentHashMap);
        d(oh2Var.h(), concurrentHashMap);
        this.b.set(Collections.unmodifiableMap(concurrentHashMap));
        if (concurrentHashMap.get("nonce") == null) {
            throw new IllegalArgumentException("missing nonce in challenge header: ".concat(strI));
        }
        return c(ei2Var, oh2Var.o(), concurrentHashMap);
    }

    public yg2 b(ei2 ei2Var, yg2 yg2Var) {
        Map map = (Map) this.b.get();
        return c(ei2Var, yg2Var, map == null ? new ConcurrentHashMap() : new ConcurrentHashMap(map));
    }

    public final yg2 c(ei2 ei2Var, yg2 yg2Var, Map map) {
        if (((String) map.get("realm")) == null) {
            return null;
        }
        String str = (String) map.get("nonce");
        if (str == null) {
            py1.a("missing nonce in challenge");
            return null;
        }
        if (o(yg2Var, str, "true".equalsIgnoreCase((String) map.get("stale")))) {
            r62.j().p(5, "previous digest authentication with same nonce failed, returning null", null);
            return null;
        }
        if (ei2Var == null || !ei2Var.c()) {
            String strF = yg2Var.f();
            String strC = gh2.c(yg2Var.h());
            map.put("methodname", strF);
            map.put("uri", strC);
        } else {
            String str2 = yg2Var.h().l() + ':' + yg2Var.h().y();
            map.put("methodname", "CONNECT");
            map.put("uri", str2);
        }
        if (((String) map.get("charset")) == null) {
            map.put("charset", l(yg2Var));
        }
        yt1 yt1VarF = f(this.d, yg2Var, map);
        return yg2Var.g().c(yt1VarF.getName(), yt1VarF.getValue()).b();
    }

    public final void d(hb1 hb1Var, Map map) {
        for (int i = 0; i < hb1Var.i(); i++) {
            map.put(hb1Var.e(i), hb1Var.j(i));
        }
    }

    public final synchronized yt1 f(q90 q90Var, yg2 yg2Var, Map map) {
        byte b;
        String string;
        String str;
        String string2;
        StringBuilder sb;
        String str2;
        try {
            String str3 = (String) map.get("uri");
            String str4 = (String) map.get("realm");
            String str5 = (String) map.get("nonce");
            String str6 = (String) map.get("opaque");
            String str7 = (String) map.get("methodname");
            String str8 = (String) map.get("algorithm");
            if (str8 == null) {
                str8 = "MD5";
            }
            HashSet hashSet = new HashSet(8);
            String str9 = (String) map.get("qop");
            if (str9 != null) {
                StringTokenizer stringTokenizer = new StringTokenizer(str9, ",");
                while (stringTokenizer.hasMoreTokens()) {
                    hashSet.add(stringTokenizer.nextToken().trim().toLowerCase(Locale.US));
                }
                b = (yg2Var.a() == null || !hashSet.contains("auth-int")) ? hashSet.contains("auth") ? (byte) 2 : (byte) -1 : (byte) 1;
            } else {
                b = 0;
            }
            if (b == -1) {
                throw new AuthenticationException("None of the qop methods is supported: " + str9);
            }
            String str10 = (String) map.get("charset");
            if (str10 == null) {
                str10 = "ISO-8859-1";
            }
            String str11 = "MD5-sess".equalsIgnoreCase(str8) ? "MD5" : str8;
            try {
                MessageDigest messageDigestG = g(str11);
                String strB = q90Var.b();
                String strA = q90Var.a();
                if (str5.equals(this.e)) {
                    this.f++;
                } else {
                    this.f = 1L;
                    this.g = null;
                    this.e = str5;
                }
                StringBuilder sb2 = new StringBuilder(256);
                Formatter formatter = new Formatter(sb2, Locale.US);
                formatter.format("%08x", Long.valueOf(this.f));
                formatter.close();
                String string3 = sb2.toString();
                if (this.g == null) {
                    this.g = e();
                }
                this.h = null;
                this.i = null;
                if ("MD5-sess".equalsIgnoreCase(str8)) {
                    sb2.setLength(0);
                    sb2.append(strB);
                    sb2.append(':');
                    sb2.append(str4);
                    sb2.append(':');
                    sb2.append(strA);
                    String strH = h(messageDigestG.digest(k(sb2.toString(), str10)));
                    sb2.setLength(0);
                    sb2.append(strH);
                    sb2.append(':');
                    sb2.append(str5);
                    sb2.append(':');
                    sb2.append(this.g);
                    string = sb2.toString();
                    this.h = string;
                } else {
                    sb2.setLength(0);
                    sb2.append(strB);
                    sb2.append(':');
                    sb2.append(str4);
                    sb2.append(':');
                    sb2.append(strA);
                    string = sb2.toString();
                    this.h = string;
                }
                String strH2 = h(messageDigestG.digest(k(string, str10)));
                if (b == 2) {
                    str = str7 + ':' + str3;
                    this.i = str;
                } else if (b != 1) {
                    str = str7 + ':' + str3;
                    this.i = str;
                } else if (yg2Var.a() == null) {
                    je1 je1Var = new je1(messageDigestG);
                    try {
                        je1Var.close();
                        str = str7 + ':' + str3 + ':' + h(je1Var.a());
                        this.i = str;
                    } catch (IOException e) {
                        throw new AuthenticationException("I/O error reading entity content", e);
                    }
                } else {
                    if (!hashSet.contains("auth")) {
                        throw new AuthenticationException("Qop auth-int cannot be used with a non-repeatable entity");
                    }
                    str = str7 + ':' + str3;
                    this.i = str;
                    b = 2;
                }
                String strH3 = h(messageDigestG.digest(k(str, str10)));
                if (b == 0) {
                    sb2.setLength(0);
                    sb2.append(strH2);
                    sb2.append(':');
                    sb2.append(str5);
                    sb2.append(':');
                    sb2.append(strH3);
                    string2 = sb2.toString();
                } else {
                    sb2.setLength(0);
                    sb2.append(strH2);
                    sb2.append(':');
                    sb2.append(str5);
                    sb2.append(':');
                    sb2.append(string3);
                    sb2.append(':');
                    sb2.append(this.g);
                    sb2.append(':');
                    sb2.append(b == 1 ? "auth-int" : "auth");
                    sb2.append(':');
                    sb2.append(strH3);
                    string2 = sb2.toString();
                }
                String strH4 = h(messageDigestG.digest(j(string2)));
                sb = new StringBuilder(128);
                str2 = p() ? "Proxy-Authorization" : "Authorization";
                sb.append("Digest ");
                ArrayList arrayList = new ArrayList(20);
                arrayList.add(new BasicNameValuePair("username", strB));
                arrayList.add(new BasicNameValuePair("realm", str4));
                arrayList.add(new BasicNameValuePair("nonce", str5));
                arrayList.add(new BasicNameValuePair("uri", str3));
                arrayList.add(new BasicNameValuePair("response", strH4));
                if (b != 0) {
                    arrayList.add(new BasicNameValuePair("qop", b == 1 ? "auth-int" : "auth"));
                    arrayList.add(new BasicNameValuePair("nc", string3));
                    arrayList.add(new BasicNameValuePair("cnonce", this.g));
                }
                arrayList.add(new BasicNameValuePair("algorithm", str8));
                if (str6 != null) {
                    arrayList.add(new BasicNameValuePair("opaque", str6));
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    yt1 yt1Var = (yt1) arrayList.get(i);
                    if (i > 0) {
                        sb.append(", ");
                    }
                    String name = yt1Var.getName();
                    dc.a.b(sb, yt1Var, !("nc".equals(name) || "qop".equals(name) || "algorithm".equals(name)));
                }
            } catch (UnsupportedDigestAlgorithmException e2) {
                throw new AuthenticationException("Unsuppported digest algorithm: " + str11, e2);
            }
        } catch (Throwable th) {
            throw th;
        }
        return new BasicNameValuePair(str2, sb.toString());
    }

    public final String i(hb1 hb1Var, String str) {
        List<String> listK = hb1Var.k(str);
        for (String str2 : listK) {
            if (str2.startsWith("Digest")) {
                return str2;
            }
        }
        gh3.a("unsupported auth scheme: ", listK);
        return null;
    }

    public final byte[] k(String str, String str2) {
        try {
            return str.getBytes(str2);
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes();
        }
    }

    public String l(yg2 yg2Var) {
        String strC = yg2Var.c("http.auth.credential-charset");
        return strC == null ? m().name() : strC;
    }

    public Charset m() {
        return this.c;
    }

    public final String n(int i) {
        if (i == 401) {
            r(false);
            return "WWW-Authenticate";
        }
        if (i != 407) {
            return "";
        }
        r(true);
        return "Proxy-Authenticate";
    }

    public final boolean o(yg2 yg2Var, String str, boolean z) {
        String strC = yg2Var.c(p() ? "Proxy-Authorization" : "Authorization");
        if (strC == null || !strC.startsWith("Digest")) {
            return false;
        }
        return !z;
    }

    public boolean p() {
        return this.j;
    }

    public void q(String str, int i, int i2, Map map) {
        ec ecVar = ec.b;
        q22 q22Var = new q22(i, str.length());
        hx hxVar = new hx(i2);
        hxVar.a(str);
        gb1[] gb1VarArrD = ecVar.d(hxVar, q22Var);
        if (gb1VarArrD.length == 0) {
            py1.a("Authentication challenge is empty");
            return;
        }
        for (gb1 gb1Var : gb1VarArrD) {
            map.put(gb1Var.getName(), gb1Var.getValue());
        }
    }

    public void r(boolean z) {
        this.j = z;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class AuthenticationException extends IllegalStateException {
        public AuthenticationException(String str) {
            super(str);
        }

        public AuthenticationException(String str, Exception exc) {
            super(str, exc);
        }
    }
}
