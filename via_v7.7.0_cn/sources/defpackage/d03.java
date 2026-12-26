package defpackage;

import java.io.Closeable;
import java.io.Flushable;
import okio.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public interface d03 extends Closeable, Flushable {
    void M(a aVar, long j);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    @Override // java.io.Flushable
    void flush();

    ne3 i();
}
