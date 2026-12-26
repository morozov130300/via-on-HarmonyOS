package defpackage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class u22 implements xa {
    public final l42 a;
    public final byte[] b;

    public u22(l42 l42Var, byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            py1.a("key cannot be empty");
            throw null;
        }
        this.a = l42Var;
        this.b = bArr;
    }

    @Override // defpackage.xa
    public List a(ya yaVar) {
        File fileA = yaVar.a("pass.csv");
        File fileA2 = yaVar.a("pass.enc");
        if (fileA == null || fileA2 == null) {
            return Collections.EMPTY_LIST;
        }
        List listN = this.a.n();
        try {
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileA)));
                try {
                    x42.b(bufferedWriter, listN);
                    bufferedWriter.close();
                    if (!dw0.h(this.b, fileA, fileA2)) {
                        if (fileA.exists() && !fileA.delete()) {
                            he3.i("Watch out", new Object[0]);
                        }
                        return Collections.EMPTY_LIST;
                    }
                    List listSingletonList = Collections.singletonList(new ra(fileA2));
                    if (fileA.exists() && !fileA.delete()) {
                        he3.i("Watch out", new Object[0]);
                    }
                    return listSingletonList;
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
                if (fileA.exists() && !fileA.delete()) {
                    he3.i("Watch out", new Object[0]);
                }
            }
        } catch (Throwable th3) {
            if (fileA.exists() && !fileA.delete()) {
                he3.i("Watch out", new Object[0]);
            }
            throw th3;
        }
    }

    @Override // defpackage.xa
    public void b(ya yaVar, int i) {
        try {
            c(yaVar);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to restore passwords", e);
        }
    }

    public boolean c(ya yaVar) {
        File fileA = yaVar.a("pass.csv");
        File fileA2 = yaVar.a("pass.enc");
        if (fileA == null || fileA2 == null || !fileA2.exists()) {
            return true;
        }
        try {
            if (!dw0.c(this.b, fileA2, fileA)) {
                if (fileA.exists() && !fileA.delete()) {
                    he3.i("Watch out", new Object[0]);
                }
                return false;
            }
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(fileA)));
                try {
                    List listA = x42.a(bufferedReader);
                    if (listA == null) {
                        throw new IOException("Invalid password CSV");
                    }
                    if (!listA.isEmpty() && !this.a.i(listA)) {
                        throw new IOException("Failed to save restored passwords");
                    }
                    bufferedReader.close();
                    if (!fileA.delete()) {
                        he3.i("Watch out", new Object[0]);
                    }
                    return true;
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (RuntimeException e) {
                throw new IOException("Failed to restore passwords", e);
            }
        } catch (Throwable th3) {
            if (!fileA.delete()) {
                he3.i("Watch out", new Object[0]);
            }
            throw th3;
        }
    }
}
