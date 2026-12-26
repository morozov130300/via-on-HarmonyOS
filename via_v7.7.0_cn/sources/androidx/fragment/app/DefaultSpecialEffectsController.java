package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.DefaultSpecialEffectsController;
import defpackage.a61;
import defpackage.mz;
import defpackage.nm3;
import defpackage.qz;
import defpackage.su1;
import defpackage.tz;
import defpackage.uh3;
import defpackage.v9;
import defpackage.vm3;
import defpackage.vw;
import defpackage.vy1;
import defpackage.w6;
import defpackage.w61;
import defpackage.xu;
import defpackage.xz1;
import defpackage.y51;
import defpackage.y61;
import defpackage.zg3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultSpecialEffectsController extends SpecialEffectsController {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class TransitionEffect extends SpecialEffectsController.b {
        public final List d;
        public final SpecialEffectsController.Operation e;
        public final SpecialEffectsController.Operation f;
        public final a61 g;
        public final Object h;
        public final ArrayList i;
        public final ArrayList j;
        public final w6 k;
        public final ArrayList l;
        public final ArrayList m;
        public final w6 n;
        public final w6 o;
        public final boolean p;
        public final vw q;
        public Object r;

        public TransitionEffect(List list, SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2, a61 a61Var, Object obj, ArrayList arrayList, ArrayList arrayList2, w6 w6Var, ArrayList arrayList3, ArrayList arrayList4, w6 w6Var2, w6 w6Var3, boolean z) {
            list.getClass();
            a61Var.getClass();
            arrayList.getClass();
            arrayList2.getClass();
            w6Var.getClass();
            arrayList3.getClass();
            arrayList4.getClass();
            w6Var2.getClass();
            w6Var3.getClass();
            this.d = list;
            this.e = operation;
            this.f = operation2;
            this.g = a61Var;
            this.h = obj;
            this.i = arrayList;
            this.j = arrayList2;
            this.k = w6Var;
            this.l = arrayList3;
            this.m = arrayList4;
            this.n = w6Var2;
            this.o = w6Var3;
            this.p = z;
            this.q = new vw();
        }

        public static void h(SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2, TransitionEffect transitionEffect) {
            transitionEffect.getClass();
            y51.a(operation.i(), operation2.i(), transitionEffect.p, transitionEffect.o, false);
        }

        public static void i(a61 a61Var, View view, Rect rect) {
            a61Var.getClass();
            rect.getClass();
            a61Var.k(view, rect);
        }

        public static void j(ArrayList arrayList) {
            arrayList.getClass();
            y51.d(arrayList, 4);
        }

        public static void k(Ref$ObjectRef ref$ObjectRef) {
            ref$ObjectRef.getClass();
            w61 w61Var = (w61) ref$ObjectRef.element;
            if (w61Var != null) {
                w61Var.invoke();
            }
        }

        public static void l(SpecialEffectsController.Operation operation, TransitionEffect transitionEffect) {
            operation.getClass();
            transitionEffect.getClass();
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Transition for operation " + operation + " has completed");
            }
            operation.f(transitionEffect);
        }

        public static void m(SpecialEffectsController.Operation operation, TransitionEffect transitionEffect) {
            operation.getClass();
            transitionEffect.getClass();
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Transition for operation " + operation + " has completed");
            }
            operation.f(transitionEffect);
        }

        @Override // androidx.fragment.app.SpecialEffectsController.b
        public boolean b() {
            if (!this.g.m()) {
                return false;
            }
            List<g> list = this.d;
            if (!vy1.a(list) || !list.isEmpty()) {
                for (g gVar : list) {
                    if (Build.VERSION.SDK_INT < 34 || gVar.f() == null || !this.g.n(gVar.f())) {
                        return false;
                    }
                }
            }
            Object obj = this.h;
            return obj == null || this.g.n(obj);
        }

        @Override // androidx.fragment.app.SpecialEffectsController.b
        public void c(ViewGroup viewGroup) {
            viewGroup.getClass();
            this.q.a();
        }

        @Override // androidx.fragment.app.SpecialEffectsController.b
        public void d(final ViewGroup viewGroup) {
            viewGroup.getClass();
            if (!viewGroup.isLaidOut()) {
                for (g gVar : this.d) {
                    SpecialEffectsController.Operation operationA = gVar.a();
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Completing operation " + operationA);
                    }
                    gVar.a().f(this);
                }
                return;
            }
            Object obj = this.r;
            if (obj != null) {
                a61 a61Var = this.g;
                obj.getClass();
                a61Var.c(obj);
                if (FragmentManager.O0(2)) {
                    Log.v("FragmentManager", "Ending execution of operations from " + this.e + " to " + this.f);
                    return;
                }
                return;
            }
            Pair pairO = o(viewGroup, this.f, this.e);
            ArrayList arrayList = (ArrayList) pairO.component1();
            final Object objComponent2 = pairO.component2();
            List list = this.d;
            ArrayList arrayList2 = new ArrayList(mz.o(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((g) it.next()).a());
            }
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList2.get(i);
                i++;
                final SpecialEffectsController.Operation operation = (SpecialEffectsController.Operation) obj2;
                this.g.w(operation.i(), objComponent2, this.q, new Runnable() { // from class: yg0
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultSpecialEffectsController.TransitionEffect.l(operation, this);
                    }
                });
            }
            v(arrayList, viewGroup, new w61() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onCommit$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m5invoke() {
                    this.this$0.s().e(viewGroup, objComponent2);
                }

                @Override // defpackage.w61
                public /* bridge */ /* synthetic */ Object invoke() {
                    m5invoke();
                    return uh3.a;
                }
            });
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Completed executing operations from " + this.e + " to " + this.f);
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.b
        public void e(v9 v9Var, ViewGroup viewGroup) {
            v9Var.getClass();
            viewGroup.getClass();
            Object obj = this.r;
            if (obj != null) {
                this.g.t(obj, v9Var.a());
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.b
        public void f(final ViewGroup viewGroup) {
            viewGroup.getClass();
            if (!viewGroup.isLaidOut()) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    SpecialEffectsController.Operation operationA = ((g) it.next()).a();
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Skipping onStart for operation " + operationA);
                    }
                }
                return;
            }
            if (u() && this.h != null && !b()) {
                Log.i("FragmentManager", "Ignoring shared elements transition " + this.h + " between " + this.e + " and " + this.f + " as neither fragment has set a Transition. In order to run a SharedElementTransition, you must also set either an enter or exit transition on a fragment involved in the transaction. The sharedElementTransition will run after the back gesture has been committed.");
            }
            if (b() && u()) {
                final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                Pair pairO = o(viewGroup, this.f, this.e);
                ArrayList arrayList = (ArrayList) pairO.component1();
                final Object objComponent2 = pairO.component2();
                List list = this.d;
                ArrayList arrayList2 = new ArrayList(mz.o(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((g) it2.next()).a());
                }
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    final SpecialEffectsController.Operation operation = (SpecialEffectsController.Operation) arrayList2.get(i);
                    this.g.x(operation.i(), objComponent2, this.q, new Runnable() { // from class: wg0
                        @Override // java.lang.Runnable
                        public final void run() {
                            DefaultSpecialEffectsController.TransitionEffect.k(ref$ObjectRef);
                        }
                    }, new Runnable() { // from class: xg0
                        @Override // java.lang.Runnable
                        public final void run() {
                            DefaultSpecialEffectsController.TransitionEffect.m(operation, this);
                        }
                    });
                }
                v(arrayList, viewGroup, new w61() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Type inference failed for: r1v6, types: [T, androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4$2] */
                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m6invoke() {
                        DefaultSpecialEffectsController.TransitionEffect transitionEffect = this.this$0;
                        transitionEffect.w(transitionEffect.s().j(viewGroup, objComponent2));
                        boolean z = this.this$0.p() != null;
                        Object obj = objComponent2;
                        ViewGroup viewGroup2 = viewGroup;
                        if (!z) {
                            throw new IllegalStateException(("Unable to start transition " + obj + " for container " + viewGroup2 + '.').toString());
                        }
                        ref$ObjectRef.element = new AnonymousClass2(this.this$0, viewGroup2);
                        if (FragmentManager.O0(2)) {
                            Log.v("FragmentManager", "Started executing operations from " + this.this$0.q() + " to " + this.this$0.r());
                        }
                    }

                    /* JADX INFO: renamed from: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4$2, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
                    public static final class AnonymousClass2 extends Lambda implements w61 {
                        final /* synthetic */ ViewGroup $container;
                        final /* synthetic */ DefaultSpecialEffectsController.TransitionEffect this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass2(DefaultSpecialEffectsController.TransitionEffect transitionEffect, ViewGroup viewGroup) {
                            super(0);
                            this.this$0 = transitionEffect;
                            this.$container = viewGroup;
                        }

                        public static void a(DefaultSpecialEffectsController.TransitionEffect transitionEffect, ViewGroup viewGroup) {
                            transitionEffect.getClass();
                            viewGroup.getClass();
                            Iterator it = transitionEffect.t().iterator();
                            while (it.hasNext()) {
                                SpecialEffectsController.Operation operationA = ((DefaultSpecialEffectsController.g) it.next()).a();
                                View viewX0 = operationA.i().X0();
                                if (viewX0 != null) {
                                    operationA.h().applyState(viewX0, viewGroup);
                                }
                            }
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m7invoke() {
                            if (FragmentManager.O0(2)) {
                                Log.v("FragmentManager", "Animating to start");
                            }
                            a61 a61VarS = this.this$0.s();
                            Object objP = this.this$0.p();
                            objP.getClass();
                            final DefaultSpecialEffectsController.TransitionEffect transitionEffect = this.this$0;
                            final ViewGroup viewGroup = this.$container;
                            a61VarS.d(objP, 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0026: INVOKE 
                                  (r0v3 'a61VarS' a61)
                                  (r1v1 'objP' java.lang.Object)
                                  (wrap java.lang.Runnable:0x0023: CONSTRUCTOR 
                                  (r2v0 'transitionEffect' androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect A[DONT_INLINE])
                                  (r3v0 'viewGroup' android.view.ViewGroup A[DONT_INLINE])
                                 A[MD:(androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect, android.view.ViewGroup):void (m), WRAPPED] (LINE:36) call: androidx.fragment.app.b.<init>(androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect, android.view.ViewGroup):void type: CONSTRUCTOR)
                                 VIRTUAL call: a61.d(java.lang.Object, java.lang.Runnable):void A[MD:(java.lang.Object, java.lang.Runnable):void (m)] (LINE:39) in method: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4.2.invoke():void, file: classes.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                                	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:320)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:297)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:845)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                                	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:320)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:297)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                                	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                                	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: androidx.fragment.app.b, state: NOT_LOADED
                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	... 115 more
                                */
                            /*
                                this = this;
                                r0 = 2
                                boolean r0 = androidx.fragment.app.FragmentManager.O0(r0)
                                if (r0 == 0) goto Le
                                java.lang.String r0 = "FragmentManager"
                                java.lang.String r1 = "Animating to start"
                                android.util.Log.v(r0, r1)
                            Le:
                                androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect r0 = r5.this$0
                                a61 r0 = r0.s()
                                androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect r1 = r5.this$0
                                java.lang.Object r1 = r1.p()
                                r1.getClass()
                                androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect r2 = r5.this$0
                                android.view.ViewGroup r3 = r5.$container
                                androidx.fragment.app.b r4 = new androidx.fragment.app.b
                                r4.<init>(r2, r3)
                                r0.d(r1, r4)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4.AnonymousClass2.m7invoke():void");
                        }

                        @Override // defpackage.w61
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m7invoke();
                            return uh3.a;
                        }
                    }

                    @Override // defpackage.w61
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m6invoke();
                        return uh3.a;
                    }
                });
            }
        }

        public final void n(ArrayList arrayList, View view) {
            if (!(view instanceof ViewGroup)) {
                if (arrayList.contains(view)) {
                    return;
                }
                arrayList.add(view);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            if (vm3.a(viewGroup)) {
                if (arrayList.contains(view)) {
                    return;
                }
                arrayList.add(view);
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    n(arrayList, childAt);
                }
            }
        }

        public final Pair o(ViewGroup viewGroup, final SpecialEffectsController.Operation operation, final SpecialEffectsController.Operation operation2) {
            Object obj;
            final ArrayList arrayList;
            viewGroup = viewGroup;
            operation = operation;
            operation2 = operation2;
            View view = new View(viewGroup.getContext());
            final Rect rect = new Rect();
            Iterator it = this.d.iterator();
            View view2 = null;
            boolean z = false;
            while (it.hasNext()) {
                if (((g) it.next()).g() && operation2 != null && operation != null && !this.k.isEmpty() && this.h != null) {
                    y51.a(operation.i(), operation2.i(), this.p, this.n, true);
                    xz1.a(viewGroup, new Runnable() { // from class: zg0
                        @Override // java.lang.Runnable
                        public final void run() {
                            DefaultSpecialEffectsController.TransitionEffect.h(operation, operation2, this);
                        }
                    });
                    this.i.addAll(this.n.values());
                    if (!this.m.isEmpty()) {
                        Object obj2 = this.m.get(0);
                        obj2.getClass();
                        view2 = (View) this.n.get((String) obj2);
                        this.g.v(this.h, view2);
                    }
                    this.j.addAll(this.o.values());
                    if (!this.l.isEmpty()) {
                        Object obj3 = this.l.get(0);
                        obj3.getClass();
                        final View view3 = (View) this.o.get((String) obj3);
                        if (view3 != null) {
                            final a61 a61Var = this.g;
                            xz1.a(viewGroup, new Runnable() { // from class: ah0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    DefaultSpecialEffectsController.TransitionEffect.i(a61Var, view3, rect);
                                }
                            });
                            z = true;
                        }
                    }
                    this.g.z(this.h, view, this.i);
                    a61 a61Var2 = this.g;
                    Object obj4 = this.h;
                    a61Var2.s(obj4, null, null, null, null, obj4, this.j);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = this.d.iterator();
            Object objP = null;
            Object objP2 = null;
            while (it2.hasNext()) {
                g gVar = (g) it2.next();
                SpecialEffectsController.Operation operationA = gVar.a();
                z = z;
                Object objH = this.g.h(gVar.f());
                if (objH != null) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it3 = it2;
                    View view4 = operationA.i().T;
                    view4.getClass();
                    n(arrayList3, view4);
                    if (this.h != null && (operationA == operation2 || operationA == operation)) {
                        if (operationA == operation2) {
                            arrayList3.removeAll(tz.e0(this.i));
                        } else {
                            arrayList3.removeAll(tz.e0(this.j));
                        }
                    }
                    boolean zIsEmpty = arrayList3.isEmpty();
                    a61 a61Var3 = this.g;
                    if (zIsEmpty) {
                        a61Var3.a(objH, view);
                        obj = objH;
                        arrayList = arrayList3;
                    } else {
                        a61Var3.b(objH, arrayList3);
                        this.g.s(objH, objH, arrayList3, null, null, null, null);
                        obj = objH;
                        arrayList = arrayList3;
                        if (operationA.h() == SpecialEffectsController.Operation.State.GONE) {
                            operationA.r(false);
                            ArrayList arrayList4 = new ArrayList(arrayList);
                            arrayList4.remove(operationA.i().T);
                            this.g.r(obj, operationA.i().T, arrayList4);
                            xz1.a(viewGroup, new Runnable() { // from class: bh0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    DefaultSpecialEffectsController.TransitionEffect.j(arrayList);
                                }
                            });
                        }
                    }
                    if (operationA.h() == SpecialEffectsController.Operation.State.VISIBLE) {
                        arrayList2.addAll(arrayList);
                        if (z) {
                            this.g.u(obj, rect);
                        }
                        if (FragmentManager.O0(2)) {
                            Log.v("FragmentManager", "Entering Transition: " + obj);
                            Log.v("FragmentManager", ">>>>> EnteringViews <<<<<");
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj5 = arrayList.get(i);
                                i++;
                                obj5.getClass();
                                Log.v("FragmentManager", "View: " + ((View) obj5));
                            }
                        }
                    } else {
                        this.g.v(obj, view2);
                        if (FragmentManager.O0(2)) {
                            Log.v("FragmentManager", "Exiting Transition: " + obj);
                            Log.v("FragmentManager", ">>>>> ExitingViews <<<<<");
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj6 = arrayList.get(i2);
                                i2++;
                                obj6.getClass();
                                Log.v("FragmentManager", "View: " + ((View) obj6));
                            }
                        }
                    }
                    boolean zH = gVar.h();
                    a61 a61Var4 = this.g;
                    if (zH) {
                        objP = a61Var4.p(objP, obj, null);
                    } else {
                        objP2 = a61Var4.p(objP2, obj, null);
                    }
                    it2 = it3;
                }
            }
            Object objO = this.g.o(objP, objP2, this.h);
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Final merged transition: " + objO);
            }
            return new Pair(arrayList2, objO);
        }

        public final Object p() {
            return this.r;
        }

        public final SpecialEffectsController.Operation q() {
            return this.e;
        }

        public final SpecialEffectsController.Operation r() {
            return this.f;
        }

        public final a61 s() {
            return this.g;
        }

        public final List t() {
            return this.d;
        }

        public final boolean u() {
            List list = this.d;
            if (vy1.a(list) && list.isEmpty()) {
                return true;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!((g) it.next()).a().i().x) {
                    return false;
                }
            }
            return true;
        }

        public final void v(ArrayList arrayList, ViewGroup viewGroup, w61 w61Var) {
            y51.d(arrayList, 4);
            ArrayList arrayListQ = this.g.q(this.j);
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", ">>>>> Beginning transition <<<<<");
                Log.v("FragmentManager", ">>>>> SharedElementFirstOutViews <<<<<");
                ArrayList arrayList2 = this.i;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    obj.getClass();
                    View view = (View) obj;
                    Log.v("FragmentManager", "View: " + view + " Name: " + nm3.A(view));
                }
                Log.v("FragmentManager", ">>>>> SharedElementLastInViews <<<<<");
                ArrayList arrayList3 = this.j;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    obj2.getClass();
                    View view2 = (View) obj2;
                    Log.v("FragmentManager", "View: " + view2 + " Name: " + nm3.A(view2));
                }
            }
            w61Var.invoke();
            this.g.y(viewGroup, this.i, this.j, arrayListQ, this.k);
            y51.d(arrayList, 0);
            this.g.A(this.h, this.i, this.j);
        }

        public final void w(Object obj) {
            this.r = obj;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a extends SpecialEffectsController.b {
        public final b d;

        /* JADX INFO: renamed from: androidx.fragment.app.DefaultSpecialEffectsController$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public static final class AnimationAnimationListenerC0006a implements Animation.AnimationListener {
            public final /* synthetic */ SpecialEffectsController.Operation a;
            public final /* synthetic */ ViewGroup b;
            public final /* synthetic */ View c;
            public final /* synthetic */ a d;

            public AnimationAnimationListenerC0006a(SpecialEffectsController.Operation operation, ViewGroup viewGroup, View view, a aVar) {
                this.a = operation;
                this.b = viewGroup;
                this.c = view;
                this.d = aVar;
            }

            public static void a(ViewGroup viewGroup, View view, a aVar) {
                viewGroup.getClass();
                aVar.getClass();
                viewGroup.endViewTransition(view);
                aVar.h().a().f(aVar);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                animation.getClass();
                final ViewGroup viewGroup = this.b;
                final View view = this.c;
                final a aVar = this.d;
                viewGroup.post(new Runnable() { // from class: vg0
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultSpecialEffectsController.a.AnimationAnimationListenerC0006a.a(viewGroup, view, aVar);
                    }
                });
                if (FragmentManager.O0(2)) {
                    Log.v("FragmentManager", "Animation from operation " + this.a + " has ended.");
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                animation.getClass();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                animation.getClass();
                if (FragmentManager.O0(2)) {
                    Log.v("FragmentManager", "Animation from operation " + this.a + " has reached onAnimationStart.");
                }
            }
        }

        public a(b bVar) {
            bVar.getClass();
            this.d = bVar;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.b
        public void c(ViewGroup viewGroup) {
            viewGroup.getClass();
            SpecialEffectsController.Operation operationA = this.d.a();
            View view = operationA.i().T;
            view.clearAnimation();
            viewGroup.endViewTransition(view);
            this.d.a().f(this);
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Animation from operation " + operationA + " has been cancelled.");
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.b
        public void d(ViewGroup viewGroup) {
            viewGroup.getClass();
            if (this.d.b()) {
                this.d.a().f(this);
                return;
            }
            Context context = viewGroup.getContext();
            SpecialEffectsController.Operation operationA = this.d.a();
            View view = operationA.i().T;
            b bVar = this.d;
            context.getClass();
            androidx.fragment.app.d.a aVarC = bVar.c(context);
            if (aVarC == null) {
                xu.a("Required value was null.");
                return;
            }
            Animation animation = aVarC.a;
            if (animation == null) {
                xu.a("Required value was null.");
                return;
            }
            if (operationA.h() != SpecialEffectsController.Operation.State.REMOVED) {
                view.startAnimation(animation);
                this.d.a().f(this);
                return;
            }
            viewGroup.startViewTransition(view);
            androidx.fragment.app.d.b bVar2 = new androidx.fragment.app.d.b(animation, viewGroup, view);
            bVar2.setAnimationListener(new AnimationAnimationListenerC0006a(operationA, viewGroup, view, this));
            view.startAnimation(bVar2);
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Animation from operation " + operationA + " has started.");
            }
        }

        public final b h() {
            return this.d;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends f {
        public final boolean b;
        public boolean c;
        public androidx.fragment.app.d.a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(SpecialEffectsController.Operation operation, boolean z) {
            super(operation);
            operation.getClass();
            this.b = z;
        }

        public final androidx.fragment.app.d.a c(Context context) {
            context.getClass();
            if (this.c) {
                return this.d;
            }
            androidx.fragment.app.d.a aVarB = androidx.fragment.app.d.b(context, a().i(), a().h() == SpecialEffectsController.Operation.State.VISIBLE, this.b);
            this.d = aVarB;
            this.c = true;
            return aVarB;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class c extends SpecialEffectsController.b {
        public final b d;
        public AnimatorSet e;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public static final class a extends AnimatorListenerAdapter {
            public final /* synthetic */ ViewGroup a;
            public final /* synthetic */ View b;
            public final /* synthetic */ boolean c;
            public final /* synthetic */ SpecialEffectsController.Operation d;
            public final /* synthetic */ c e;

            public a(ViewGroup viewGroup, View view, boolean z, SpecialEffectsController.Operation operation, c cVar) {
                this.a = viewGroup;
                this.b = view;
                this.c = z;
                this.d = operation;
                this.e = cVar;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animator.getClass();
                this.a.endViewTransition(this.b);
                if (this.c) {
                    SpecialEffectsController.Operation.State stateH = this.d.h();
                    View view = this.b;
                    view.getClass();
                    stateH.applyState(view, this.a);
                }
                this.e.h().a().f(this.e);
                if (FragmentManager.O0(2)) {
                    Log.v("FragmentManager", "Animator from operation " + this.d + " has ended.");
                }
            }
        }

        public c(b bVar) {
            bVar.getClass();
            this.d = bVar;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.b
        public boolean b() {
            return true;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.b
        public void c(ViewGroup viewGroup) {
            viewGroup.getClass();
            AnimatorSet animatorSet = this.e;
            b bVar = this.d;
            if (animatorSet == null) {
                bVar.a().f(this);
                return;
            }
            SpecialEffectsController.Operation operationA = bVar.a();
            if (!operationA.n()) {
                animatorSet.end();
            } else if (Build.VERSION.SDK_INT >= 26) {
                e.a.a(animatorSet);
            }
            if (FragmentManager.O0(2)) {
                StringBuilder sb = new StringBuilder("Animator from operation ");
                sb.append(operationA);
                sb.append(" has been canceled");
                sb.append(operationA.n() ? " with seeking." : ".");
                sb.append(' ');
                Log.v("FragmentManager", sb.toString());
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.b
        public void d(ViewGroup viewGroup) {
            viewGroup.getClass();
            SpecialEffectsController.Operation operationA = this.d.a();
            AnimatorSet animatorSet = this.e;
            if (animatorSet == null) {
                this.d.a().f(this);
                return;
            }
            animatorSet.start();
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Animator from operation " + operationA + " has started.");
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.b
        public void e(v9 v9Var, ViewGroup viewGroup) {
            v9Var.getClass();
            viewGroup.getClass();
            SpecialEffectsController.Operation operationA = this.d.a();
            AnimatorSet animatorSet = this.e;
            if (animatorSet == null) {
                this.d.a().f(this);
                return;
            }
            if (Build.VERSION.SDK_INT < 34 || !operationA.i().x) {
                return;
            }
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Adding BackProgressCallbacks for Animators to operation " + operationA);
            }
            long jA = d.a.a(animatorSet);
            long jA2 = (long) (v9Var.a() * jA);
            if (jA2 == 0) {
                jA2 = 1;
            }
            if (jA2 == jA) {
                jA2 = jA - 1;
            }
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Setting currentPlayTime to " + jA2 + " for Animator " + animatorSet + " on operation " + operationA);
            }
            e.a.b(animatorSet, jA2);
        }

        @Override // androidx.fragment.app.SpecialEffectsController.b
        public void f(ViewGroup viewGroup) {
            viewGroup.getClass();
            if (this.d.b()) {
                return;
            }
            Context context = viewGroup.getContext();
            b bVar = this.d;
            context.getClass();
            androidx.fragment.app.d.a aVarC = bVar.c(context);
            this.e = aVarC != null ? aVarC.b : null;
            SpecialEffectsController.Operation operationA = this.d.a();
            Fragment fragmentI = operationA.i();
            boolean z = operationA.h() == SpecialEffectsController.Operation.State.GONE;
            View view = fragmentI.T;
            viewGroup.startViewTransition(view);
            AnimatorSet animatorSet = this.e;
            if (animatorSet != null) {
                animatorSet.addListener(new a(viewGroup, view, z, operationA, this));
            }
            AnimatorSet animatorSet2 = this.e;
            if (animatorSet2 != null) {
                animatorSet2.setTarget(view);
            }
        }

        public final b h() {
            return this.d;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class d {
        public static final d a = new d();

        public final long a(AnimatorSet animatorSet) {
            animatorSet.getClass();
            return animatorSet.getTotalDuration();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class e {
        public static final e a = new e();

        public final void a(AnimatorSet animatorSet) {
            animatorSet.getClass();
            animatorSet.reverse();
        }

        public final void b(AnimatorSet animatorSet, long j) {
            animatorSet.getClass();
            animatorSet.setCurrentPlayTime(j);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class f {
        public final SpecialEffectsController.Operation a;

        public f(SpecialEffectsController.Operation operation) {
            operation.getClass();
            this.a = operation;
        }

        public final SpecialEffectsController.Operation a() {
            return this.a;
        }

        public final boolean b() {
            View view = this.a.i().T;
            SpecialEffectsController.Operation.State stateA = view != null ? SpecialEffectsController.Operation.State.Companion.a(view) : null;
            SpecialEffectsController.Operation.State stateH = this.a.h();
            if (stateA == stateH) {
                return true;
            }
            SpecialEffectsController.Operation.State state = SpecialEffectsController.Operation.State.VISIBLE;
            return (stateA == state || stateH == state) ? false : true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class g extends f {
        public final Object b;
        public final boolean c;
        public final Object d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(SpecialEffectsController.Operation operation, boolean z, boolean z2) {
            Object objP0;
            super(operation);
            operation.getClass();
            SpecialEffectsController.Operation.State stateH = operation.h();
            SpecialEffectsController.Operation.State state = SpecialEffectsController.Operation.State.VISIBLE;
            if (stateH == state) {
                Fragment fragmentI = operation.i();
                objP0 = z ? fragmentI.N0() : fragmentI.x0();
            } else {
                Fragment fragmentI2 = operation.i();
                objP0 = z ? fragmentI2.P0() : fragmentI2.A0();
            }
            this.b = objP0;
            this.c = operation.h() == state ? z ? operation.i().r0() : operation.i().q0() : true;
            this.d = z2 ? z ? operation.i().R0() : operation.i().Q0() : null;
        }

        public final a61 c() {
            a61 a61VarD = d(this.b);
            a61 a61VarD2 = d(this.d);
            if (a61VarD == null || a61VarD2 == null || a61VarD == a61VarD2) {
                return a61VarD == null ? a61VarD2 : a61VarD;
            }
            StringBuilder sb = new StringBuilder("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
            sb.append(a().i());
            sb.append(" returned Transition ");
            sb.append(this.b);
            Object obj = this.d;
            sb.append(" which uses a different Transition  type than its shared element transition ");
            sb.append(obj);
            throw new IllegalArgumentException(sb.toString().toString());
        }

        public final a61 d(Object obj) {
            if (obj == null) {
                return null;
            }
            a61 a61Var = y51.b;
            if (a61Var != null && a61Var.g(obj)) {
                return a61Var;
            }
            a61 a61Var2 = y51.c;
            if (a61Var2 != null && a61Var2.g(obj)) {
                return a61Var2;
            }
            StringBuilder sb = new StringBuilder("Transition ");
            sb.append(obj);
            Fragment fragmentI = a().i();
            sb.append(" for fragment ");
            sb.append(fragmentI);
            sb.append(" is not a valid framework Transition or AndroidX Transition");
            throw new IllegalArgumentException(sb.toString());
        }

        public final Object e() {
            return this.d;
        }

        public final Object f() {
            return this.b;
        }

        public final boolean g() {
            return this.d != null;
        }

        public final boolean h() {
            return this.c;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultSpecialEffectsController(ViewGroup viewGroup) {
        super(viewGroup);
        viewGroup.getClass();
    }

    public static void A(DefaultSpecialEffectsController defaultSpecialEffectsController, SpecialEffectsController.Operation operation) {
        defaultSpecialEffectsController.getClass();
        operation.getClass();
        defaultSpecialEffectsController.c(operation);
    }

    public final void B(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qz.s(arrayList2, ((b) it.next()).a().g());
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        Iterator it2 = list.iterator();
        int i = 0;
        boolean z = false;
        while (it2.hasNext()) {
            b bVar = (b) it2.next();
            Context context = r().getContext();
            SpecialEffectsController.Operation operationA = bVar.a();
            context.getClass();
            androidx.fragment.app.d.a aVarC = bVar.c(context);
            if (aVarC != null) {
                if (aVarC.b == null) {
                    arrayList.add(bVar);
                } else {
                    Fragment fragmentI = operationA.i();
                    if (operationA.g().isEmpty()) {
                        if (operationA.h() == SpecialEffectsController.Operation.State.GONE) {
                            operationA.r(false);
                        }
                        operationA.b(new c(bVar));
                        z = true;
                    } else if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "Ignoring Animator set on " + fragmentI + " as this Fragment was involved in a Transition.");
                    }
                }
            }
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b bVar2 = (b) obj;
            SpecialEffectsController.Operation operationA2 = bVar2.a();
            Fragment fragmentI2 = operationA2.i();
            if (zIsEmpty) {
                if (!z) {
                    operationA2.b(new a(bVar2));
                } else if (FragmentManager.O0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragmentI2 + " as Animations cannot run alongside Animators.");
                }
            } else if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Ignoring Animation set on " + fragmentI2 + " as Animations cannot run alongside Transitions.");
            }
        }
    }

    public final void C(List list, boolean z, SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2) {
        a61 a61Var;
        ArrayList arrayList;
        Pair pairA;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!((g) obj).b()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            if (((g) obj2).c() != null) {
                arrayList3.add(obj2);
            }
        }
        int size2 = arrayList3.size();
        a61 a61Var2 = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj3 = arrayList3.get(i2);
            i2++;
            g gVar = (g) obj3;
            a61 a61VarC = gVar.c();
            if (a61Var2 != null && a61VarC != a61Var2) {
                StringBuilder sb = new StringBuilder("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                sb.append(gVar.a().i());
                Object objF = gVar.f();
                sb.append(" returned Transition ");
                sb.append(objF);
                sb.append(" which uses a different Transition type than other Fragments.");
                throw new IllegalArgumentException(sb.toString().toString());
            }
            a61Var2 = a61VarC;
        }
        if (a61Var2 == null) {
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        w6 w6Var = new w6();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        w6 w6Var2 = new w6();
        w6 w6Var3 = new w6();
        int size3 = arrayList3.size();
        ArrayList arrayListT0 = arrayList6;
        ArrayList arrayListS0 = arrayList7;
        Object objB = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            g gVar2 = (g) obj4;
            if (!gVar2.g() || operation == null || operation2 == null) {
                a61Var = a61Var2;
                arrayList = arrayList4;
                arrayList5 = arrayList5;
                a61Var2 = a61Var;
                arrayList5 = arrayList5;
                arrayList4 = arrayList;
            } else {
                objB = a61Var2.B(a61Var2.h(gVar2.e()));
                arrayListS0 = operation2.i().S0();
                arrayListS0.getClass();
                ArrayList arrayListS1 = operation.i().S0();
                arrayListS1.getClass();
                ArrayList arrayListT1 = operation.i().T0();
                arrayListT1.getClass();
                a61Var = a61Var2;
                int size4 = arrayListT1.size();
                arrayList = arrayList4;
                int i4 = 0;
                while (i4 < size4) {
                    int i5 = size4;
                    int iIndexOf = arrayListS0.indexOf(arrayListT1.get(i4));
                    ArrayList arrayList8 = arrayListT1;
                    if (iIndexOf != -1) {
                        arrayListS0.set(iIndexOf, arrayListS1.get(i4));
                    }
                    i4++;
                    size4 = i5;
                    arrayListT1 = arrayList8;
                }
                arrayListT0 = operation2.i().T0();
                arrayListT0.getClass();
                if (z) {
                    operation.i().y0();
                    operation2.i().B0();
                    pairA = zg3.a(null, null);
                } else {
                    operation.i().B0();
                    operation2.i().y0();
                    pairA = zg3.a(null, null);
                }
                su1.a(pairA.component1());
                su1.a(pairA.component2());
                int i6 = 0;
                for (int size5 = arrayListS0.size(); i6 < size5; size5 = size5) {
                    Object obj5 = arrayListS0.get(i6);
                    obj5.getClass();
                    String str = (String) obj5;
                    Object obj6 = arrayListT0.get(i6);
                    obj6.getClass();
                    w6Var.put(str, (String) obj6);
                    i6++;
                }
                if (FragmentManager.O0(2)) {
                    Log.v("FragmentManager", ">>> entering view names <<<");
                    int i7 = 0;
                    for (int size6 = arrayListT0.size(); i7 < size6; size6 = size6) {
                        Object obj7 = arrayListT0.get(i7);
                        Log.v("FragmentManager", "Name: " + ((String) obj7));
                        i7++;
                    }
                    Log.v("FragmentManager", ">>> exiting view names <<<");
                    int i8 = 0;
                    for (int size7 = arrayListS0.size(); i8 < size7; size7 = size7) {
                        Object obj8 = arrayListS0.get(i8);
                        Log.v("FragmentManager", "Name: " + ((String) obj8));
                        i8++;
                    }
                }
                View view = operation.i().T;
                view.getClass();
                D(w6Var2, view);
                w6Var2.o(arrayListS0);
                w6Var.o(w6Var2.keySet());
                View view2 = operation2.i().T;
                view2.getClass();
                D(w6Var3, view2);
                w6Var3.o(arrayListT0);
                w6Var3.o(w6Var.values());
                y51.c(w6Var, w6Var3);
                Collection collectionKeySet = w6Var.keySet();
                collectionKeySet.getClass();
                E(w6Var2, collectionKeySet);
                Collection collectionValues = w6Var.values();
                collectionValues.getClass();
                E(w6Var3, collectionValues);
                if (w6Var.isEmpty()) {
                    Log.i("FragmentManager", "Ignoring shared elements transition " + objB + " between " + operation + " and " + operation2 + " as there are no matching elements in both the entering and exiting fragment. In order to run a SharedElementTransition, both fragments involved must have the element.");
                    arrayList.clear();
                    arrayList5.clear();
                    a61Var2 = a61Var;
                    arrayList5 = arrayList5;
                    arrayList4 = arrayList;
                    objB = null;
                } else {
                    a61Var2 = a61Var;
                    arrayList5 = arrayList5;
                    arrayList4 = arrayList;
                }
            }
        }
        a61 a61Var3 = a61Var2;
        ArrayList arrayList9 = arrayList4;
        ArrayList arrayList10 = arrayList5;
        if (objB == null) {
            if (arrayList3.isEmpty()) {
                return;
            }
            int size8 = arrayList3.size();
            int i9 = 0;
            while (i9 < size8) {
                Object obj9 = arrayList3.get(i9);
                i9++;
                if (((g) obj9).f() == null) {
                }
            }
            return;
        }
        TransitionEffect transitionEffect = new TransitionEffect(arrayList3, operation, operation2, a61Var3, objB, arrayList9, arrayList10, w6Var, arrayListT0, arrayListS0, w6Var2, w6Var3, z);
        int size9 = arrayList3.size();
        int i10 = 0;
        while (i10 < size9) {
            Object obj10 = arrayList3.get(i10);
            i10++;
            ((g) obj10).a().b(transitionEffect);
        }
    }

    public final void D(Map map, View view) {
        String strA = nm3.A(view);
        if (strA != null) {
            map.put(strA, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    D(map, childAt);
                }
            }
        }
    }

    public final void E(w6 w6Var, final Collection collection) {
        Set setEntrySet = w6Var.entrySet();
        setEntrySet.getClass();
        qz.v(setEntrySet, new y61() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$retainMatchingViews$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // defpackage.y61
            public final Boolean invoke(Map.Entry<String, View> entry) {
                entry.getClass();
                return Boolean.valueOf(tz.E(collection, nm3.A(entry.getValue())));
            }
        });
    }

    public final void F(List list) {
        Fragment fragmentI = ((SpecialEffectsController.Operation) tz.R(list)).i();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SpecialEffectsController.Operation operation = (SpecialEffectsController.Operation) it.next();
            operation.i().W.c = fragmentI.W.c;
            operation.i().W.d = fragmentI.W.d;
            operation.i().W.e = fragmentI.W.e;
            operation.i().W.f = fragmentI.W.f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b2  */
    @Override // androidx.fragment.app.SpecialEffectsController
    public void d(List list, boolean z) {
        Object obj;
        Object next;
        list.getClass();
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            SpecialEffectsController.Operation operation = (SpecialEffectsController.Operation) next;
            SpecialEffectsController.Operation.State.a aVar = SpecialEffectsController.Operation.State.Companion;
            View view = operation.i().T;
            view.getClass();
            SpecialEffectsController.Operation.State stateA = aVar.a(view);
            SpecialEffectsController.Operation.State state = SpecialEffectsController.Operation.State.VISIBLE;
            if (stateA == state && operation.h() != state) {
                break;
            }
        }
        SpecialEffectsController.Operation operation2 = (SpecialEffectsController.Operation) next;
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            Object objPrevious = listIterator.previous();
            SpecialEffectsController.Operation operation3 = (SpecialEffectsController.Operation) objPrevious;
            SpecialEffectsController.Operation.State.a aVar2 = SpecialEffectsController.Operation.State.Companion;
            View view2 = operation3.i().T;
            view2.getClass();
            SpecialEffectsController.Operation.State stateA2 = aVar2.a(view2);
            SpecialEffectsController.Operation.State state2 = SpecialEffectsController.Operation.State.VISIBLE;
            if (stateA2 != state2 && operation3.h() == state2) {
                obj = objPrevious;
                break;
            }
        }
        SpecialEffectsController.Operation operation4 = (SpecialEffectsController.Operation) obj;
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "Executing operations from " + operation2 + " to " + operation4);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        F(list);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            final SpecialEffectsController.Operation operation5 = (SpecialEffectsController.Operation) it2.next();
            arrayList.add(new b(operation5, z));
            boolean z2 = false;
            if (z) {
                if (operation5 == operation2) {
                    z2 = true;
                }
            } else if (operation5 == operation4) {
                z2 = true;
            }
            arrayList2.add(new g(operation5, z, z2));
            operation5.a(new Runnable() { // from class: ug0
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultSpecialEffectsController.A(this.c, operation5);
                }
            });
        }
        C(arrayList2, z, operation2, operation4);
        B(arrayList);
    }
}
