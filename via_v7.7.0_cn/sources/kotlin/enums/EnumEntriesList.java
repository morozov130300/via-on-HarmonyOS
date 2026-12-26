package kotlin.enums;

import defpackage.c7;
import defpackage.iw0;
import defpackage.t;
import java.io.Serializable;
import java.lang.Enum;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
final class EnumEntriesList<T extends Enum<T>> extends t implements iw0, Serializable {
    private final T[] entries;

    public EnumEntriesList(T[] tArr) {
        tArr.getClass();
        this.entries = tArr;
    }

    private final Object writeReplace() {
        return new EnumEntriesSerializationProxy(this.entries);
    }

    public boolean contains(T t) {
        t.getClass();
        return ((Enum) c7.s(this.entries, t.ordinal())) == t;
    }

    @Override // defpackage.t, java.util.List
    public T get(int i) {
        t.Companion.b(i, this.entries.length);
        return this.entries[i];
    }

    @Override // defpackage.q
    public int getSize() {
        return this.entries.length;
    }

    public int indexOf(T t) {
        t.getClass();
        int iOrdinal = t.ordinal();
        if (((Enum) c7.s(this.entries, iOrdinal)) == t) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // defpackage.t, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return lastIndexOf((Enum) obj);
        }
        return -1;
    }

    public int lastIndexOf(T t) {
        t.getClass();
        return indexOf((Object) t);
    }

    @Override // defpackage.t, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return indexOf((Enum) obj);
        }
        return -1;
    }

    @Override // defpackage.q, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return contains((Enum) obj);
        }
        return false;
    }
}
