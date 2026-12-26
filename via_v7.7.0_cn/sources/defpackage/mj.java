package defpackage;

import java.util.Collection;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class mj {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return d00.d(((li) obj).b(), ((li) obj2).b());
        }
    }

    public static final String a(Collection collection) {
        collection.getClass();
        StringBuilder sb = new StringBuilder();
        for (li liVar : tz.X(collection, new a())) {
            b(sb, liVar.b());
            b(sb, liVar.d());
            b(sb, liVar.g());
            b(sb, liVar.i());
            sb.append(liVar.c());
            sb.append(':');
            sb.append(liVar.a());
            sb.append(':');
            sb.append(liVar.h());
            sb.append(':');
        }
        return w3.e(s53.s(sb.toString()));
    }

    public static final void b(StringBuilder sb, String str) {
        sb.append(str != null ? str.length() : -1);
        sb.append(':');
        if (str != null) {
            sb.append(str);
        }
    }
}
