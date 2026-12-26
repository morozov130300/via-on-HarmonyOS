package defpackage;

import com.tuyafeng.blocker.utils.FilterUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class v90 implements vt1 {
    public static final String c = "v90";
    public final String a;
    public List b;

    public v90(String str) {
        this.a = str;
    }

    @Override // defpackage.vt1
    public List a() {
        List listS = FilterUtils.s(this.a);
        this.b = listS;
        return listS;
    }

    @Override // defpackage.vt1
    public String b() throws Throwable {
        String line;
        File fileI = i();
        if (fileI == null || !fileI.exists()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                BufferedReader bufferedReader3 = new BufferedReader(new InputStreamReader(new FileInputStream(fileI)));
                try {
                    String property = System.getProperty("line.separator");
                    while (true) {
                        line = bufferedReader3.readLine();
                        if (line == null) {
                            break;
                        }
                        String strTrim = line.trim();
                        if (!strTrim.isEmpty() && strTrim.charAt(0) != '!') {
                            sb.append(strTrim);
                            sb.append(property);
                        }
                    }
                    h(bufferedReader3);
                    bufferedReader = line;
                } catch (Exception e) {
                    e = e;
                    bufferedReader2 = bufferedReader3;
                    de.f(c, e);
                    h(bufferedReader2);
                    bufferedReader = bufferedReader2;
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader3;
                    h(bufferedReader);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        return sb.toString();
    }

    @Override // defpackage.vt1
    public x11 c(String str) throws Throwable {
        File fileI;
        x11 x11VarW;
        BufferedWriter bufferedWriter;
        String str2 = c;
        de.a(str2, "remove filter: " + str);
        Closeable closeable = null;
        if (str == null || str.isEmpty() || str.charAt(0) == '!' || (fileI = i()) == null || (x11VarW = FilterUtils.w(str)) == null) {
            de.a(str2, "The raw is not a valid filter, raw: " + str);
            return null;
        }
        List listA = this.b;
        if (listA == null) {
            listA = a();
            this.b = listA;
        }
        if (!listA.remove(x11VarW)) {
            de.a(str2, "the filter is not in list, raw: ".concat(str));
            return null;
        }
        File file = new File(fileI.getParent(), "." + fileI.getName());
        de.a(str2, "remove raw from file, raw: ".concat(str));
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(fileI)));
            try {
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file)));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        String strTrim = line.trim();
                        if (!strTrim.equals(str) && !strTrim.isEmpty()) {
                            bufferedWriter.write(strTrim);
                            bufferedWriter.newLine();
                        }
                    } catch (IOException e) {
                        e = e;
                        closeable = bufferedReader;
                        try {
                            de.f(c, e);
                            h(closeable);
                        } catch (Throwable th) {
                            th = th;
                            h(closeable);
                            h(bufferedWriter);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        closeable = bufferedReader;
                        h(closeable);
                        h(bufferedWriter);
                        throw th;
                    }
                }
                file.renameTo(fileI);
                h(bufferedReader);
            } catch (IOException e2) {
                e = e2;
                bufferedWriter = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedWriter = null;
            }
        } catch (IOException e3) {
            e = e3;
            bufferedWriter = null;
        } catch (Throwable th4) {
            th = th4;
            bufferedWriter = null;
        }
        h(bufferedWriter);
        return x11VarW;
    }

    @Override // defpackage.vt1
    public x11 d(String str) throws Throwable {
        File fileI;
        x11 x11VarW;
        String str2 = c;
        de.a(str2, "add filter: " + str);
        Closeable closeable = null;
        if (str == null || str.isEmpty() || str.charAt(0) == '!' || (fileI = i()) == null || (x11VarW = FilterUtils.w(str)) == null) {
            de.a(str2, "The raw is not a valid filter, raw: " + str);
            return null;
        }
        List listA = this.b;
        if (listA == null) {
            listA = a();
            this.b = listA;
        }
        if (listA.contains(x11VarW)) {
            de.a(str2, "the filter is already in list, raw: ".concat(str));
            return null;
        }
        this.b.add(x11VarW);
        de.a(str2, "write raw to file, raw: ".concat(str));
        try {
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileI, true)));
                try {
                    bufferedWriter.newLine();
                    bufferedWriter.write(str);
                    bufferedWriter.flush();
                    h(bufferedWriter);
                    return x11VarW;
                } catch (IOException e) {
                    e = e;
                    closeable = bufferedWriter;
                    de.f(c, e);
                    h(closeable);
                    return x11VarW;
                } catch (Throwable th) {
                    th = th;
                    closeable = bufferedWriter;
                    h(closeable);
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // defpackage.vt1
    public String e() {
        return this.a;
    }

    @Override // defpackage.vt1
    public boolean g(String str) {
        File fileI = i();
        if (fileI == null) {
            return false;
        }
        if (str == null) {
            return !fileI.exists() || fileI.delete();
        }
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileI, false)));
            try {
                bufferedWriter.write(str);
                bufferedWriter.close();
                return true;
            } catch (Throwable th) {
                try {
                    bufferedWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            de.f(c, e);
            return false;
        }
    }

    public final void h(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e) {
            de.d(c, e.getMessage());
        }
    }

    public final File i() {
        String str = this.a;
        if (str == null || str.isEmpty()) {
            return null;
        }
        File file = new File(this.a);
        if (file.getParentFile() == null || file.getParentFile().exists() || file.getParentFile().mkdirs()) {
            return file;
        }
        return null;
    }

    @Override // defpackage.vt1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public ah2 f(String str) {
        ah2 ah2VarI;
        if (str == null || str.isEmpty() || (ah2VarI = ah2.i(str)) == null || !this.b.contains(ah2VarI)) {
            return null;
        }
        return ah2VarI;
    }
}
