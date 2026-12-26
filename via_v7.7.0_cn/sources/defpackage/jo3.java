package defpackage;

import com.tuyafeng.wormhole.SyncData;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class jo3 implements no3 {
    public final File a;
    public final File b;
    public final ao3 c;
    public final String d;
    public final Map e = new HashMap();
    public yn3 f;

    public jo3(ao3 ao3Var, String str) {
        this.c = ao3Var;
        File file = new File(str);
        this.a = file;
        File file2 = new File(file.getParentFile(), "timestamp.txt");
        this.b = file2;
        this.d = mo3.a.f(ao3Var.k());
        if (file2.isFile()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file2));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            bufferedReader.close();
                            return;
                        } else if (!line.isEmpty()) {
                            try {
                                JSONObject jSONObject = new JSONObject(line);
                                this.e.put(jSONObject.getString("name"), Long.valueOf(jSONObject.getLong("synced")));
                            } catch (JSONException e) {
                                he3.j(e);
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                    he3.j(e);
                }
            } catch (IOException e2) {
                he3.j(e2);
            }
        }
    }

    @Override // defpackage.no3
    public String a(String str) throws IOException {
        if (!t11.L(this.a)) {
            qy1.a("Cannot create temp directory");
            return null;
        }
        String strF = yv0.f(str);
        return new File(this.a, strF + "-0").getPath();
    }

    @Override // defpackage.no3
    public String b(String str) {
        String strSubstring = str.substring(str.lastIndexOf(47) + 1, str.lastIndexOf(46));
        String str2 = this.c.j() + "\n" + this.c.f() + "\n" + str;
        return new File(this.a.getParentFile(), strSubstring + "-" + yv0.f(str2) + ".json").getPath();
    }

    public synchronized yn3 c() {
        yn3 yn3VarE;
        try {
            yn3VarE = this.f;
            if (yn3VarE == null) {
                if (this.c.a()) {
                    throw new IOException("Incomplete WebDAV configuration");
                }
                yn3VarE = mo3.a.e(this.c.c(), this.c.f(), this.c.d(), this.c.g(), this.c.h());
                this.f = yn3VarE;
            }
        } catch (Throwable th) {
            throw th;
        }
        return yn3VarE;
    }

    public String d() {
        return this.d;
    }

    public long e(String str) {
        Long l = (Long) this.e.get(str);
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }

    public void f(List list) {
        if (list.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SyncData syncData = (SyncData) it.next();
            this.e.put(this.d + syncData.getFileName(), Long.valueOf(jCurrentTimeMillis));
        }
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(this.b));
            try {
                for (Map.Entry entry : this.e.entrySet()) {
                    bufferedWriter.write(new JSONObject().put("name", entry.getKey()).put("synced", entry.getValue()).toString());
                    bufferedWriter.newLine();
                }
                bufferedWriter.close();
            } catch (Throwable th) {
                try {
                    bufferedWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException | JSONException e) {
            he3.j(e);
        }
    }

    public void g() {
        this.e.clear();
        if (this.b.exists() && !this.b.delete()) {
            try {
                FileWriter fileWriter = new FileWriter(this.b);
                try {
                    fileWriter.write("");
                    fileWriter.close();
                } catch (Throwable th) {
                    try {
                        fileWriter.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                he3.j(e);
            }
        }
        if (t11.f(this.a)) {
            return;
        }
        he3.i("Failed to clear WebDAV cache", new Object[0]);
    }
}
