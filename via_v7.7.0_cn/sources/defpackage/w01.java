package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.io.FileWriter;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class w01 extends he3.b {
    public final String c;
    public final int d;
    public final Handler b = new Handler(Looper.getMainLooper());
    public final Executor e = Executors.newSingleThreadExecutor();
    public final List f = new ArrayList();

    public w01(String str, int i) {
        this.c = str;
        this.d = i;
    }

    public static /* synthetic */ void r(w01 w01Var, List list) {
        w01Var.getClass();
        try {
            FileWriter fileWriter = new FileWriter(w01Var.c, true);
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    fileWriter.append((CharSequence) it.next());
                    fileWriter.append('\n');
                }
                fileWriter.flush();
                fileWriter.close();
            } catch (Throwable th) {
                try {
                    fileWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // he3.b
    public void l(int i, String str, String str2, Throwable th) {
        if (i < this.d) {
            return;
        }
        s(u(i, str, str2));
    }

    public final void s(String str) {
        if (str == null) {
            return;
        }
        this.f.add(str);
        this.b.removeCallbacksAndMessages(null);
        this.b.postDelayed(new Runnable() { // from class: u01
            @Override // java.lang.Runnable
            public final void run() {
                this.c.t();
            }
        }, 300L);
    }

    public final void t() {
        final ArrayList arrayList = new ArrayList(this.f);
        this.f.clear();
        this.e.execute(new Runnable() { // from class: v01
            @Override // java.lang.Runnable
            public final void run() {
                w01.r(this.c, arrayList);
            }
        });
    }

    public final String u(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder("[");
        sb.append(new Timestamp(System.currentTimeMillis()));
        sb.append("] ");
        sb.append(v(i));
        sb.append('/');
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append('(');
        sb.append(Thread.currentThread());
        sb.append("): ");
        sb.append(str2);
        return sb.toString();
    }

    public final String v(int i) {
        if (i == 2) {
            return "V";
        }
        if (i == 4) {
            return "I";
        }
        if (i == 5) {
            return "W";
        }
        if (i != 6) {
            return i != 7 ? "D" : "WTF";
        }
        return "E";
    }

    public String w() {
        return this.c;
    }
}
