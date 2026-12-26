package defpackage;

import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class b8 implements y10 {
    public static final y10 a = new b8();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements aw1 {
        public static final a a = new a();
        public static final m01 b = m01.a("window").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();
        public static final m01 c = m01.a("logSourceMetrics").b(com.google.firebase.encoders.proto.a.b().c(2).a()).a();
        public static final m01 d = m01.a("globalMetrics").b(com.google.firebase.encoders.proto.a.b().c(3).a()).a();
        public static final m01 e = m01.a("appNamespace").b(com.google.firebase.encoders.proto.a.b().c(4).a()).a();

        @Override // defpackage.wv0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(fy fyVar, bw1 bw1Var) {
            bw1Var.a(b, fyVar.d());
            bw1Var.a(c, fyVar.c());
            bw1Var.a(d, fyVar.b());
            bw1Var.a(e, fyVar.a());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b implements aw1 {
        public static final b a = new b();
        public static final m01 b = m01.a("storageMetrics").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();

        @Override // defpackage.wv0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ca1 ca1Var, bw1 bw1Var) {
            bw1Var.a(b, ca1Var.a());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class c implements aw1 {
        public static final c a = new c();
        public static final m01 b = m01.a("eventsDroppedCount").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();
        public static final m01 c = m01.a("reason").b(com.google.firebase.encoders.proto.a.b().c(3).a()).a();

        @Override // defpackage.wv0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(LogEventDropped logEventDropped, bw1 bw1Var) {
            bw1Var.f(b, logEventDropped.a());
            bw1Var.a(c, logEventDropped.b());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class d implements aw1 {
        public static final d a = new d();
        public static final m01 b = m01.a("logSource").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();
        public static final m01 c = m01.a("logEventDropped").b(com.google.firebase.encoders.proto.a.b().c(2).a()).a();

        @Override // defpackage.wv0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(kp1 kp1Var, bw1 bw1Var) {
            bw1Var.a(b, kp1Var.b());
            bw1Var.a(c, kp1Var.a());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class e implements aw1 {
        public static final e a = new e();
        public static final m01 b = m01.d("clientMetrics");

        @Override // defpackage.wv0
        public /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
            su1.a(obj);
            b(null, (bw1) obj2);
        }

        public void b(j92 j92Var, bw1 bw1Var) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class f implements aw1 {
        public static final f a = new f();
        public static final m01 b = m01.a("currentCacheSizeBytes").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();
        public static final m01 c = m01.a("maxCacheSizeBytes").b(com.google.firebase.encoders.proto.a.b().c(2).a()).a();

        @Override // defpackage.wv0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(y43 y43Var, bw1 bw1Var) {
            bw1Var.f(b, y43Var.a());
            bw1Var.f(c, y43Var.b());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class g implements aw1 {
        public static final g a = new g();
        public static final m01 b = m01.a("startMs").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();
        public static final m01 c = m01.a("endMs").b(com.google.firebase.encoders.proto.a.b().c(2).a()).a();

        @Override // defpackage.wv0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(me3 me3Var, bw1 bw1Var) {
            bw1Var.f(b, me3Var.b());
            bw1Var.f(c, me3Var.a());
        }
    }

    @Override // defpackage.y10
    public void a(xv0 xv0Var) {
        xv0Var.a(j92.class, e.a);
        xv0Var.a(fy.class, a.a);
        xv0Var.a(me3.class, g.a);
        xv0Var.a(kp1.class, d.a);
        xv0Var.a(LogEventDropped.class, c.a);
        xv0Var.a(ca1.class, b.a);
        xv0Var.a(y43.class, f.a);
    }
}
