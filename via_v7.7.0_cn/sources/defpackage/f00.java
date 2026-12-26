package defpackage;

import com.tuyafeng.wormhole.LegacyBackupFormat;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class f00 implements xa {
    public final r82 a;
    public final lk b;
    public final o03 c;
    public final ae d;
    public final tl2 e;
    public final cj f;

    public f00(r82 r82Var, lk lkVar, o03 o03Var, ae aeVar, tl2 tl2Var, cj cjVar) {
        this.a = r82Var;
        this.b = lkVar;
        this.c = o03Var;
        this.d = aeVar;
        this.e = tl2Var;
        this.f = cjVar;
    }

    @Override // defpackage.xa
    public List a(ya yaVar) {
        File fileA = yaVar.a("data-for-older-versions.txt");
        if (fileA == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileA), j20.a));
            try {
                bufferedWriter.write(LegacyBackupFormat.a.s(ic0.a(this.a, this.b, this.c, this.d, this.e, this.f)));
                bufferedWriter.flush();
                arrayList.add(new ra(fileA));
                bufferedWriter.close();
                return arrayList;
            } catch (Throwable th) {
                try {
                    bufferedWriter.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (Exception e) {
            he3.j(e);
            return arrayList;
        }
    }

    @Override // defpackage.xa
    public void b(ya yaVar, int i) {
    }
}
