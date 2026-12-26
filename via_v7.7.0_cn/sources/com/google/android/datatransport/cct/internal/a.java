package com.google.android.datatransport.cct.internal;

import defpackage.aw1;
import defpackage.bw1;
import defpackage.e8;
import defpackage.fp1;
import defpackage.g8;
import defpackage.hc;
import defpackage.ip1;
import defpackage.k9;
import defpackage.l9;
import defpackage.m01;
import defpackage.x3;
import defpackage.xv0;
import defpackage.y10;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class a implements y10 {
    public static final y10 a = new a();

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class C0020a implements aw1 {
        public static final C0020a a = new C0020a();
        public static final m01 b = m01.d("sdkVersion");
        public static final m01 c = m01.d("model");
        public static final m01 d = m01.d("hardware");
        public static final m01 e = m01.d("device");
        public static final m01 f = m01.d("product");
        public static final m01 g = m01.d("osBuild");
        public static final m01 h = m01.d("manufacturer");
        public static final m01 i = m01.d("fingerprint");
        public static final m01 j = m01.d("locale");
        public static final m01 k = m01.d("country");
        public static final m01 l = m01.d("mccMnc");
        public static final m01 m = m01.d("applicationBuild");

        @Override // defpackage.wv0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(x3 x3Var, bw1 bw1Var) {
            bw1Var.a(b, x3Var.m());
            bw1Var.a(c, x3Var.j());
            bw1Var.a(d, x3Var.f());
            bw1Var.a(e, x3Var.d());
            bw1Var.a(f, x3Var.l());
            bw1Var.a(g, x3Var.k());
            bw1Var.a(h, x3Var.h());
            bw1Var.a(i, x3Var.e());
            bw1Var.a(j, x3Var.g());
            bw1Var.a(k, x3Var.c());
            bw1Var.a(l, x3Var.i());
            bw1Var.a(m, x3Var.b());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b implements aw1 {
        public static final b a = new b();
        public static final m01 b = m01.d("logRequest");

        @Override // defpackage.wv0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(hc hcVar, bw1 bw1Var) {
            bw1Var.a(b, hcVar.c());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class c implements aw1 {
        public static final c a = new c();
        public static final m01 b = m01.d("clientType");
        public static final m01 c = m01.d("androidClientInfo");

        @Override // defpackage.wv0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ClientInfo clientInfo, bw1 bw1Var) {
            bw1Var.a(b, clientInfo.c());
            bw1Var.a(c, clientInfo.b());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class d implements aw1 {
        public static final d a = new d();
        public static final m01 b = m01.d("eventTimeMs");
        public static final m01 c = m01.d("eventCode");
        public static final m01 d = m01.d("eventUptimeMs");
        public static final m01 e = m01.d("sourceExtension");
        public static final m01 f = m01.d("sourceExtensionJsonProto3");
        public static final m01 g = m01.d("timezoneOffsetSeconds");
        public static final m01 h = m01.d("networkConnectionInfo");

        @Override // defpackage.wv0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(fp1 fp1Var, bw1 bw1Var) {
            bw1Var.f(b, fp1Var.c());
            bw1Var.a(c, fp1Var.b());
            bw1Var.f(d, fp1Var.d());
            bw1Var.a(e, fp1Var.f());
            bw1Var.a(f, fp1Var.g());
            bw1Var.f(g, fp1Var.h());
            bw1Var.a(h, fp1Var.e());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class e implements aw1 {
        public static final e a = new e();
        public static final m01 b = m01.d("requestTimeMs");
        public static final m01 c = m01.d("requestUptimeMs");
        public static final m01 d = m01.d("clientInfo");
        public static final m01 e = m01.d("logSource");
        public static final m01 f = m01.d("logSourceName");
        public static final m01 g = m01.d("logEvent");
        public static final m01 h = m01.d("qosTier");

        @Override // defpackage.wv0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ip1 ip1Var, bw1 bw1Var) {
            bw1Var.f(b, ip1Var.g());
            bw1Var.f(c, ip1Var.h());
            bw1Var.a(d, ip1Var.b());
            bw1Var.a(e, ip1Var.d());
            bw1Var.a(f, ip1Var.e());
            bw1Var.a(g, ip1Var.c());
            bw1Var.a(h, ip1Var.f());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class f implements aw1 {
        public static final f a = new f();
        public static final m01 b = m01.d("networkType");
        public static final m01 c = m01.d("mobileSubtype");

        @Override // defpackage.wv0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(NetworkConnectionInfo networkConnectionInfo, bw1 bw1Var) {
            bw1Var.a(b, networkConnectionInfo.c());
            bw1Var.a(c, networkConnectionInfo.b());
        }
    }

    @Override // defpackage.y10
    public void a(xv0 xv0Var) {
        b bVar = b.a;
        xv0Var.a(hc.class, bVar);
        xv0Var.a(g8.class, bVar);
        e eVar = e.a;
        xv0Var.a(ip1.class, eVar);
        xv0Var.a(l9.class, eVar);
        c cVar = c.a;
        xv0Var.a(ClientInfo.class, cVar);
        xv0Var.a(com.google.android.datatransport.cct.internal.b.class, cVar);
        C0020a c0020a = C0020a.a;
        xv0Var.a(x3.class, c0020a);
        xv0Var.a(e8.class, c0020a);
        d dVar = d.a;
        xv0Var.a(fp1.class, dVar);
        xv0Var.a(k9.class, dVar);
        f fVar = f.a;
        xv0Var.a(NetworkConnectionInfo.class, fVar);
        xv0Var.a(com.google.android.datatransport.cct.internal.c.class, fVar);
    }
}
