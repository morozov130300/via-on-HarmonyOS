package defpackage;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ry1 {
    public static final Logger a = Logger.getLogger(ry1.class.getName());

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements d03 {
        public final /* synthetic */ ne3 c;
        public final /* synthetic */ OutputStream e;

        public a(ne3 ne3Var, OutputStream outputStream) {
            this.c = ne3Var;
            this.e = outputStream;
        }

        @Override // defpackage.d03
        public void M(okio.a aVar, long j) throws IOException {
            hl3.b(aVar.e, 0L, j);
            while (j > 0) {
                this.c.f();
                st2 st2Var = aVar.c;
                int iMin = (int) Math.min(j, st2Var.c - st2Var.b);
                this.e.write(st2Var.a, st2Var.b, iMin);
                int i = st2Var.b + iMin;
                st2Var.b = i;
                long j2 = iMin;
                j -= j2;
                aVar.e -= j2;
                if (i == st2Var.c) {
                    aVar.c = st2Var.b();
                    tt2.a(st2Var);
                }
            }
        }

        @Override // defpackage.d03, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.e.close();
        }

        @Override // defpackage.d03, java.io.Flushable
        public void flush() throws IOException {
            this.e.flush();
        }

        @Override // defpackage.d03
        public ne3 i() {
            return this.c;
        }

        public String toString() {
            return "sink(" + this.e + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements w33 {
        public final /* synthetic */ ne3 c;
        public final /* synthetic */ InputStream e;

        public b(ne3 ne3Var, InputStream inputStream) {
            this.c = ne3Var;
            this.e = inputStream;
        }

        @Override // defpackage.w33
        public long V(okio.a aVar, long j) throws IOException {
            if (j < 0) {
                cv.a("byteCount < 0: ", j);
                return 0L;
            }
            if (j == 0) {
                return 0L;
            }
            try {
                this.c.f();
                st2 st2VarU = aVar.u(1);
                int i = this.e.read(st2VarU.a, st2VarU.c, (int) Math.min(j, 8192 - st2VarU.c));
                if (i == -1) {
                    return -1L;
                }
                st2VarU.c += i;
                long j2 = i;
                aVar.e += j2;
                return j2;
            } catch (AssertionError e) {
                if (ry1.d(e)) {
                    throw new IOException(e);
                }
                throw e;
            }
        }

        @Override // defpackage.w33, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.e.close();
        }

        @Override // defpackage.w33
        public ne3 i() {
            return this.c;
        }

        public String toString() {
            return "source(" + this.e + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d extends j7 {
        public final /* synthetic */ Socket k;

        public d(Socket socket) {
            this.k = socket;
        }

        @Override // defpackage.j7
        public IOException o(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // defpackage.j7
        public void t() {
            try {
                this.k.close();
            } catch (AssertionError e) {
                if (!ry1.d(e)) {
                    throw e;
                }
                ry1.a.log(Level.WARNING, "Failed to close timed out socket " + this.k, (Throwable) e);
            } catch (Exception e2) {
                ry1.a.log(Level.WARNING, "Failed to close timed out socket " + this.k, (Throwable) e2);
            }
        }
    }

    public static d03 a() {
        return new c();
    }

    public static dv b(d03 d03Var) {
        return new we2(d03Var);
    }

    public static ev c(w33 w33Var) {
        return new xe2(w33Var);
    }

    public static boolean d(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static d03 e(File file) {
        if (file != null) {
            return f(new FileOutputStream(file));
        }
        py1.a("file == null");
        return null;
    }

    public static d03 f(OutputStream outputStream) {
        return g(outputStream, new ne3());
    }

    public static d03 g(OutputStream outputStream, ne3 ne3Var) {
        if (outputStream == null) {
            py1.a("out == null");
            return null;
        }
        if (ne3Var != null) {
            return new a(ne3Var, outputStream);
        }
        py1.a("timeout == null");
        return null;
    }

    public static d03 h(Socket socket) throws IOException {
        if (socket == null) {
            py1.a("socket == null");
            return null;
        }
        if (socket.getOutputStream() != null) {
            j7 j7VarM = m(socket);
            return j7VarM.r(g(socket.getOutputStream(), j7VarM));
        }
        qy1.a("socket's output stream == null");
        return null;
    }

    public static w33 i(File file) {
        if (file != null) {
            return j(new FileInputStream(file));
        }
        py1.a("file == null");
        return null;
    }

    public static w33 j(InputStream inputStream) {
        return k(inputStream, new ne3());
    }

    public static w33 k(InputStream inputStream, ne3 ne3Var) {
        if (inputStream == null) {
            py1.a("in == null");
            return null;
        }
        if (ne3Var != null) {
            return new b(ne3Var, inputStream);
        }
        py1.a("timeout == null");
        return null;
    }

    public static w33 l(Socket socket) throws IOException {
        if (socket == null) {
            py1.a("socket == null");
            return null;
        }
        if (socket.getInputStream() != null) {
            j7 j7VarM = m(socket);
            return j7VarM.s(k(socket.getInputStream(), j7VarM));
        }
        qy1.a("socket's input stream == null");
        return null;
    }

    public static j7 m(Socket socket) {
        return new d(socket);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c implements d03 {
        @Override // defpackage.d03
        public void M(okio.a aVar, long j) throws EOFException {
            aVar.skip(j);
        }

        @Override // defpackage.d03
        public ne3 i() {
            return ne3.d;
        }

        @Override // defpackage.d03, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // defpackage.d03, java.io.Flushable
        public void flush() {
        }
    }
}
