package io.reactivex.rxjava3.internal.schedulers;

import defpackage.ii2;
import defpackage.qk2;
import defpackage.tk2;
import defpackage.v10;
import defpackage.wj0;
import defpackage.y71;
import defpackage.yj0;
import defpackage.zj0;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import io.reactivex.rxjava3.internal.queue.MpscLinkedQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorScheduler extends qk2 {
    public static final qk2 f = tk2.d();
    public final boolean c;
    public final boolean d;
    public final Executor e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class DelayedRunnable extends AtomicReference<Runnable> implements Runnable, wj0 {
        private static final long serialVersionUID = -4101336210206799084L;
        final SequentialDisposable direct;
        final SequentialDisposable timed;

        public DelayedRunnable(Runnable runnable) {
            super(runnable);
            this.timed = new SequentialDisposable();
            this.direct = new SequentialDisposable();
        }

        @Override // defpackage.wj0
        public void dispose() {
            if (getAndSet(null) != null) {
                this.timed.dispose();
                this.direct.dispose();
            }
        }

        public Runnable getWrappedRunnable() {
            Runnable runnable = get();
            return runnable != null ? runnable : y71.b;
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return get() == null;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = get();
            if (runnable != null) {
                try {
                    try {
                        runnable.run();
                        lazySet(null);
                        this.timed.lazySet(DisposableHelper.DISPOSED);
                        SequentialDisposable sequentialDisposable = this.direct;
                    } finally {
                        lazySet(null);
                        this.timed.lazySet(DisposableHelper.DISPOSED);
                        this.direct.lazySet(DisposableHelper.DISPOSED);
                    }
                } catch (Throwable th) {
                    ii2.o(th);
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class ExecutorWorker extends qk2.c implements Runnable {
        public final boolean c;
        public final boolean e;
        public final Executor m;
        public volatile boolean o;
        public final AtomicInteger p = new AtomicInteger();
        public final v10 q = new v10();
        public final MpscLinkedQueue n = new MpscLinkedQueue();

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public static final class BooleanRunnable extends AtomicBoolean implements Runnable, wj0 {
            private static final long serialVersionUID = -2421395018820541164L;
            final Runnable actual;

            public BooleanRunnable(Runnable runnable) {
                this.actual = runnable;
            }

            @Override // defpackage.wj0
            public void dispose() {
                lazySet(true);
            }

            @Override // defpackage.wj0
            public boolean isDisposed() {
                return get();
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get()) {
                    return;
                }
                try {
                    this.actual.run();
                    lazySet(true);
                } catch (Throwable th) {
                    try {
                        ii2.o(th);
                        throw th;
                    } catch (Throwable th2) {
                        lazySet(true);
                        throw th2;
                    }
                }
            }
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public static final class InterruptibleRunnable extends AtomicInteger implements Runnable, wj0 {
            static final int FINISHED = 2;
            static final int INTERRUPTED = 4;
            static final int INTERRUPTING = 3;
            static final int READY = 0;
            static final int RUNNING = 1;
            private static final long serialVersionUID = -3603436687413320876L;
            final Runnable run;
            final yj0 tasks;
            volatile Thread thread;

            public InterruptibleRunnable(Runnable runnable, yj0 yj0Var) {
                this.run = runnable;
                this.tasks = yj0Var;
            }

            public void cleanup() {
                yj0 yj0Var = this.tasks;
                if (yj0Var != null) {
                    yj0Var.c(this);
                }
            }

            @Override // defpackage.wj0
            public void dispose() {
                while (true) {
                    int i = get();
                    if (i >= 2) {
                        return;
                    }
                    if (i == 0) {
                        if (compareAndSet(0, 4)) {
                            cleanup();
                            return;
                        }
                    } else if (compareAndSet(1, 3)) {
                        Thread thread = this.thread;
                        if (thread != null) {
                            thread.interrupt();
                            this.thread = null;
                        }
                        set(4);
                        cleanup();
                        return;
                    }
                }
            }

            @Override // defpackage.wj0
            public boolean isDisposed() {
                return get() >= 2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get() == 0) {
                    this.thread = Thread.currentThread();
                    if (!compareAndSet(0, 1)) {
                        this.thread = null;
                        return;
                    }
                    try {
                        this.run.run();
                        this.thread = null;
                        if (compareAndSet(1, 2)) {
                            cleanup();
                            return;
                        }
                        while (get() == 3) {
                            Thread.yield();
                        }
                        Thread.interrupted();
                    } catch (Throwable th) {
                        try {
                            ii2.o(th);
                            throw th;
                        } catch (Throwable th2) {
                            this.thread = null;
                            if (compareAndSet(1, 2)) {
                                cleanup();
                            } else {
                                while (get() == 3) {
                                    Thread.yield();
                                }
                                Thread.interrupted();
                            }
                            throw th2;
                        }
                    }
                }
            }
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public final class a implements Runnable {
            public final SequentialDisposable c;
            public final Runnable e;

            public a(SequentialDisposable sequentialDisposable, Runnable runnable) {
                this.c = sequentialDisposable;
                this.e = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.c.replace(ExecutorWorker.this.b(this.e));
            }
        }

        public ExecutorWorker(Executor executor, boolean z, boolean z2) {
            this.m = executor;
            this.c = z;
            this.e = z2;
        }

        @Override // qk2.c
        public wj0 b(Runnable runnable) {
            wj0 booleanRunnable;
            if (this.o) {
                return EmptyDisposable.INSTANCE;
            }
            Runnable runnableQ = ii2.q(runnable);
            if (this.c) {
                booleanRunnable = new InterruptibleRunnable(runnableQ, this.q);
                this.q.a(booleanRunnable);
            } else {
                booleanRunnable = new BooleanRunnable(runnableQ);
            }
            this.n.offer(booleanRunnable);
            if (this.p.getAndIncrement() != 0) {
                return booleanRunnable;
            }
            try {
                this.m.execute(this);
                return booleanRunnable;
            } catch (RejectedExecutionException e) {
                this.o = true;
                this.n.clear();
                ii2.o(e);
                return EmptyDisposable.INSTANCE;
            }
        }

        @Override // qk2.c
        public wj0 c(Runnable runnable, long j, TimeUnit timeUnit) {
            if (j <= 0) {
                return b(runnable);
            }
            if (this.o) {
                return EmptyDisposable.INSTANCE;
            }
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(new a(sequentialDisposable2, ii2.q(runnable)), this.q);
            this.q.a(scheduledRunnable);
            Executor executor = this.m;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    scheduledRunnable.setFuture(((ScheduledExecutorService) executor).schedule((Callable) scheduledRunnable, j, timeUnit));
                } catch (RejectedExecutionException e) {
                    this.o = true;
                    ii2.o(e);
                    return EmptyDisposable.INSTANCE;
                }
            } else {
                scheduledRunnable.setFuture(new zj0(ExecutorScheduler.f.e(scheduledRunnable, j, timeUnit)));
            }
            sequentialDisposable.replace(scheduledRunnable);
            return sequentialDisposable2;
        }

        @Override // defpackage.wj0
        public void dispose() {
            if (this.o) {
                return;
            }
            this.o = true;
            this.q.dispose();
            if (this.p.getAndIncrement() == 0) {
                this.n.clear();
            }
        }

        public void e() {
            MpscLinkedQueue mpscLinkedQueue = this.n;
            int iAddAndGet = 1;
            while (!this.o) {
                while (true) {
                    Runnable runnable = (Runnable) mpscLinkedQueue.poll();
                    if (runnable == null) {
                        break;
                    }
                    runnable.run();
                    if (this.o) {
                        mpscLinkedQueue.clear();
                        return;
                    }
                }
                if (this.o) {
                    mpscLinkedQueue.clear();
                    return;
                } else {
                    iAddAndGet = this.p.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            mpscLinkedQueue.clear();
        }

        public void f() {
            MpscLinkedQueue mpscLinkedQueue = this.n;
            if (this.o) {
                mpscLinkedQueue.clear();
                return;
            }
            ((Runnable) mpscLinkedQueue.poll()).run();
            if (this.o) {
                mpscLinkedQueue.clear();
            } else if (this.p.decrementAndGet() != 0) {
                this.m.execute(this);
            }
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.o;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.e) {
                f();
            } else {
                e();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class a implements Runnable {
        public final DelayedRunnable c;

        public a(DelayedRunnable delayedRunnable) {
            this.c = delayedRunnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            DelayedRunnable delayedRunnable = this.c;
            delayedRunnable.direct.replace(ExecutorScheduler.this.d(delayedRunnable));
        }
    }

    public ExecutorScheduler(Executor executor, boolean z, boolean z2) {
        this.e = executor;
        this.c = z;
        this.d = z2;
    }

    @Override // defpackage.qk2
    public qk2.c c() {
        return new ExecutorWorker(this.e, this.c, this.d);
    }

    @Override // defpackage.qk2
    public wj0 d(Runnable runnable) {
        Runnable runnableQ = ii2.q(runnable);
        try {
            if (this.e instanceof ExecutorService) {
                ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnableQ, this.c);
                scheduledDirectTask.setFuture(((ExecutorService) this.e).submit(scheduledDirectTask));
                return scheduledDirectTask;
            }
            if (this.c) {
                ExecutorWorker.InterruptibleRunnable interruptibleRunnable = new ExecutorWorker.InterruptibleRunnable(runnableQ, null);
                this.e.execute(interruptibleRunnable);
                return interruptibleRunnable;
            }
            ExecutorWorker.BooleanRunnable booleanRunnable = new ExecutorWorker.BooleanRunnable(runnableQ);
            this.e.execute(booleanRunnable);
            return booleanRunnable;
        } catch (RejectedExecutionException e) {
            ii2.o(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // defpackage.qk2
    public wj0 e(Runnable runnable, long j, TimeUnit timeUnit) {
        Runnable runnableQ = ii2.q(runnable);
        if (!(this.e instanceof ScheduledExecutorService)) {
            DelayedRunnable delayedRunnable = new DelayedRunnable(runnableQ);
            delayedRunnable.timed.replace(f.e(new a(delayedRunnable), j, timeUnit));
            return delayedRunnable;
        }
        try {
            ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnableQ, this.c);
            scheduledDirectTask.setFuture(((ScheduledExecutorService) this.e).schedule(scheduledDirectTask, j, timeUnit));
            return scheduledDirectTask;
        } catch (RejectedExecutionException e) {
            ii2.o(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // defpackage.qk2
    public wj0 f(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        if (!(this.e instanceof ScheduledExecutorService)) {
            return super.f(runnable, j, j2, timeUnit);
        }
        try {
            ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(ii2.q(runnable), this.c);
            scheduledDirectPeriodicTask.setFuture(((ScheduledExecutorService) this.e).scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e) {
            ii2.o(e);
            return EmptyDisposable.INSTANCE;
        }
    }
}
