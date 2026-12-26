package kotlin.coroutines.intrinsics;

import defpackage.bd0;
import defpackage.bh3;
import defpackage.m71;
import defpackage.t20;
import defpackage.xu;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.b;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.RestrictedContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class IntrinsicsKt__IntrinsicsJvmKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static t20 a(final m71 m71Var, final Object obj, t20 t20Var) {
        m71Var.getClass();
        t20Var.getClass();
        final t20 t20VarA = bd0.a(t20Var);
        if (m71Var instanceof BaseContinuationImpl) {
            return ((BaseContinuationImpl) m71Var).create(obj, t20VarA);
        }
        final b context = t20VarA.getContext();
        return context == EmptyCoroutineContext.INSTANCE ? new RestrictedContinuationImpl(t20VarA, m71Var, obj) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$3
            final /* synthetic */ Object $receiver$inlined;
            final /* synthetic */ m71 $this_createCoroutineUnintercepted$inlined;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(t20VarA);
                this.$this_createCoroutineUnintercepted$inlined = m71Var;
                this.$receiver$inlined = obj;
                t20VarA.getClass();
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object obj2) throws Throwable {
                int i = this.label;
                if (i == 0) {
                    this.label = 1;
                    kotlin.b.b(obj2);
                    this.$this_createCoroutineUnintercepted$inlined.getClass();
                    return ((m71) bh3.a(this.$this_createCoroutineUnintercepted$inlined, 2)).invoke(this.$receiver$inlined, this);
                }
                if (i != 1) {
                    xu.a("This coroutine had already completed");
                    return null;
                }
                this.label = 2;
                kotlin.b.b(obj2);
                return obj2;
            }
        } : new ContinuationImpl(t20VarA, context, m71Var, obj) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$4
            final /* synthetic */ Object $receiver$inlined;
            final /* synthetic */ m71 $this_createCoroutineUnintercepted$inlined;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(t20VarA, context);
                this.$this_createCoroutineUnintercepted$inlined = m71Var;
                this.$receiver$inlined = obj;
                t20VarA.getClass();
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object obj2) throws Throwable {
                int i = this.label;
                if (i == 0) {
                    this.label = 1;
                    kotlin.b.b(obj2);
                    this.$this_createCoroutineUnintercepted$inlined.getClass();
                    return ((m71) bh3.a(this.$this_createCoroutineUnintercepted$inlined, 2)).invoke(this.$receiver$inlined, this);
                }
                if (i != 1) {
                    xu.a("This coroutine had already completed");
                    return null;
                }
                this.label = 2;
                kotlin.b.b(obj2);
                return obj2;
            }
        };
    }
}
