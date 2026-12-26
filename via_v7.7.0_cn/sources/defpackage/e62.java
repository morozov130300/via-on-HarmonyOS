package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class e62 implements d62 {
    @Override // defpackage.d62
    public Set a() {
        if (c() != null) {
            return c().keySet();
        }
        return null;
    }

    @Override // defpackage.d62
    public String[] b(String str) {
        if (c() != null) {
            return (String[]) c().get(str);
        }
        return null;
    }

    public abstract Map c();
}
