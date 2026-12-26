package com.tuyafeng.wormhole;

import defpackage.ai1;
import defpackage.io3;
import defpackage.sk1;
import defpackage.w61;
import defpackage.y61;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class BookmarkSync$run$outcome$1 extends FunctionReferenceImpl implements y61 {
    final /* synthetic */ sk1 $base$delegate;
    final /* synthetic */ BookmarkSyncConflict $conflict;
    final /* synthetic */ String $digest;
    final /* synthetic */ BookmarkSyncMode $mode;
    final /* synthetic */ io3 $probe;
    final /* synthetic */ sk1 $state$delegate;
    final /* synthetic */ String $tag;
    final /* synthetic */ BookmarkSync this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookmarkSync$run$outcome$1(BookmarkSync bookmarkSync, BookmarkSyncConflict bookmarkSyncConflict, io3 io3Var, String str, BookmarkSyncMode bookmarkSyncMode, String str2, sk1 sk1Var, sk1 sk1Var2) {
        super(1, ai1.a.class, "sync", "run$sync(Lcom/tuyafeng/wormhole/BookmarkSync;Lcom/tuyafeng/wormhole/BookmarkSyncConflict;Lcom/tuyafeng/wormhole/WebDavRevision;Ljava/lang/String;Lcom/tuyafeng/wormhole/BookmarkSyncMode;Ljava/lang/String;Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/jvm/functions/Function0;)Ljava/lang/Exception;", 0);
        this.this$0 = bookmarkSync;
        this.$conflict = bookmarkSyncConflict;
        this.$probe = io3Var;
        this.$tag = str;
        this.$mode = bookmarkSyncMode;
        this.$digest = str2;
        this.$state$delegate = sk1Var;
        this.$base$delegate = sk1Var2;
    }

    @Override // defpackage.y61
    public final Exception invoke(w61 w61Var) {
        return BookmarkSync.m(this.this$0, this.$conflict, this.$probe, this.$tag, this.$mode, this.$digest, this.$state$delegate, this.$base$delegate, w61Var);
    }
}
