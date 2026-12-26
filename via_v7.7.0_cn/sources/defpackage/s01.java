package defpackage;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.system.Os;
import android.system.OsConstants;
import android.system.StructStatVfs;
import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class s01 implements r01 {
    public final BufferedOutputStream a;
    public final AssetFileDescriptor b;
    public final FileDescriptor c;

    public s01(ContentResolver contentResolver, Uri uri) throws FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "rw", null);
        this.b = assetFileDescriptorOpenAssetFileDescriptor;
        if (assetFileDescriptorOpenAssetFileDescriptor == null) {
            throw new FileNotFoundException("Unable to create stream");
        }
        FileDescriptor fileDescriptor = assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor();
        this.c = fileDescriptor;
        this.a = new BufferedOutputStream(new FileOutputStream(fileDescriptor));
    }

    public static r01 e(ContentResolver contentResolver, Uri uri) {
        return new s01(contentResolver, uri);
    }

    @Override // defpackage.r01
    public void a(long j) throws IOException {
        if (j < 0) {
            qy1.a("Negative file length");
            return;
        }
        long length = getLength();
        if (length == j) {
            return;
        }
        if (j > length) {
            try {
                if (d(this.c) < j - length) {
                    throw new IOException("write failed: ENOSPC(No space left on device)");
                }
                Os.posix_fallocate(this.c, 0L, j);
                return;
            } catch (Exception unused) {
            }
        }
        try {
            Os.ftruncate(this.c, j);
        } catch (Exception e) {
            throw new IOException(e);
        }
    }

    @Override // defpackage.r01
    public void b() throws IOException {
        this.a.flush();
        this.c.sync();
    }

    @Override // defpackage.r01
    public void c(long j) throws IOException {
        try {
            Os.lseek(this.c, j, OsConstants.SEEK_SET);
        } catch (Exception e) {
            throw new IOException(e);
        }
    }

    @Override // defpackage.r01
    public void close() throws IOException {
        try {
            this.a.close();
        } finally {
            this.b.close();
        }
    }

    public final long d(FileDescriptor fileDescriptor) throws IOException {
        try {
            StructStatVfs structStatVfsFstatvfs = Os.fstatvfs(fileDescriptor);
            return structStatVfsFstatvfs.f_bavail * structStatVfsFstatvfs.f_bsize;
        } catch (Exception e) {
            throw new IOException(e);
        }
    }

    @Override // defpackage.r01
    public long getLength() throws IOException {
        try {
            return Os.fstat(this.c).st_size;
        } catch (Exception e) {
            throw new IOException(e);
        }
    }

    @Override // defpackage.r01
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.a.write(bArr, i, i2);
    }
}
