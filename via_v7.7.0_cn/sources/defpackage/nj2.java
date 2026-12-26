package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class nj2 implements ax0, x73, ey {
    public static final zv0 p = zv0.b("proto");
    public final dl2 c;
    public final uy e;
    public final uy m;
    public final bx0 n;
    public final p92 o;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        Object apply(Object obj);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class c {
        public final String a;
        public final String b;

        public c(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface d {
        Object a();
    }

    public nj2(uy uyVar, uy uyVar2, bx0 bx0Var, dl2 dl2Var, p92 p92Var) {
        this.c = dl2Var;
        this.e = uyVar;
        this.m = uyVar2;
        this.n = bx0Var;
        this.o = p92Var;
    }

    public static zv0 C0(String str) {
        return str == null ? p : zv0.b(str);
    }

    public static String D0(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((r52) it.next()).c());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object E0(Cursor cursor, b bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static /* synthetic */ Object Y(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    public static /* synthetic */ Integer d0(final nj2 nj2Var, long j, SQLiteDatabase sQLiteDatabase) {
        nj2Var.getClass();
        String[] strArr = {String.valueOf(j)};
        E0(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: ri2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return nj2.l(this.a, (Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    public static /* synthetic */ Object e0(nj2 nj2Var, List list, kg3 kg3Var, Cursor cursor) {
        nj2Var.getClass();
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            boolean z = cursor.getInt(7) != 0;
            rw0.a aVarK = rw0.a().j(cursor.getString(1)).i(cursor.getLong(2)).k(cursor.getLong(3));
            if (z) {
                aVarK.h(new vv0(C0(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarK.h(new vv0(C0(cursor.getString(4)), nj2Var.A0(j)));
            }
            if (!cursor.isNull(6)) {
                aVarK.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(r52.a(j, kg3Var, aVarK.d()));
        }
        return null;
    }

    public static /* synthetic */ me3 f(long j, Cursor cursor) {
        cursor.moveToNext();
        return me3.c().c(cursor.getLong(0)).b(j).a();
    }

    public static /* synthetic */ Object f0(nj2 nj2Var, SQLiteDatabase sQLiteDatabase) {
        nj2Var.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + nj2Var.e.a()).execute();
        return null;
    }

    public static /* synthetic */ List g(nj2 nj2Var, kg3 kg3Var, SQLiteDatabase sQLiteDatabase) {
        List listW0 = nj2Var.w0(sQLiteDatabase, kg3Var, nj2Var.n.d());
        for (Priority priority : Priority.values()) {
            if (priority != kg3Var.d()) {
                int iD = nj2Var.n.d() - listW0.size();
                if (iD <= 0) {
                    break;
                }
                listW0.addAll(nj2Var.w0(sQLiteDatabase, kg3Var.f(priority), iD));
            }
        }
        return nj2Var.v0(listW0, nj2Var.x0(sQLiteDatabase, listW0));
    }

    public static /* synthetic */ fy g0(final nj2 nj2Var, String str, final Map map, final fy.a aVar, SQLiteDatabase sQLiteDatabase) {
        nj2Var.getClass();
        return (fy) E0(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: aj2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return nj2.r(this.a, map, aVar, (Cursor) obj);
            }
        });
    }

    public static /* synthetic */ List h(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(kg3.a().b(cursor.getString(1)).d(v82.b(cursor.getInt(2))).c(y0(cursor.getString(3))).a());
        }
        return arrayList;
    }

    public static /* synthetic */ Long h0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    public static /* synthetic */ me3 i0(final long j, SQLiteDatabase sQLiteDatabase) {
        return (me3) E0(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: ej2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return nj2.f(j, (Cursor) obj);
            }
        });
    }

    public static /* synthetic */ Object j(nj2 nj2Var, Cursor cursor) {
        nj2Var.getClass();
        while (cursor.moveToNext()) {
            nj2Var.d(cursor.getInt(0), LogEventDropped.Reason.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    public static /* synthetic */ SQLiteDatabase k(Throwable th) {
        throw new SynchronizationException("Timed out while trying to open db.", th);
    }

    public static /* synthetic */ Object l(nj2 nj2Var, Cursor cursor) {
        nj2Var.getClass();
        while (cursor.moveToNext()) {
            nj2Var.d(cursor.getInt(0), LogEventDropped.Reason.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    public static /* synthetic */ Object m(final nj2 nj2Var, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        nj2Var.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        E0(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: ui2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return nj2.j(this.a, (Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    public static /* synthetic */ Boolean n(nj2 nj2Var, kg3 kg3Var, SQLiteDatabase sQLiteDatabase) {
        Long lS0 = nj2Var.s0(sQLiteDatabase, kg3Var);
        return lS0 == null ? Boolean.FALSE : (Boolean) E0(nj2Var.n0().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lS0.toString()}), new b() { // from class: ti2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    public static /* synthetic */ Object o(long j, kg3 kg3Var, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{kg3Var.b(), String.valueOf(v82.a(kg3Var.d()))}) < 1) {
            contentValues.put("backend_name", kg3Var.b());
            contentValues.put("priority", Integer.valueOf(v82.a(kg3Var.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    public static /* synthetic */ byte[] p(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            byte[] bArr2 = (byte[]) arrayList.get(i);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    public static /* synthetic */ List q(SQLiteDatabase sQLiteDatabase) {
        return (List) E0(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: qi2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return nj2.h((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ fy r(nj2 nj2Var, Map map, fy.a aVar, Cursor cursor) {
        nj2Var.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            LogEventDropped.Reason reasonJ0 = nj2Var.j0(cursor.getInt(1));
            long j = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(LogEventDropped.c().c(reasonJ0).b(j).a());
        }
        nj2Var.z0(aVar, map);
        aVar.e(nj2Var.r0());
        aVar.d(nj2Var.o0());
        aVar.c((String) nj2Var.o.get());
        return aVar.b();
    }

    public static /* synthetic */ Long t(nj2 nj2Var, rw0 rw0Var, kg3 kg3Var, SQLiteDatabase sQLiteDatabase) {
        if (nj2Var.u0()) {
            nj2Var.d(1L, LogEventDropped.Reason.CACHE_FULL, rw0Var.j());
            return -1L;
        }
        long jL0 = nj2Var.l0(sQLiteDatabase, kg3Var);
        int iE = nj2Var.n.e();
        byte[] bArrA = rw0Var.e().a();
        boolean z = bArrA.length <= iE;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jL0));
        contentValues.put("transport_name", rw0Var.j());
        contentValues.put("timestamp_ms", Long.valueOf(rw0Var.f()));
        contentValues.put("uptime_ms", Long.valueOf(rw0Var.k()));
        contentValues.put("payload_encoding", rw0Var.e().b().a());
        contentValues.put("code", rw0Var.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z));
        contentValues.put("payload", z ? bArrA : new byte[0]);
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z) {
            int iCeil = (int) Math.ceil(((double) bArrA.length) / ((double) iE));
            for (int i = 1; i <= iCeil; i++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, (i - 1) * iE, Math.min(i * iE, bArrA.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry entry : rw0Var.i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", (String) entry.getKey());
            contentValues3.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    public static /* synthetic */ Object u(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    public static /* synthetic */ Long v(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    public static /* synthetic */ Object w(Throwable th) {
        throw new SynchronizationException("Timed out while trying to acquire the lock.", th);
    }

    public static /* synthetic */ Object x(String str, LogEventDropped.Reason reason, long j, SQLiteDatabase sQLiteDatabase) {
        if (((Boolean) E0(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(reason.getNumber())}), new b() { // from class: wi2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).getCount() > 0);
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(reason.getNumber())});
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("log_source", str);
        contentValues.put("reason", Integer.valueOf(reason.getNumber()));
        contentValues.put("events_dropped_count", Long.valueOf(j));
        sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        return null;
    }

    public static byte[] y0(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    @Override // defpackage.ax0
    public Iterable A(final kg3 kg3Var) {
        return (Iterable) t0(new b() { // from class: lj2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return nj2.g(this.a, kg3Var, (SQLiteDatabase) obj);
            }
        });
    }

    public final byte[] A0(long j) {
        return (byte[]) E0(n0().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num"), new b() { // from class: bj2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return nj2.p((Cursor) obj);
            }
        });
    }

    public final Object B0(d dVar, b bVar) {
        long jA = this.m.a();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e) {
                if (this.m.a() >= ((long) this.n.b()) + jA) {
                    return bVar.apply(e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // defpackage.ax0
    public Iterable E() {
        return (Iterable) t0(new b() { // from class: ij2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return nj2.q((SQLiteDatabase) obj);
            }
        });
    }

    @Override // defpackage.ax0
    public long F(kg3 kg3Var) {
        return ((Long) E0(n0().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{kg3Var.b(), String.valueOf(v82.a(kg3Var.d()))}), new b() { // from class: jj2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return nj2.h0((Cursor) obj);
            }
        })).longValue();
    }

    @Override // defpackage.ax0
    public r52 Q(final kg3 kg3Var, final rw0 rw0Var) {
        op1.c("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", kg3Var.d(), rw0Var.j(), kg3Var.b());
        long jLongValue = ((Long) t0(new b() { // from class: cj2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return nj2.t(this.a, rw0Var, kg3Var, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return r52.a(jLongValue, kg3Var, rw0Var);
    }

    @Override // defpackage.ax0
    public boolean S(final kg3 kg3Var) {
        return ((Boolean) t0(new b() { // from class: mj2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return nj2.n(this.a, kg3Var, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // defpackage.ax0
    public void W(final kg3 kg3Var, final long j) {
        t0(new b() { // from class: ni2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return nj2.o(j, kg3Var, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // defpackage.ax0
    public void X(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + D0(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            t0(new b() { // from class: kj2
                @Override // nj2.b
                public final Object apply(Object obj) {
                    return nj2.m(this.a, str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    @Override // defpackage.ey
    public void a() {
        t0(new b() { // from class: oi2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return nj2.f0(this.a, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // defpackage.ey
    public fy b() {
        final fy.a aVarE = fy.e();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (fy) t0(new b() { // from class: si2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return nj2.g0(this.a, str, map, aVarE, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.c.close();
    }

    @Override // defpackage.ey
    public void d(final long j, final LogEventDropped.Reason reason, final String str) {
        t0(new b() { // from class: pi2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return nj2.x(str, reason, j, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // defpackage.x73
    public Object e(x73.a aVar) {
        SQLiteDatabase sQLiteDatabaseN0 = n0();
        k0(sQLiteDatabaseN0);
        try {
            Object objA = aVar.a();
            sQLiteDatabaseN0.setTransactionSuccessful();
            return objA;
        } finally {
            sQLiteDatabaseN0.endTransaction();
        }
    }

    public final LogEventDropped.Reason j0(int i) {
        LogEventDropped.Reason reason = LogEventDropped.Reason.REASON_UNKNOWN;
        if (i == reason.getNumber()) {
            return reason;
        }
        LogEventDropped.Reason reason2 = LogEventDropped.Reason.MESSAGE_TOO_OLD;
        if (i == reason2.getNumber()) {
            return reason2;
        }
        LogEventDropped.Reason reason3 = LogEventDropped.Reason.CACHE_FULL;
        if (i == reason3.getNumber()) {
            return reason3;
        }
        LogEventDropped.Reason reason4 = LogEventDropped.Reason.PAYLOAD_TOO_BIG;
        if (i == reason4.getNumber()) {
            return reason4;
        }
        LogEventDropped.Reason reason5 = LogEventDropped.Reason.MAX_RETRIES_REACHED;
        if (i == reason5.getNumber()) {
            return reason5;
        }
        LogEventDropped.Reason reason6 = LogEventDropped.Reason.INVALID_PAYLOD;
        if (i == reason6.getNumber()) {
            return reason6;
        }
        LogEventDropped.Reason reason7 = LogEventDropped.Reason.SERVER_ERROR;
        if (i == reason7.getNumber()) {
            return reason7;
        }
        op1.b("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i));
        return reason;
    }

    public final void k0(final SQLiteDatabase sQLiteDatabase) {
        B0(new d() { // from class: mi2
            @Override // nj2.d
            public final Object a() {
                return nj2.u(sQLiteDatabase);
            }
        }, new b() { // from class: xi2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return nj2.w((Throwable) obj);
            }
        });
    }

    public final long l0(SQLiteDatabase sQLiteDatabase, kg3 kg3Var) {
        Long lS0 = s0(sQLiteDatabase, kg3Var);
        if (lS0 != null) {
            return lS0.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", kg3Var.b());
        contentValues.put("priority", Integer.valueOf(v82.a(kg3Var.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (kg3Var.c() != null) {
            contentValues.put("extras", Base64.encodeToString(kg3Var.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    public long m0() {
        return p0() * q0();
    }

    public SQLiteDatabase n0() {
        final dl2 dl2Var = this.c;
        Objects.requireNonNull(dl2Var);
        return (SQLiteDatabase) B0(new d() { // from class: fj2
            @Override // nj2.d
            public final Object a() {
                return dl2Var.getWritableDatabase();
            }
        }, new b() { // from class: gj2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return nj2.k((Throwable) obj);
            }
        });
    }

    public final ca1 o0() {
        return ca1.b().b(y43.c().b(m0()).c(bx0.a.f()).a()).a();
    }

    public final long p0() {
        return n0().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    public final long q0() {
        return n0().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    public final me3 r0() {
        final long jA = this.e.a();
        return (me3) t0(new b() { // from class: dj2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return nj2.i0(jA, (SQLiteDatabase) obj);
            }
        });
    }

    public final Long s0(SQLiteDatabase sQLiteDatabase, kg3 kg3Var) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(kg3Var.b(), String.valueOf(v82.a(kg3Var.d()))));
        if (kg3Var.c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(kg3Var.c(), 0));
        } else {
            sb.append(" and extras is null");
        }
        return (Long) E0(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: zi2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return nj2.v((Cursor) obj);
            }
        });
    }

    public Object t0(b bVar) {
        SQLiteDatabase sQLiteDatabaseN0 = n0();
        sQLiteDatabaseN0.beginTransaction();
        try {
            Object objApply = bVar.apply(sQLiteDatabaseN0);
            sQLiteDatabaseN0.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseN0.endTransaction();
        }
    }

    public final boolean u0() {
        return p0() * q0() >= this.n.f();
    }

    public final List v0(List list, Map map) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            r52 r52Var = (r52) listIterator.next();
            if (map.containsKey(Long.valueOf(r52Var.c()))) {
                rw0.a aVarL = r52Var.b().l();
                for (c cVar : (Set) map.get(Long.valueOf(r52Var.c()))) {
                    aVarL.c(cVar.a, cVar.b);
                }
                listIterator.set(r52.a(r52Var.c(), r52Var.d(), aVarL.d()));
            }
        }
        return list;
    }

    public final List w0(SQLiteDatabase sQLiteDatabase, final kg3 kg3Var, int i) {
        final ArrayList arrayList = new ArrayList();
        Long lS0 = s0(sQLiteDatabase, kg3Var);
        if (lS0 == null) {
            return arrayList;
        }
        E0(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lS0.toString()}, null, null, null, String.valueOf(i)), new b() { // from class: vi2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return nj2.e0(this.a, arrayList, kg3Var, (Cursor) obj);
            }
        });
        return arrayList;
    }

    public final Map x0(SQLiteDatabase sQLiteDatabase, List list) {
        final HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < list.size(); i++) {
            sb.append(((r52) list.get(i)).c());
            if (i < list.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        E0(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), new b() { // from class: yi2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return nj2.Y(map, (Cursor) obj);
            }
        });
        return map;
    }

    @Override // defpackage.ax0
    public int y() {
        final long jA = this.e.a() - this.n.c();
        return ((Integer) t0(new b() { // from class: hj2
            @Override // nj2.b
            public final Object apply(Object obj) {
                return nj2.d0(this.a, jA, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // defpackage.ax0
    public void z(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            n0().compileStatement("DELETE FROM events WHERE _id in " + D0(iterable)).execute();
        }
    }

    public final void z0(fy.a aVar, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            aVar.a(kp1.c().c((String) entry.getKey()).b((List) entry.getValue()).a());
        }
    }
}
