package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class hf0 implements mx0 {
    public final zk0 a = new ef0();
    public final Executor b = Executors.newSingleThreadExecutor();
    public final Executor c = new iq1();

    @Override // defpackage.mx0
    public Executor a() {
        return this.c;
    }

    @Override // defpackage.mx0
    public zk0 b() {
        return this.a;
    }
}
