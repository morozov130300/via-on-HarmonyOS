package defpackage;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class li2 implements mp1 {
    public final Logger a;
    public final String b;

    public li2(String str) {
        this.a = LoggerFactory.getLogger(str);
        this.b = str;
    }

    @Override // defpackage.mp1
    public void a(String str, Object obj, Object obj2) {
        this.a.debug(str, obj, obj2);
    }

    @Override // defpackage.mp1
    public void b(String str, Object obj) {
        this.a.debug(str, obj);
    }

    @Override // defpackage.mp1
    public void c(String str) {
        this.a.info(str);
    }

    @Override // defpackage.mp1
    public void d(String str) {
        this.a.warn(str);
    }
}
