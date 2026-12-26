package defpackage;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class bq1 {
    public final LinkedHashMap a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    public bq1(int i) {
        if (i <= 0) {
            py1.a("maxSize <= 0");
            throw null;
        }
        this.c = i;
        this.a = new LinkedHashMap(0, 0.75f, true);
    }

    public Object a(Object obj) {
        return null;
    }

    public final void c() {
        j(-1);
    }

    public final Object d(Object obj) {
        Object objPut;
        if (obj == null) {
            di2.a("key == null");
            return null;
        }
        synchronized (this) {
            try {
                Object obj2 = this.a.get(obj);
                if (obj2 != null) {
                    this.g++;
                    return obj2;
                }
                this.h++;
                Object objA = a(obj);
                if (objA == null) {
                    return null;
                }
                synchronized (this) {
                    try {
                        this.e++;
                        objPut = this.a.put(obj, objA);
                        if (objPut != null) {
                            this.a.put(obj, objPut);
                        } else {
                            this.b += g(obj, objA);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (objPut != null) {
                    b(false, obj, objA, objPut);
                    return objPut;
                }
                j(this.c);
                return objA;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Object e(Object obj, Object obj2) {
        Object objPut;
        if (obj == null || obj2 == null) {
            di2.a("key == null || value == null");
            return null;
        }
        synchronized (this) {
            try {
                this.d++;
                this.b += g(obj, obj2);
                objPut = this.a.put(obj, obj2);
                if (objPut != null) {
                    this.b -= g(obj, objPut);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objPut != null) {
            b(false, obj, objPut, obj2);
        }
        j(this.c);
        return objPut;
    }

    public final Object f(Object obj) {
        Object objRemove;
        if (obj == null) {
            di2.a("key == null");
            return null;
        }
        synchronized (this) {
            try {
                objRemove = this.a.remove(obj);
                if (objRemove != null) {
                    this.b -= g(obj, objRemove);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objRemove != null) {
            b(false, obj, objRemove, null);
        }
        return objRemove;
    }

    public final int g(Object obj, Object obj2) {
        int iH = h(obj, obj2);
        if (iH >= 0) {
            return iH;
        }
        throw new IllegalStateException("Negative size: " + obj + "=" + obj2);
    }

    public int h(Object obj, Object obj2) {
        return 1;
    }

    public final synchronized Map i() {
        return new LinkedHashMap(this.a);
    }

    public void j(int i) {
        Object key;
        Object value;
        while (true) {
            synchronized (this) {
                try {
                    if (this.b < 0 || (this.a.isEmpty() && this.b != 0)) {
                        break;
                    }
                    if (this.b > i && !this.a.isEmpty()) {
                        Map.Entry entry = (Map.Entry) this.a.entrySet().iterator().next();
                        key = entry.getKey();
                        value = entry.getValue();
                        this.a.remove(key);
                        this.b -= g(key, value);
                        this.f++;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
            b(true, key, value, null);
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }

    public final synchronized String toString() {
        int i;
        int i2;
        try {
            i = this.g;
            i2 = this.h + i;
        } catch (Throwable th) {
            throw th;
        }
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.c), Integer.valueOf(this.g), Integer.valueOf(this.h), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }

    public void b(boolean z, Object obj, Object obj2, Object obj3) {
    }
}
