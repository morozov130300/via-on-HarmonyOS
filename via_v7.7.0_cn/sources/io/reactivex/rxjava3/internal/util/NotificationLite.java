package io.reactivex.rxjava3.internal.util;

import defpackage.ex1;
import defpackage.f73;
import defpackage.h73;
import defpackage.wj0;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public enum NotificationLite {
    COMPLETE;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class DisposableNotification implements Serializable {
        private static final long serialVersionUID = -7482590109178395495L;
        final wj0 upstream;

        public DisposableNotification(wj0 wj0Var) {
            this.upstream = wj0Var;
        }

        public String toString() {
            return "NotificationLite.Disposable[" + this.upstream + "]";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class ErrorNotification implements Serializable {
        private static final long serialVersionUID = -8759979445933046293L;
        final Throwable e;

        public ErrorNotification(Throwable th) {
            this.e = th;
        }

        public boolean equals(Object obj) {
            if (obj instanceof ErrorNotification) {
                return Objects.equals(this.e, ((ErrorNotification) obj).e);
            }
            return false;
        }

        public int hashCode() {
            return this.e.hashCode();
        }

        public String toString() {
            return "NotificationLite.Error[" + this.e + "]";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class SubscriptionNotification implements Serializable {
        private static final long serialVersionUID = -1322257508628817540L;
        final h73 upstream;

        public SubscriptionNotification(h73 h73Var) {
        }

        public String toString() {
            return "NotificationLite.Subscription[null]";
        }
    }

    public static <T> boolean accept(Object obj, f73 f73Var) {
        if (obj == COMPLETE) {
            f73Var.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            f73Var.onError(((ErrorNotification) obj).e);
            return true;
        }
        f73Var.onNext(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, ex1 ex1Var) {
        if (obj == COMPLETE) {
            ex1Var.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            ex1Var.onError(((ErrorNotification) obj).e);
            return true;
        }
        if (obj instanceof DisposableNotification) {
            ex1Var.onSubscribe(((DisposableNotification) obj).upstream);
            return false;
        }
        ex1Var.onNext(obj);
        return false;
    }

    public static Object complete() {
        return COMPLETE;
    }

    public static Object disposable(wj0 wj0Var) {
        return new DisposableNotification(wj0Var);
    }

    public static Object error(Throwable th) {
        return new ErrorNotification(th);
    }

    public static wj0 getDisposable(Object obj) {
        return ((DisposableNotification) obj).upstream;
    }

    public static Throwable getError(Object obj) {
        return ((ErrorNotification) obj).e;
    }

    public static h73 getSubscription(Object obj) {
        ((SubscriptionNotification) obj).getClass();
        return null;
    }

    public static boolean isComplete(Object obj) {
        return obj == COMPLETE;
    }

    public static boolean isDisposable(Object obj) {
        return obj instanceof DisposableNotification;
    }

    public static boolean isError(Object obj) {
        return obj instanceof ErrorNotification;
    }

    public static boolean isSubscription(Object obj) {
        return obj instanceof SubscriptionNotification;
    }

    public static Object subscription(h73 h73Var) {
        return new SubscriptionNotification(h73Var);
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T getValue(Object obj) {
        return obj;
    }

    public static <T> Object next(T t) {
        return t;
    }

    public static <T> boolean accept(Object obj, ex1 ex1Var) {
        if (obj == COMPLETE) {
            ex1Var.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            ex1Var.onError(((ErrorNotification) obj).e);
            return true;
        }
        ex1Var.onNext(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, f73 f73Var) {
        if (obj == COMPLETE) {
            f73Var.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            f73Var.onError(((ErrorNotification) obj).e);
            return true;
        }
        if (obj instanceof SubscriptionNotification) {
            f73Var.a(null);
            return false;
        }
        f73Var.onNext(obj);
        return false;
    }
}
