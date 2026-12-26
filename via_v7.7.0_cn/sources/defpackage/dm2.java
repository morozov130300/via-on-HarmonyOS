package defpackage;

import android.os.FileObserver;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class dm2 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends FileObserver {
        public final /* synthetic */ Set a;
        public final /* synthetic */ nw1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, int i, Set set, nw1 nw1Var) {
            super(str, i);
            this.a = set;
            this.b = nw1Var;
        }

        @Override // android.os.FileObserver
        public void onEvent(int i, String str) {
            if (str == null || !this.a.contains(str)) {
                return;
            }
            this.b.onNext(Boolean.TRUE);
        }
    }

    public static /* synthetic */ void a(List list, nw1 nw1Var) {
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        File file = null;
        while (it.hasNext()) {
            String strB = ((yl2) it.next()).b();
            if (strB != null && !strB.isEmpty()) {
                File file2 = new File(strB);
                File parentFile = file2.getParentFile();
                hashSet.add(file2.getName());
                file = parentFile;
            }
        }
        if (file == null) {
            nw1Var.onComplete();
            return;
        }
        if (!file.isDirectory() && !file.mkdirs() && !file.isDirectory()) {
            nw1Var.onError(new IOException("Cannot watch script dependency directory"));
            return;
        }
        nw1 nw1VarSerialize = nw1Var.serialize();
        final a aVar = new a(file.getAbsolutePath(), 704, hashSet, nw1VarSerialize);
        nw1Var.setCancellable(new tw() { // from class: cm2
            @Override // defpackage.tw
            public final void cancel() {
                aVar.stopWatching();
            }
        });
        aVar.startWatching();
        if (nw1Var.isDisposed()) {
            aVar.stopWatching();
        } else {
            nw1VarSerialize.onNext(Boolean.TRUE);
        }
    }

    public static iw1 c(final List list) {
        return iw1.g(new xw1() { // from class: am2
            @Override // defpackage.xw1
            public final void a(nw1 nw1Var) {
                dm2.a(list, nw1Var);
            }
        }).I(tk2.c()).E(tk2.c()).C(new n71() { // from class: bm2
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return dm2.d(list);
            }
        }).j();
    }

    public static List d(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            yl2 yl2Var = (yl2) it.next();
            arrayList.add(yl2.a(yl2Var.d(), yl2Var.b()));
        }
        return arrayList;
    }
}
