package defpackage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class fa2 {
    public final String a;
    public boolean b;
    public boolean c;
    public String d;
    public Set e;
    public int f;

    public fa2(String str) {
        this.a = str;
    }

    public static m22 j(String str) {
        int iIndexOf = str.indexOf(61);
        return iIndexOf < 0 ? new m22(str, null) : new m22(str.substring(0, iIndexOf), str.substring(iIndexOf + 1));
    }

    public static void o(Writer writer, String str, String str2) throws IOException {
        if (str == null) {
            return;
        }
        writer.write(str);
        if (str2 != null) {
            writer.write(61);
            writer.write(str2);
        }
        writer.write("\n");
    }

    public void a(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        Set hashSet = this.e;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.e = hashSet;
        }
        hashSet.add(str);
    }

    public void b() {
        String str;
        File parentFile;
        if (this.f == hashCode() || (str = this.a) == null || str.isEmpty()) {
            return;
        }
        File file = new File(this.a);
        if (!file.isDirectory() || t11.f(file)) {
            if (!file.exists() && (parentFile = file.getParentFile()) != null) {
                if (parentFile.isFile() && !parentFile.delete()) {
                    return;
                }
                if (!parentFile.exists() && !parentFile.mkdirs()) {
                    return;
                }
            }
            this.f = hashCode();
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                try {
                    o(bufferedWriter, "enabled", this.b ? "1" : "0");
                    o(bufferedWriter, "proxyUrl", this.d);
                    o(bufferedWriter, "reverseBypassRules", this.c ? "1" : "0");
                    Set set = this.e;
                    if (set != null) {
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            o(bufferedWriter, "bypassRule", (String) it.next());
                        }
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
            } catch (IOException e) {
                he3.j(e);
            }
        }
    }

    public Set c() {
        return this.e;
    }

    public String d() {
        return this.d;
    }

    public boolean e() {
        String str = this.d;
        return (str == null || str.isEmpty()) ? false : true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            fa2 fa2Var = (fa2) obj;
            if (this.b == fa2Var.b && this.c == fa2Var.c && dw1.a(this.d, fa2Var.d) && dw1.a(this.e, fa2Var.e)) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return this.b;
    }

    public boolean g() {
        return this.f != hashCode();
    }

    public boolean h() {
        return this.c;
    }

    public int hashCode() {
        return dw1.b(Boolean.valueOf(this.b), Boolean.valueOf(this.c), this.d, this.e);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void i() {
        String str = this.a;
        if (str == null || str.isEmpty()) {
            return;
        }
        File file = new File(this.a);
        try {
            if (!file.isFile()) {
                return;
            }
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            bufferedReader.close();
                            this.f = hashCode();
                            return;
                        }
                        String strTrim = line.trim();
                        if (!strTrim.isEmpty()) {
                            m22 m22VarJ = j(strTrim);
                            String str2 = (String) m22VarJ.a;
                            switch (str2.hashCode()) {
                                case -1609594047:
                                    if (str2.equals("enabled")) {
                                        this.b = "1".equals(m22VarJ.b);
                                    }
                                    break;
                                case -985185247:
                                    if (str2.equals("proxyUrl")) {
                                        this.d = (String) m22VarJ.b;
                                    }
                                    break;
                                case -521223164:
                                    if (str2.equals("bypassRule")) {
                                        a((String) m22VarJ.b);
                                    }
                                    break;
                                case 735170733:
                                    if (str2.equals("reverseBypassRules")) {
                                        this.c = "1".equals(m22VarJ.b);
                                    }
                                    break;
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
                }
            } catch (IOException e) {
                he3.j(e);
            }
        } catch (Throwable th3) {
            this.f = hashCode();
            throw th3;
        }
    }

    public void k(String str) {
        if (this.e == null || str.isEmpty()) {
            return;
        }
        this.e.remove(str);
    }

    public void l(boolean z) {
        this.b = z;
    }

    public void m(String str) {
        this.d = str;
    }

    public void n(boolean z) {
        this.c = z;
    }
}
