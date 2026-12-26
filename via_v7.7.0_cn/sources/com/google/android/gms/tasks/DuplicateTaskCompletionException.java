package com.google.android.gms.tasks;

import defpackage.xb3;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    public DuplicateTaskCompletionException(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException of(xb3 xb3Var) {
        String strConcat;
        if (!xb3Var.j()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excG = xb3Var.g();
        if (excG != null) {
            strConcat = "failure";
        } else if (xb3Var.k()) {
            strConcat = "result ".concat(String.valueOf(xb3Var.h()));
        } else {
            strConcat = xb3Var.i() ? "cancellation" : "unknown issue";
        }
        return new DuplicateTaskCompletionException("Complete with: ".concat(strConcat), excG);
    }
}
