package androidx.lifecycle;

import defpackage.ql1;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class SavedStateHandleAttacher implements d {
    public final SavedStateHandlesProvider c;

    public SavedStateHandleAttacher(SavedStateHandlesProvider savedStateHandlesProvider) {
        savedStateHandlesProvider.getClass();
        this.c = savedStateHandlesProvider;
    }

    @Override // androidx.lifecycle.d
    public void b(ql1 ql1Var, Lifecycle.Event event) {
        ql1Var.getClass();
        event.getClass();
        if (event == Lifecycle.Event.ON_CREATE) {
            ql1Var.e0().c(this);
            this.c.d();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + event).toString());
        }
    }
}
