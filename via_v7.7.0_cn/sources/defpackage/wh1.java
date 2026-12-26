package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import org.ahocorasick.interval.IntervalNode;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class wh1 {
    public IntervalNode a;

    public wh1(List list) {
        this.a = null;
        this.a = new IntervalNode(list);
    }

    public List a(xh1 xh1Var) {
        return this.a.g(xh1Var);
    }

    public List b(List list) {
        Collections.sort(list, new zh1());
        TreeSet treeSet = new TreeSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            xh1 xh1Var = (xh1) it.next();
            if (!treeSet.contains(xh1Var)) {
                treeSet.addAll(a(xh1Var));
            }
        }
        Iterator it2 = treeSet.iterator();
        while (it2.hasNext()) {
            list.remove((xh1) it2.next());
        }
        Collections.sort(list, new yh1());
        return list;
    }
}
