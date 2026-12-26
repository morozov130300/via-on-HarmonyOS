package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class lz extends kz {
    public static final Collection g(Object[] objArr) {
        objArr.getClass();
        return new s6(objArr, false);
    }

    public static List h() {
        return EmptyList.INSTANCE;
    }

    public static qh1 i(Collection collection) {
        collection.getClass();
        return new qh1(0, collection.size() - 1);
    }

    public static int j(List list) {
        list.getClass();
        return list.size() - 1;
    }

    public static List k(Object... objArr) {
        objArr.getClass();
        return objArr.length > 0 ? b7.c(objArr) : h();
    }

    public static List l(Object... objArr) {
        objArr.getClass();
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new s6(objArr, true));
    }

    public static final List m(List list) {
        list.getClass();
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : kz.e(list.get(0));
        }
        return h();
    }

    public static void n() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
