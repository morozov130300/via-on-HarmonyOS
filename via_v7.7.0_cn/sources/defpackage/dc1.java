package defpackage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class dc1 implements xa {
    public final lk a;

    public dc1(lk lkVar) {
        this.a = lkVar;
    }

    @Override // defpackage.xa
    public List a(ya yaVar) {
        File fileA = yaVar.a("history.txt");
        if (fileA == null) {
            return Collections.EMPTY_LIST;
        }
        List<xc1> listO = this.a.o();
        if (listO.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(fileA));
            try {
                for (xc1 xc1Var : listO) {
                    bufferedWriter.write(sa.a.h(xc1Var.g(), xc1Var.e(), xc1Var.f()));
                    bufferedWriter.newLine();
                }
                bufferedWriter.flush();
                arrayList.add(new ra(fileA));
                bufferedWriter.close();
                return arrayList;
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
            return arrayList;
        }
    }

    @Override // defpackage.xa
    public void b(ya yaVar, int i) {
        File fileA = yaVar.a("history.txt");
        if (fileA == null || !fileA.isFile()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(fileA));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    ta taVarD = sa.a.d(line);
                    if (taVarD != null) {
                        xc1 xc1Var = new xc1(taVarD.b(), taVarD.a());
                        xc1Var.p(taVarD.c());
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
                he3.j(e);
            }
            if (!arrayList.isEmpty()) {
                if (i == 1) {
                    this.a.s();
                }
                this.a.t(arrayList);
            }
            xh3.e().m(true);
            bufferedReader.close();
        } catch (IOException e) {
            he3.j(e);
        }
    }
}
