package com.google.android.gms.internal.measurement;

import defpackage.di2;
import defpackage.nf4;
import defpackage.qg4;
import defpackage.uf4;
import defpackage.ug4;
import defpackage.yg4;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class d0 implements qg4 {
    protected int zzb = 0;

    public static void i(Iterable iterable, List list) {
        Charset charset = nf4.a;
        iterable.getClass();
        if (iterable instanceof uf4) {
            List listE = ((uf4) iterable).e();
            uf4 uf4Var = (uf4) list;
            int size = list.size();
            for (Object obj : listE) {
                if (obj == null) {
                    String str = "Element at index " + (uf4Var.size() - size) + " is null.";
                    int size2 = uf4Var.size();
                    while (true) {
                        size2--;
                        if (size2 < size) {
                            di2.a(str);
                            return;
                        }
                        uf4Var.remove(size2);
                    }
                } else if (obj instanceof zzka) {
                    uf4Var.r((zzka) obj);
                } else {
                    uf4Var.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof ug4) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
        }
        int size3 = list.size();
        for (Object obj2 : iterable) {
            if (obj2 == null) {
                String str2 = "Element at index " + (list.size() - size3) + " is null.";
                int size4 = list.size();
                while (true) {
                    size4--;
                    if (size4 < size3) {
                        di2.a(str2);
                        return;
                    }
                    list.remove(size4);
                }
            } else {
                list.add(obj2);
            }
        }
    }

    public abstract int a(yg4 yg4Var);

    public final byte[] j() {
        try {
            int iC = c();
            byte[] bArr = new byte[iC];
            f0 f0VarA = f0.A(bArr, 0, iC);
            h(f0VarA);
            f0VarA.a();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }
}
