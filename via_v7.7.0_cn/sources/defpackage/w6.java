package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class w6 extends yy2 implements Map {
    public jq1 r;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends jq1 {
        public a() {
        }

        @Override // defpackage.jq1
        public void a() {
            w6.this.clear();
        }

        @Override // defpackage.jq1
        public Object b(int i, int i2) {
            return w6.this.e[(i << 1) + i2];
        }

        @Override // defpackage.jq1
        public Map c() {
            return w6.this;
        }

        @Override // defpackage.jq1
        public int d() {
            return w6.this.m;
        }

        @Override // defpackage.jq1
        public int e(Object obj) {
            return w6.this.g(obj);
        }

        @Override // defpackage.jq1
        public int f(Object obj) {
            return w6.this.i(obj);
        }

        @Override // defpackage.jq1
        public void g(Object obj, Object obj2) {
            w6.this.put(obj, obj2);
        }

        @Override // defpackage.jq1
        public void h(int i) {
            w6.this.k(i);
        }

        @Override // defpackage.jq1
        public Object i(int i, Object obj) {
            return w6.this.l(i, obj);
        }
    }

    public w6() {
    }

    @Override // java.util.Map
    public Set entrySet() {
        return n().l();
    }

    @Override // java.util.Map
    public Set keySet() {
        return n().m();
    }

    public final jq1 n() {
        jq1 jq1Var = this.r;
        if (jq1Var != null) {
            return jq1Var;
        }
        a aVar = new a();
        this.r = aVar;
        return aVar;
    }

    public boolean o(Collection collection) {
        return jq1.p(this, collection);
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        d(this.m + map.size());
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection values() {
        return n().n();
    }

    public w6(int i) {
        super(i);
    }
}
