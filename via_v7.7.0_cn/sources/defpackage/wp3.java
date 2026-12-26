package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public interface wp3 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public static /* synthetic */ void a(wp3 wp3Var, String str, m71 m71Var, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: evaluateJavaScript");
            }
            if ((i & 2) != 0) {
                m71Var = null;
            }
            wp3Var.a(str, m71Var);
        }
    }

    void a(String str, m71 m71Var);

    String getUrl();

    boolean isJavaScriptEnabled();
}
