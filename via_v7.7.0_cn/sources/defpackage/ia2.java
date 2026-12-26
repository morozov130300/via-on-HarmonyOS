package defpackage;

import java.util.List;
import okhttp3.internal.http2.ErrorCode;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public interface ia2 {
    public static final ia2 a = new a();

    boolean a(int i, List list);

    boolean b(int i, List list, boolean z);

    boolean c(int i, ev evVar, int i2, boolean z);

    void d(int i, ErrorCode errorCode);

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements ia2 {
        @Override // defpackage.ia2
        public boolean a(int i, List list) {
            return true;
        }

        @Override // defpackage.ia2
        public boolean b(int i, List list, boolean z) {
            return true;
        }

        @Override // defpackage.ia2
        public boolean c(int i, ev evVar, int i2, boolean z) {
            evVar.skip(i2);
            return true;
        }

        @Override // defpackage.ia2
        public void d(int i, ErrorCode errorCode) {
        }
    }
}
