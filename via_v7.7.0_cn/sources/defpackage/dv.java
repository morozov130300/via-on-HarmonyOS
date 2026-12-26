package defpackage;

import java.nio.channels.WritableByteChannel;
import okio.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public interface dv extends d03, WritableByteChannel {
    long G(w33 w33Var);

    dv I(String str);

    dv N(long j);

    dv O(w33 w33Var, long j);

    a c();

    @Override // defpackage.d03, java.io.Flushable
    void flush();

    dv write(byte[] bArr);

    dv write(byte[] bArr, int i, int i2);

    dv writeByte(int i);

    dv writeInt(int i);

    dv writeShort(int i);
}
