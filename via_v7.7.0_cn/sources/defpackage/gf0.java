package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class gf0 implements kv0 {
    public List a = new ArrayList();

    @Override // defpackage.kv0
    public void a(jv0 jv0Var) {
        this.a.add(jv0Var);
    }

    public List b() {
        return this.a;
    }
}
