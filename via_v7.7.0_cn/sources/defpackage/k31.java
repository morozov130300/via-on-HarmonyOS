package defpackage;

import com.google.firebase.concurrent.SequentialExecutor;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class k31 {
    public static Executor a(Executor executor) {
        return new SequentialExecutor(executor);
    }
}
