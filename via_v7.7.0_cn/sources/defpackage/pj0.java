package defpackage;

import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class pj0 implements Closeable {
    public static final Pattern y = Pattern.compile("[a-z0-9_-]{1,64}");
    public static final OutputStream z = new b();
    public final File c;
    public final File e;
    public final File m;
    public final File n;
    public final int o;
    public long p;
    public final int q;
    public Writer s;
    public int u;
    public long r = 0;
    public final LinkedHashMap t = new LinkedHashMap(0, 0.75f, true);
    public long v = 0;
    public final ThreadPoolExecutor w = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());
    public final Callable x = new a();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Callable {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (pj0.this) {
                try {
                    if (pj0.this.s == null) {
                        return null;
                    }
                    pj0.this.e0();
                    if (pj0.this.s()) {
                        pj0.this.x();
                        pj0.this.u = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public pj0(File file, int i, int i2, long j) {
        this.c = file;
        this.o = i;
        this.e = new File(file, "journal");
        this.m = new File(file, "journal.tmp");
        this.n = new File(file, "journal.bkp");
        this.q = i2;
        this.p = j;
    }

    public static void d0(File file, File file2, boolean z2) throws IOException {
        if (z2) {
            o(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public static void o(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static pj0 t(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            py1.a("maxSize <= 0");
            return null;
        }
        if (i2 <= 0) {
            py1.a("valueCount <= 0");
            return null;
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                d0(file2, file3, false);
            }
        }
        pj0 pj0Var = new pj0(file, i, i2, j);
        if (pj0Var.e.exists()) {
            try {
                pj0Var.v();
                pj0Var.u();
                pj0Var.s = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(pj0Var.e, true), il3.a));
                return pj0Var;
            } catch (IOException e2) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e2.getMessage() + ", removing");
                pj0Var.n();
            }
        }
        file.mkdirs();
        pj0 pj0Var2 = new pj0(file, i, i2, j);
        pj0Var2.x();
        return pj0Var2;
    }

    public synchronized boolean Y(String str) {
        try {
            l();
            f0(str);
            d dVar = (d) this.t.get(str);
            if (dVar != null && dVar.d == null) {
                for (int i = 0; i < this.q; i++) {
                    File fileJ = dVar.j(i);
                    if (fileJ.exists() && !fileJ.delete()) {
                        throw new IOException("failed to delete " + fileJ);
                    }
                    this.r -= dVar.b[i];
                    dVar.b[i] = 0;
                }
                this.u++;
                this.s.append((CharSequence) ("REMOVE " + str + '\n'));
                this.t.remove(str);
                if (s()) {
                    this.w.submit(this.x);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.s == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.t.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                d dVar = (d) obj;
                if (dVar.d != null) {
                    dVar.d.a();
                }
            }
            e0();
            this.s.close();
            this.s = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void e0() {
        while (this.r > this.p) {
            Y((String) ((Map.Entry) this.t.entrySet().iterator().next()).getKey());
        }
    }

    public final void f0(String str) {
        if (y.matcher(str).matches()) {
            return;
        }
        xg2.a("keys must match regex [a-z0-9_-]{1,64}: \"", str, "\"");
    }

    public final void l() {
        if (this.s != null) {
            return;
        }
        xu.a("cache is closed");
    }

    public final synchronized void m(c cVar, boolean z2) {
        d dVar = cVar.a;
        if (dVar.d != cVar) {
            throw new IllegalStateException();
        }
        if (z2 && !dVar.c) {
            for (int i = 0; i < this.q; i++) {
                if (!cVar.b[i]) {
                    cVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!dVar.k(i).exists()) {
                    cVar.a();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.q; i2++) {
            File fileK = dVar.k(i2);
            if (!z2) {
                o(fileK);
            } else if (fileK.exists()) {
                File fileJ = dVar.j(i2);
                fileK.renameTo(fileJ);
                long j = dVar.b[i2];
                long length = fileJ.length();
                dVar.b[i2] = length;
                this.r = (this.r - j) + length;
            }
        }
        this.u++;
        dVar.d = null;
        if (dVar.c || z2) {
            dVar.c = true;
            this.s.write("CLEAN " + dVar.a + dVar.l() + '\n');
            if (z2) {
                long j2 = this.v;
                this.v = 1 + j2;
                dVar.e = j2;
            }
        } else {
            this.t.remove(dVar.a);
            this.s.write("REMOVE " + dVar.a + '\n');
        }
        this.s.flush();
        if (this.r > this.p || s()) {
            this.w.submit(this.x);
        }
    }

    public void n() throws IOException {
        close();
        il3.b(this.c);
    }

    public c p(String str) {
        return q(str, -1L);
    }

    public final synchronized c q(String str, long j) {
        l();
        f0(str);
        d dVar = (d) this.t.get(str);
        a aVar = null;
        if (j != -1 && (dVar == null || dVar.e != j)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, aVar);
            this.t.put(str, dVar);
        } else if (dVar.d != null) {
            return null;
        }
        c cVar = new c(this, dVar, aVar);
        dVar.d = cVar;
        this.s.write("DIRTY " + str + '\n');
        this.s.flush();
        return cVar;
    }

    public synchronized e r(String str) {
        InputStream inputStream;
        l();
        f0(str);
        d dVar = (d) this.t.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.c) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.q];
        for (int i = 0; i < this.q; i++) {
            try {
                inputStreamArr[i] = new FileInputStream(dVar.j(i));
            } catch (FileNotFoundException unused) {
                for (int i2 = 0; i2 < this.q && (inputStream = inputStreamArr[i2]) != null; i2++) {
                    il3.a(inputStream);
                }
                return null;
            }
        }
        this.u++;
        this.s.append((CharSequence) ("READ " + str + '\n'));
        if (s()) {
            this.w.submit(this.x);
        }
        return new e(this, str, dVar.e, inputStreamArr, dVar.b, null);
    }

    public final boolean s() {
        int i = this.u;
        return i >= 2000 && i >= this.t.size();
    }

    public final void u() throws IOException {
        o(this.m);
        Iterator it = this.t.values().iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            int i = 0;
            if (dVar.d == null) {
                while (i < this.q) {
                    this.r += dVar.b[i];
                    i++;
                }
            } else {
                dVar.d = null;
                while (i < this.q) {
                    o(dVar.j(i));
                    o(dVar.k(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    public final void v() {
        b53 b53Var = new b53(new FileInputStream(this.e), il3.a);
        try {
            String strD = b53Var.d();
            String strD2 = b53Var.d();
            String strD3 = b53Var.d();
            String strD4 = b53Var.d();
            String strD5 = b53Var.d();
            if (!"libcore.io.DiskLruCache".equals(strD) || !"1".equals(strD2) || !Integer.toString(this.o).equals(strD3) || !Integer.toString(this.q).equals(strD4) || !"".equals(strD5)) {
                throw new IOException("unexpected journal header: [" + strD + ", " + strD2 + ", " + strD4 + ", " + strD5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    w(b53Var.d());
                    i++;
                } catch (EOFException unused) {
                    this.u = i - this.t.size();
                    il3.a(b53Var);
                    return;
                }
            }
        } catch (Throwable th) {
            il3.a(b53Var);
            throw th;
        }
    }

    public final void w(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            qy1.a("unexpected journal line: ".concat(str));
            return;
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.t.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        d dVar = (d) this.t.get(strSubstring);
        a aVar = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, aVar);
            this.t.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.c = true;
            dVar.d = null;
            dVar.n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.d = new c(this, dVar, aVar);
        } else {
            if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
                return;
            }
            qy1.a("unexpected journal line: ".concat(str));
        }
    }

    public final synchronized void x() {
        try {
            Writer writer = this.s;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.m), il3.a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.o));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.q));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.t.values()) {
                    if (dVar.d != null) {
                        bufferedWriter.write("DIRTY " + dVar.a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.a + dVar.l() + '\n');
                    }
                }
                bufferedWriter.close();
                if (this.e.exists()) {
                    d0(this.e, this.n, true);
                }
                d0(this.m, this.e, false);
                this.n.delete();
                this.s = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.e, true), il3.a));
            } catch (Throwable th) {
                bufferedWriter.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class c {
        public final d a;
        public final boolean[] b;
        public boolean c;
        public boolean d;

        public c(d dVar) {
            this.a = dVar;
            this.b = dVar.c ? null : new boolean[pj0.this.q];
        }

        public void a() {
            pj0.this.m(this, false);
        }

        public void e() {
            boolean z = this.c;
            pj0 pj0Var = pj0.this;
            if (z) {
                pj0Var.m(this, false);
                pj0.this.Y(this.a.a);
            } else {
                pj0Var.m(this, true);
            }
            this.d = true;
        }

        public OutputStream f(int i) {
            FileOutputStream fileOutputStream;
            a aVar;
            synchronized (pj0.this) {
                try {
                    if (this.a.d != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.a.c) {
                        this.b[i] = true;
                    }
                    File fileK = this.a.k(i);
                    try {
                        fileOutputStream = new FileOutputStream(fileK);
                    } catch (FileNotFoundException unused) {
                        pj0.this.c.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(fileK);
                        } catch (FileNotFoundException unused2) {
                            return pj0.z;
                        }
                    }
                    aVar = new a(this, fileOutputStream, null);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return aVar;
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a extends FilterOutputStream {
            public a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    c.this.c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    c.this.c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i) {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    c.this.c = true;
                }
            }

            public /* synthetic */ a(c cVar, OutputStream outputStream, a aVar) {
                this(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    c.this.c = true;
                }
            }
        }

        public /* synthetic */ c(pj0 pj0Var, d dVar, a aVar) {
            this(dVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class e implements Closeable {
        public final String c;
        public final long e;
        public final InputStream[] m;
        public final long[] n;

        public e(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.c = str;
            this.e = j;
            this.m = inputStreamArr;
            this.n = jArr;
        }

        public InputStream a(int i) {
            return this.m[i];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.m) {
                il3.a(inputStream);
            }
        }

        public /* synthetic */ e(pj0 pj0Var, String str, long j, InputStream[] inputStreamArr, long[] jArr, a aVar) {
            this(str, j, inputStreamArr, jArr);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class d {
        public final String a;
        public final long[] b;
        public boolean c;
        public c d;
        public long e;

        public d(String str) {
            this.a = str;
            this.b = new long[pj0.this.q];
        }

        public File j(int i) {
            return new File(pj0.this.c, this.a + "." + i);
        }

        public File k(int i) {
            return new File(pj0.this.c, this.a + "." + i + ".tmp");
        }

        public String l() {
            StringBuilder sb = new StringBuilder();
            for (long j : this.b) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        public final IOException m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public final void n(String[] strArr) throws IOException {
            if (strArr.length != pj0.this.q) {
                throw m(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.b[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw m(strArr);
                }
            }
        }

        public /* synthetic */ d(pj0 pj0Var, String str, a aVar) {
            this(str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b extends OutputStream {
        @Override // java.io.OutputStream
        public void write(int i) {
        }
    }
}
