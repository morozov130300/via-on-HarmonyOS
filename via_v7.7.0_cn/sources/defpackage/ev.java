package defpackage;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import okio.ByteString;
import okio.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public interface ev extends w33, ReadableByteChannel {
    ByteString B(long j);

    byte[] C();

    boolean D();

    String H(long j);

    long J(d03 d03Var);

    boolean K(long j, ByteString byteString);

    String L(Charset charset);

    String P();

    int R();

    byte[] T(long j);

    short U();

    void Z(long j);

    long a0(byte b);

    long b0();

    a c();

    InputStream c0();

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    short readShort();

    void skip(long j);
}
