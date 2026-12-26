package defpackage;

import java.util.Collections;
import java.util.Set;
import kotlin.collections.builders.SetBuilder;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class hw2 {
    public static Set a(Set set) {
        set.getClass();
        return ((SetBuilder) set).build();
    }

    public static Set b(int i) {
        return new SetBuilder(i);
    }

    public static final Set c(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        setSingleton.getClass();
        return setSingleton;
    }
}
