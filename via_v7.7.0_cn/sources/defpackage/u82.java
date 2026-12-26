package defpackage;

import android.graphics.Rect;
import android.util.Log;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class u82 {
    public static final String a = "u82";

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Comparator {
        public final /* synthetic */ v23 c;

        public a(v23 v23Var) {
            this.c = v23Var;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(v23 v23Var, v23 v23Var2) {
            return Float.compare(u82.this.c(v23Var2, this.c), u82.this.c(v23Var, this.c));
        }
    }

    public List a(List list, v23 v23Var) {
        if (v23Var == null) {
            return list;
        }
        Collections.sort(list, new a(v23Var));
        return list;
    }

    public v23 b(List list, v23 v23Var) {
        List listA = a(list, v23Var);
        String str = a;
        Log.i(str, "Viewfinder size: " + v23Var);
        Log.i(str, "Preview in order of preference: " + listA);
        return (v23) listA.get(0);
    }

    public abstract float c(v23 v23Var, v23 v23Var2);

    public abstract Rect d(v23 v23Var, v23 v23Var2);
}
