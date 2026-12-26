package defpackage;

import android.database.SQLException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ez0 implements xa {
    public final lk a;
    public final String b;

    public ez0(lk lkVar, String str) {
        this.a = lkVar;
        this.b = str;
    }

    @Override // defpackage.xa
    public List a(ya yaVar) {
        File fileA = yaVar.a("favorites.txt");
        if (fileA == null) {
            return Collections.EMPTY_LIST;
        }
        List<xc1> listH = this.a.h();
        if (listH.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(fileA));
            try {
                for (xc1 xc1Var : listH) {
                    bufferedWriter.write(sa.a.g(xc1Var.g(), xc1Var.e(), xc1Var.d()));
                    bufferedWriter.newLine();
                }
                bufferedWriter.flush();
                arrayList.add(new ra(fileA));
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
        String str = this.b;
        if (str != null && !str.isEmpty()) {
            HashSet hashSet = new HashSet();
            Iterator it = listH.iterator();
            while (it.hasNext()) {
                hashSet.add(if3.l(this.b, ((xc1) it.next()).g()));
            }
            File fileA2 = yaVar.a("icons.zip");
            if (fileA2 != null) {
                try {
                    ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(fileA2));
                    try {
                        Iterator it2 = hashSet.iterator();
                        int i = 0;
                        while (it2.hasNext()) {
                            File file = new File((String) it2.next());
                            if (file.isFile()) {
                                i++;
                                try {
                                    FileInputStream fileInputStream = new FileInputStream(file);
                                    try {
                                        zipOutputStream.putNextEntry(new ZipEntry(file.getName()));
                                        byte[] bArr = new byte[1024];
                                        while (true) {
                                            int i2 = fileInputStream.read(bArr);
                                            if (i2 <= 0) {
                                                break;
                                            }
                                            zipOutputStream.write(bArr, 0, i2);
                                        }
                                        zipOutputStream.closeEntry();
                                        fileInputStream.close();
                                    } catch (Throwable th3) {
                                        try {
                                            fileInputStream.close();
                                        } catch (Throwable th4) {
                                            th3.addSuppressed(th4);
                                        }
                                        throw th3;
                                    }
                                } catch (Exception e2) {
                                    he3.j(e2);
                                }
                            }
                        }
                        if (i > 0) {
                            arrayList.add(new ra(fileA2));
                        }
                        zipOutputStream.close();
                    } catch (Throwable th5) {
                        try {
                            zipOutputStream.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                        throw th5;
                    }
                } catch (IOException e3) {
                    he3.j(e3);
                }
            }
        }
        return arrayList;
    }

    @Override // defpackage.xa
    public void b(ya yaVar, int i) {
        File fileA = yaVar.a("favorites.txt");
        if (fileA == null || !fileA.isFile()) {
            return;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(fileA);
            try {
                c(fileInputStream, i);
                fileInputStream.close();
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (SQLException | IOException e) {
            he3.j(e);
        }
        File fileA2 = yaVar.a("icons.zip");
        if (fileA2 == null || !fileA2.isFile()) {
            return;
        }
        File file = new File(this.b);
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            pr3.b(fileA2.getAbsolutePath(), file.getCanonicalPath());
        } catch (IOException unused) {
            pr3.b(fileA2.getAbsolutePath(), file.getAbsolutePath());
        }
    }

    public void c(InputStream inputStream, int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                qa qaVarC = sa.a.c(line);
                if (qaVarC != null) {
                    xc1 xc1Var = new xc1(qaVarC.c(), qaVarC.b());
                    xc1Var.n(qaVarC.a());
                    arrayList.add(xc1Var);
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
        if (arrayList.size() > 0) {
            boolean z = i == 1;
            if (!z && i == 2) {
                int size = this.a.h().size();
                int size2 = arrayList.size();
                z = size2 > size || size - size2 < size / 2;
            }
            this.a.g(arrayList, z);
        }
        xh3.e().m(true);
        bufferedReader.close();
    }
}
