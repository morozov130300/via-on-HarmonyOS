package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import okio.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class je1 implements dv {
    public final MessageDigest c;
    public boolean e;
    public byte[] m;
    public a n;

    public je1(MessageDigest messageDigest) {
        this.c = messageDigest;
        messageDigest.reset();
        this.n = new a();
    }

    @Override // defpackage.dv
    public long G(w33 w33Var) {
        return 0L;
    }

    @Override // defpackage.dv
    public dv I(String str) {
        return null;
    }

    @Override // defpackage.dv
    public dv N(long j) {
        return null;
    }

    @Override // defpackage.dv
    public dv O(w33 w33Var, long j) throws IOException {
        if (!this.e) {
            return null;
        }
        qy1.a("Stream has been already closed");
        return null;
    }

    public byte[] a() {
        return this.m;
    }

    @Override // defpackage.dv
    public a c() {
        return this.n;
    }

    @Override // defpackage.d03, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.e) {
            return;
        }
        this.e = true;
        this.m = this.c.digest();
        this.n.close();
    }

    @Override // defpackage.d03
    public ne3 i() {
        return null;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return false;
    }

    @Override // defpackage.dv
    public dv write(byte[] bArr) {
        this.c.update(bArr);
        return this;
    }

    @Override // defpackage.dv
    public dv writeByte(int i) {
        return null;
    }

    @Override // defpackage.dv
    public dv writeInt(int i) {
        return null;
    }

    @Override // defpackage.dv
    public dv writeShort(int i) {
        return null;
    }

    @Override // defpackage.dv
    public dv write(byte[] bArr, int i, int i2) {
        this.c.update(bArr, i, i2);
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        return 0;
    }

    @Override // defpackage.dv, defpackage.d03, java.io.Flushable
    public void flush() {
    }

    @Override // defpackage.d03
    public void M(a aVar, long j) {
    }
}
