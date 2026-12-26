package defpackage;

import android.content.Context;
import android.util.Base64;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URI;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ed {
    public static ed f;
    public final File a;
    public final File b;
    public final qn0 c;
    public final ConcurrentMap d = new ConcurrentHashMap();
    public final Set e = Collections.newSetFromMap(new ConcurrentHashMap());

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(File file, String str, long j, int i);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class b implements gd {
        public final Object a;
        public final Object b;
        public final a c;
        public File d;
        public FileOutputStream e;
        public final String f;
        public final id g = new id(this, ed.w(), new y61() { // from class: fd
            @Override // defpackage.y61
            public final Object invoke(Object obj) {
                return this.c.f(((Integer) obj).intValue());
            }
        });
        public String h;

        public b(String str, Object obj, Object obj2, a aVar) {
            this.f = str;
            this.a = obj;
            this.b = obj2;
            this.c = aVar;
        }

        @Override // defpackage.gd
        public boolean a() {
            File[] fileArr = {ed.this.a, ed.this.b};
            for (int i = 0; i < 2; i++) {
                File file = fileArr[i];
                if (file != null) {
                    try {
                        if (file.isDirectory() || file.mkdirs()) {
                            this.d = new File(file, this.f + ".part");
                            this.e = new FileOutputStream(this.d);
                            return true;
                        }
                    } catch (IOException e) {
                        he3.j(e);
                        File file2 = this.d;
                        if (file2 != null) {
                            ed.q(file2);
                        }
                    }
                }
            }
            return false;
        }

        @Override // defpackage.gd
        public boolean b() {
            String strF = this.g.f();
            this.h = strF;
            try {
                if (strF.isEmpty() || this.h.contains("/*") || "application/octet-stream".equals(this.h)) {
                    FileInputStream fileInputStream = new FileInputStream(this.d);
                    try {
                        byte[] bArr = new byte[(int) Math.min(144L, this.g.g())];
                        this.h = fileInputStream.read(bArr) > 0 ? et1.d(bArr) : null;
                        fileInputStream.close();
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                File file = new File(this.d.getParentFile(), this.f);
                if (!this.d.renameTo(file)) {
                    return false;
                }
                this.d = file;
                if (ed.this.d.remove(this.f, this)) {
                    ed.this.e.add(this.d.getAbsolutePath());
                    return true;
                }
                this.g.a(5);
                return false;
            } catch (IOException e) {
                he3.j(e);
                return false;
            }
        }

        @Override // defpackage.gd
        public void c() {
            close();
            File file = this.d;
            if (file != null) {
                ed.q(file);
            }
        }

        @Override // defpackage.gd
        public boolean close() {
            try {
                FileOutputStream fileOutputStream = this.e;
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                this.e = null;
                return true;
            } catch (IOException e) {
                he3.j(e);
                return false;
            }
        }

        @Override // defpackage.gd
        public boolean d() {
            try {
                this.e.getFD().sync();
                return true;
            } catch (IOException e) {
                he3.j(e);
                return false;
            }
        }

        public final uh3 f(int i) {
            ed.this.d.remove(this.f, this);
            a aVar = this.c;
            if (i == 0) {
                aVar.a(this.d, this.h, this.g.g(), 0);
            } else {
                aVar.a(null, null, 0L, i);
            }
            return uh3.a;
        }

        @Override // defpackage.gd
        public long length() {
            return this.d.length();
        }
    }

    public ed(File file, File file2, qn0 qn0Var) {
        this.a = file;
        this.b = file2;
        this.c = qn0Var;
    }

    public static /* synthetic */ void a(ed edVar, rl0 rl0Var, int i, int i2) {
        if (ql0.e(i2)) {
            edVar.z(rl0Var.t());
        }
    }

    public static /* synthetic */ Boolean b(b bVar, byte[] bArr) {
        try {
            bVar.e.write(bArr);
            return Boolean.TRUE;
        } catch (IOException e) {
            he3.j(e);
            return Boolean.FALSE;
        }
    }

    public static /* synthetic */ void c(ed edVar, Map.Entry entry, b bVar) {
        edVar.getClass();
        edVar.r((String) entry.getKey(), bVar, 5);
    }

    public static /* synthetic */ void d(ed edVar, String str, File file) {
        for (rl0 rl0Var : edVar.c.a()) {
            if (str.equals(rl0Var.t()) && !ql0.e(rl0Var.q())) {
                return;
            }
        }
        q(file);
    }

    public static void q(File file) {
        if (!file.exists() || file.delete()) {
            return;
        }
        he3.i("Cannot delete blob temporary file", new Object[0]);
    }

    public static synchronized ed v(Context context) {
        try {
            if (f == null) {
                File externalCacheDir = context.getExternalCacheDir();
                y93 y93VarQ = y93.q(context);
                final ed edVar = new ed(externalCacheDir == null ? null : new File(externalCacheDir, "blob"), new File(context.getCacheDir(), "blob"), y93VarQ);
                f = edVar;
                y93VarQ.d(new sz1() { // from class: yc
                    @Override // defpackage.sz1
                    public final void v(rl0 rl0Var, int i, int i2) {
                        ed.a(this.c, rl0Var, i, i2);
                    }
                });
                qk2 qk2VarC = tk2.c();
                Objects.requireNonNull(edVar);
                qk2VarC.d(new Runnable() { // from class: zc
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.c.o();
                    }
                });
                tk2.c().f(new Runnable() { // from class: ad
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.c.s();
                    }
                }, 15L, 15L, TimeUnit.SECONDS);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f;
    }

    public static long w() {
        return System.nanoTime() / 1000000;
    }

    public void k(String str) {
        if (y(str)) {
            this.e.remove(new File(URI.create(str)).getAbsolutePath());
        }
    }

    public boolean l(String str, long j, String str2) {
        final b bVar;
        boolean z = false;
        if (str2 != null) {
            try {
                if (str2.length() <= 87384) {
                    final byte[] bArrDecode = Base64.decode(str2, 2);
                    if (str == null || (bVar = (b) this.d.get(str)) == null) {
                        return false;
                    }
                    synchronized (bVar) {
                        try {
                            if (this.d.get(str) == bVar && bVar.g.c(j, bArrDecode.length, w(), new w61() { // from class: dd
                                @Override // defpackage.w61
                                public final Object invoke() {
                                    return ed.b(bVar, bArrDecode);
                                }
                            })) {
                                z = true;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return z;
                }
            } catch (IllegalArgumentException e) {
                he3.k(e, "Cannot decode blob chunk", new Object[0]);
                t(str, 7);
                return false;
            }
        }
        throw new IllegalArgumentException("Invalid blob chunk");
    }

    public boolean m(String str, long j, String str2) {
        b bVar;
        boolean z = false;
        if (str == null || (bVar = (b) this.d.get(str)) == null) {
            return false;
        }
        synchronized (bVar) {
            try {
                if (this.d.get(str) == bVar && bVar.g.b(j, str2, w())) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public void n(Object obj) {
        for (final Map.Entry entry : this.d.entrySet()) {
            final b bVar = (b) entry.getValue();
            if (bVar.a == obj || bVar.b == obj) {
                if (this.d.remove(entry.getKey(), bVar)) {
                    tk2.c().d(new Runnable() { // from class: bd
                        @Override // java.lang.Runnable
                        public final void run() {
                            ed.c(this.c, entry, bVar);
                        }
                    });
                }
            }
        }
    }

    public void o() {
        HashSet hashSet = new HashSet(this.e);
        for (rl0 rl0Var : this.c.a()) {
            if (y(rl0Var.t()) && !ql0.e(rl0Var.q())) {
                hashSet.add(new File(URI.create(rl0Var.t())).getAbsolutePath());
            }
        }
        File[] fileArr = {this.a, this.b};
        for (int i = 0; i < 2; i++) {
            File file = fileArr[i];
            File[] fileArrListFiles = file == null ? null : file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    String name = file2.getName();
                    if (!this.d.containsKey(name.endsWith(".part") ? name.substring(0, name.length() - 5) : name) && !hashSet.contains(file2.getAbsolutePath()) && (name.endsWith(".part") || System.currentTimeMillis() - file2.lastModified() > 86400000)) {
                        q(file2);
                    }
                }
            }
        }
    }

    public String p(Object obj, Object obj2, a aVar) {
        String string = UUID.randomUUID().toString();
        this.d.put(string, new b(string, obj, obj2, aVar));
        return string;
    }

    public final void r(String str, b bVar, int i) {
        synchronized (bVar) {
            bVar.g.a(i);
        }
    }

    public void s() {
        long jW = w();
        Iterator it = this.d.entrySet().iterator();
        while (it.hasNext()) {
            b bVar = (b) ((Map.Entry) it.next()).getValue();
            synchronized (bVar) {
                bVar.g.d(jW);
            }
        }
    }

    public void t(String str, int i) {
        b bVar;
        if (str == null || (bVar = (b) this.d.remove(str)) == null) {
            return;
        }
        r(str, bVar, i);
    }

    public boolean u(String str) {
        b bVar;
        boolean z = false;
        if (str == null || (bVar = (b) this.d.get(str)) == null) {
            return false;
        }
        synchronized (bVar) {
            try {
                if (this.d.get(str) == bVar && bVar.g.e()) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public boolean x(JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("id");
        try {
            String string2 = jSONObject.getString("event");
            switch (string2.hashCode()) {
                case -1274442605:
                    if (string2.equals("finish")) {
                        return u(string);
                    }
                    return false;
                case 92611376:
                    if (string2.equals("abort")) {
                        int i = -1;
                        int iOptInt = jSONObject.optInt("errorCode", -1);
                        if (iOptInt >= 1 && iOptInt <= 7) {
                            i = iOptInt;
                        }
                        t(string, i);
                        return true;
                    }
                    return false;
                case 93616297:
                    if (string2.equals("begin")) {
                        return m(string, jSONObject.getLong("size"), jSONObject.optString("mimeType"));
                    }
                    return false;
                case 94642797:
                    if (string2.equals("chunk")) {
                        return l(string, jSONObject.getLong("offset"), jSONObject.getString("data"));
                    }
                    return false;
                default:
                    return false;
            }
        } catch (JSONException unused) {
            t(string, 7);
            return false;
        }
    }

    public boolean y(String str) {
        File file;
        if (str != null && str.startsWith("file:")) {
            try {
                File absoluteFile = new File(URI.create(str).normalize()).getAbsoluteFile();
                File parentFile = absoluteFile.getParentFile();
                if ((this.b.getAbsoluteFile().equals(parentFile) || ((file = this.a) != null && file.getAbsoluteFile().equals(parentFile))) && UUID.fromString(absoluteFile.getName()).toString().equals(absoluteFile.getName())) {
                    return true;
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        return false;
    }

    public void z(final String str) {
        if (y(str)) {
            final File file = new File(URI.create(str));
            this.e.remove(file.getAbsolutePath());
            tk2.c().d(new Runnable() { // from class: cd
                @Override // java.lang.Runnable
                public final void run() {
                    ed.d(this.c, str, file);
                }
            });
        }
    }
}
