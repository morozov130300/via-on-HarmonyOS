package defpackage;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class b21 implements d21 {
    public final String a;
    public boolean c = false;
    public List b = new ArrayList();

    public b21(String str) {
        this.a = str;
    }

    @Override // defpackage.d21
    public boolean a(List list) throws Throwable {
        if (!this.a.isEmpty() && !new File(this.a).isDirectory()) {
            List listC = c();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c21 c21Var = (c21) it.next();
                if (!listC.contains(c21Var)) {
                    c21 c21Var2 = new c21(c21Var);
                    c21Var2.k(i73.a(this.a));
                    c21Var2.n(0);
                    listC.add(c21Var2);
                }
            }
            if (listC.size() > this.b.size() && b(listC)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.d21
    public boolean b(List list) {
        if (!this.a.isEmpty()) {
            File file = new File(this.a);
            if (!file.isDirectory()) {
                List listD = d(list);
                try {
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file)));
                    try {
                        Iterator it = listD.iterator();
                        while (it.hasNext()) {
                            bufferedWriter.write(((c21) it.next()).q());
                            bufferedWriter.newLine();
                        }
                        bufferedWriter.close();
                        this.b = listD;
                        this.c = true;
                        return true;
                    } catch (Throwable th) {
                        try {
                            bufferedWriter.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (IOException unused) {
                }
            }
        }
        return false;
    }

    @Override // defpackage.d21
    public List c() throws Throwable {
        if (!this.c) {
            f();
            this.c = true;
        }
        return d(this.b);
    }

    public final List d(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new c21((c21) it.next()));
        }
        return arrayList;
    }

    @Override // defpackage.d21
    public boolean e() {
        if (this.a.isEmpty()) {
            return true;
        }
        File file = new File(this.a);
        return file.isDirectory() || !file.exists();
    }

    public final void f() throws Throwable {
        c21 c21VarI;
        if (this.a.isEmpty()) {
            return;
        }
        File file = new File(this.a);
        if (file.isDirectory() || !file.exists()) {
            return;
        }
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                    try {
                        ArrayList arrayList = new ArrayList();
                        while (true) {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                this.b.clear();
                                this.b.addAll(arrayList);
                                bufferedReader2.close();
                                return;
                            } else if (!line.isEmpty() && (c21VarI = c21.i(line)) != null) {
                                if (TextUtils.isEmpty(c21VarI.c())) {
                                    c21VarI.k(i73.a(this.a));
                                }
                                arrayList.add(c21VarI);
                            }
                        }
                    } catch (IOException e) {
                        e = e;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Exception unused) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Exception unused2) {
        }
    }
}
