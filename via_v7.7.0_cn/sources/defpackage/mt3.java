package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.a;
import com.google.android.gms.internal.measurement.b;
import com.google.android.gms.internal.measurement.c;
import com.google.android.gms.internal.measurement.e;
import com.google.android.gms.internal.measurement.o;
import com.google.android.gms.internal.measurement.q;
import com.google.android.gms.internal.measurement.t;
import com.google.android.gms.measurement.internal.zzac;
import com.google.android.gms.measurement.internal.zzau;
import com.google.android.gms.measurement.internal.zzlk;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class mt3 extends he4 {
    public static final String[] f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
    public static final String[] g = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    public static final String[] h = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;"};
    public static final String[] i = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    public static final String[] j = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    public static final String[] k = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] l = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] m = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    public final jt3 d;
    public final be4 e;

    public mt3(if4 if4Var) {
        super(if4Var);
        this.e = new be4(this.a.a());
        this.a.z();
        this.d = new jt3(this, this.a.c(), "google_app_measurement.db");
    }

    public static final void H(ContentValues contentValues, String str, Object obj) {
        c82.d("value");
        c82.h(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
            return;
        }
        if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else if (obj instanceof Double) {
            contentValues.put("value", (Double) obj);
        } else {
            py1.a("Invalid value type");
        }
    }

    /* JADX WARN: Code duplicated, block: B:82:0x01f5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public final void G(String str, long j2, long j3, cf4 cf4Var) throws Throwable {
        String string;
        String str2;
        String[] strArr;
        ?? r3 = "select app_id, metadata_fingerprint from raw_events where ";
        c82.h(cf4Var);
        h();
        i();
        ?? r4 = 0;
        String string2 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseP = P();
                try {
                    if (TextUtils.isEmpty(null)) {
                        Cursor cursorRawQuery = sQLiteDatabaseP.rawQuery("select app_id, metadata_fingerprint from raw_events where " + (j3 != -1 ? "rowid <= ? and " : "") + "app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;", j3 != -1 ? new String[]{String.valueOf(j3), String.valueOf(j2)} : new String[]{String.valueOf(j2)});
                        if (!cursorRawQuery.moveToFirst()) {
                            cursorRawQuery.close();
                            return;
                        } else {
                            string2 = cursorRawQuery.getString(0);
                            string = cursorRawQuery.getString(1);
                            cursorRawQuery.close();
                        }
                    } else {
                        Cursor cursorRawQuery2 = sQLiteDatabaseP.rawQuery("select metadata_fingerprint from raw_events where app_id = ?" + (j3 != -1 ? " and rowid <= ?" : "") + " order by rowid limit 1;", j3 != -1 ? new String[]{null, String.valueOf(j3)} : new String[]{null});
                        if (!cursorRawQuery2.moveToFirst()) {
                            cursorRawQuery2.close();
                            return;
                        } else {
                            string = cursorRawQuery2.getString(0);
                            cursorRawQuery2.close();
                        }
                    }
                    Cursor cursorQuery = sQLiteDatabaseP.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{string2, string}, null, null, "rowid", "2");
                    if (!cursorQuery.moveToFirst()) {
                        this.a.d().r().b("Raw event metadata record is missing. appId", w24.z(string2));
                        cursorQuery.close();
                        return;
                    }
                    try {
                        t tVar = (t) ((o54) mf4.E(t.S1(), cursorQuery.getBlob(0))).o();
                        if (cursorQuery.moveToNext()) {
                            this.a.d().w().b("Get multiple raw event metadata records, expected one. appId", w24.z(string2));
                        }
                        cursorQuery.close();
                        c82.h(tVar);
                        cf4Var.a = tVar;
                        if (j3 != -1) {
                            str2 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                            strArr = new String[]{string2, string, String.valueOf(j3)};
                        } else {
                            str2 = "app_id = ? and metadata_fingerprint = ?";
                            strArr = new String[]{string2, string};
                        }
                        Cursor cursorQuery2 = sQLiteDatabaseP.query("raw_events", new String[]{"rowid", "name", "timestamp", "data"}, str2, strArr, null, null, "rowid", null);
                        if (!cursorQuery2.moveToFirst()) {
                            this.a.d().w().b("Raw event data disappeared while in transaction. appId", w24.z(string2));
                            cursorQuery2.close();
                            return;
                        }
                        do {
                            long j4 = cursorQuery2.getLong(0);
                            try {
                                t44 t44Var = (t44) mf4.E(o.H(), cursorQuery2.getBlob(3));
                                t44Var.A(cursorQuery2.getString(1));
                                t44Var.E(cursorQuery2.getLong(2));
                                if (!cf4Var.a(j4, (o) t44Var.o())) {
                                    cursorQuery2.close();
                                    return;
                                }
                            } catch (IOException e) {
                                this.a.d().r().c("Data loss. Failed to merge raw event. appId", w24.z(string2), e);
                            }
                        } while (cursorQuery2.moveToNext());
                        cursorQuery2.close();
                    } catch (IOException e2) {
                        this.a.d().r().c("Data loss. Failed to merge raw event metadata. appId", w24.z(string2), e2);
                        cursorQuery.close();
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    this.a.d().r().c("Data loss. Error selecting raw event. appId", w24.z(null), e);
                    if (r3 != 0) {
                        r3.close();
                    }
                }
            } catch (Throwable th) {
                th = th;
                r4 = "select app_id, metadata_fingerprint from raw_events where ";
                if (r4 != 0) {
                    r4.close();
                }
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
            r3 = 0;
        } catch (Throwable th2) {
            th = th2;
            if (r4 != 0) {
                r4.close();
            }
            throw th;
        }
    }

    public final long I(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = P().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j2 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j2;
            } catch (SQLiteException e) {
                this.a.d().r().c("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final int J(String str, String str2) {
        c82.d(str);
        c82.d(str2);
        h();
        i();
        try {
            return P().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            this.a.d().r().d("Error deleting conditional property", w24.z(str), this.a.D().f(str2), e);
            return 0;
        }
    }

    public final long K(String str, String[] strArr, long j2) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = P().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return j2;
                }
                long j3 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j3;
            } catch (SQLiteException e) {
                this.a.d().r().c("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public final long L(String str, String str2) {
        c82.d(str);
        c82.d("first_open_count");
        h();
        i();
        SQLiteDatabase sQLiteDatabaseP = P();
        sQLiteDatabaseP.beginTransaction();
        long j2 = 0;
        try {
            try {
                long jK = K("select first_open_count from app2 where app_id=?", new String[]{str}, -1L);
                if (jK == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (sQLiteDatabaseP.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                        this.a.d().r().c("Failed to insert column (got -1). appId", w24.z(str), "first_open_count");
                        return -1L;
                    }
                    jK = 0;
                    this.a.d().r().d("Error inserting column. appId", w24.z(str), "first_open_count", e);
                    return j2;
                }
                try {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put("first_open_count", Long.valueOf(1 + jK));
                    if (sQLiteDatabaseP.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                        this.a.d().r().c("Failed to update column (got 0). appId", w24.z(str), "first_open_count");
                        return -1L;
                    }
                    sQLiteDatabaseP.setTransactionSuccessful();
                    return jK;
                } catch (SQLiteException e) {
                    e = e;
                    j2 = jK;
                }
            } finally {
                sQLiteDatabaseP.endTransaction();
            }
        } catch (SQLiteException e2) {
            e = e2;
        }
    }

    public final long M() {
        return K("select max(bundle_end_timestamp) from queue", null, 0L);
    }

    public final long N() {
        return K("select max(timestamp) from raw_events", null, 0L);
    }

    public final long O(String str) {
        c82.d(str);
        return K("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    public final SQLiteDatabase P() {
        h();
        try {
            return this.d.getWritableDatabase();
        } catch (SQLiteException e) {
            this.a.d().w().b("Error opening database", e);
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00dc  */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x00bf: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:192), block:B:38:0x00bf */
    public final Bundle Q(String str) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursor;
        h();
        i();
        Cursor cursor2 = null;
        try {
            try {
                cursorRawQuery = P().rawQuery("select parameters from default_event_params where app_id=?", new String[]{str});
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        this.a.d().v().a("Default event parameters not found");
                        cursorRawQuery.close();
                        return null;
                    }
                    try {
                        o oVar = (o) ((t44) mf4.E(o.H(), cursorRawQuery.getBlob(0))).o();
                        this.b.g0();
                        List<q> listL = oVar.L();
                        Bundle bundle = new Bundle();
                        for (q qVar : listL) {
                            String strJ = qVar.J();
                            if (qVar.W()) {
                                bundle.putDouble(strJ, qVar.D());
                            } else if (qVar.X()) {
                                bundle.putFloat(strJ, qVar.E());
                            } else if (qVar.a0()) {
                                bundle.putString(strJ, qVar.K());
                            } else if (qVar.Y()) {
                                bundle.putLong(strJ, qVar.G());
                            }
                        }
                        cursorRawQuery.close();
                        return bundle;
                    } catch (IOException e) {
                        this.a.d().r().c("Failed to retrieve default event parameters. appId", w24.z(str), e);
                        cursorRawQuery.close();
                        return null;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    this.a.d().r().b("Error selecting default event parameters", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    public final d74 R(String str) {
        Cursor cursorQuery;
        c82.d(str);
        h();
        i();
        Cursor cursor = null;
        try {
            cursorQuery = P().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token", "sgtm_upload_enabled", "target_os_version", "session_stitching_token_hash"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    d74 d74Var = new d74(this.b.b0(), str);
                    boolean z = false;
                    d74Var.j(cursorQuery.getString(0));
                    d74Var.y(cursorQuery.getString(1));
                    d74Var.H(cursorQuery.getString(2));
                    d74Var.D(cursorQuery.getLong(3));
                    d74Var.E(cursorQuery.getLong(4));
                    d74Var.C(cursorQuery.getLong(5));
                    d74Var.l(cursorQuery.getString(6));
                    d74Var.k(cursorQuery.getString(7));
                    d74Var.z(cursorQuery.getLong(8));
                    d74Var.u(cursorQuery.getLong(9));
                    d74Var.F(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                    d74Var.t(cursorQuery.getLong(11));
                    d74Var.r(cursorQuery.getLong(12));
                    d74Var.q(cursorQuery.getLong(13));
                    d74Var.o(cursorQuery.getLong(14));
                    d74Var.n(cursorQuery.getLong(15));
                    d74Var.w(cursorQuery.getLong(16));
                    d74Var.m(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                    d74Var.x(cursorQuery.getString(18));
                    d74Var.p(cursorQuery.getLong(19));
                    d74Var.s(cursorQuery.getLong(20));
                    d74Var.B(cursorQuery.getString(21));
                    d74Var.i(cursorQuery.isNull(23) || cursorQuery.getInt(23) != 0);
                    d74Var.h(cursorQuery.getString(24));
                    d74Var.v(cursorQuery.isNull(25) ? 0L : cursorQuery.getLong(25));
                    if (!cursorQuery.isNull(26)) {
                        d74Var.I(Arrays.asList(cursorQuery.getString(26).split(",", -1)));
                    }
                    cl4.b();
                    if (this.a.z().B(str, a24.q0) || this.a.z().B(null, a24.o0)) {
                        d74Var.J(cursorQuery.getString(28));
                    }
                    rl4.b();
                    if (this.a.z().B(null, a24.s0)) {
                        if (!cursorQuery.isNull(29) && cursorQuery.getInt(29) != 0) {
                            z = true;
                        }
                        d74Var.L(z);
                    }
                    dk4.b();
                    if (this.a.z().B(null, a24.G0)) {
                        d74Var.M(cursorQuery.getLong(30));
                    }
                    if (this.a.z().B(null, a24.J0)) {
                        d74Var.K(cursorQuery.getLong(31));
                    }
                    d74Var.f();
                    if (cursorQuery.moveToNext()) {
                        this.a.d().r().b("Got multiple records for app, expected one. appId", w24.z(str));
                    }
                    cursorQuery.close();
                    return d74Var;
                } catch (SQLiteException e) {
                    e = e;
                    this.a.d().r().c("Error querying app. appId", w24.z(str), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor = cursorQuery;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
        }
        th = th;
        cursor = cursorQuery;
        if (cursor != null) {
            cursor.close();
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x012a  */
    public final zzac S(String str, String str2) throws Throwable {
        String str3;
        Cursor cursorQuery;
        c82.d(str);
        c82.d(str2);
        h();
        i();
        Cursor cursor = null;
        try {
            cursorQuery = P().query("conditional_properties", new String[]{"origin", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    String str4 = string;
                    Object objY = Y(cursorQuery, 1);
                    boolean z = cursorQuery.getInt(2) != 0;
                    String string2 = cursorQuery.getString(3);
                    long j2 = cursorQuery.getLong(4);
                    mf4 mf4VarG0 = this.b.g0();
                    byte[] blob = cursorQuery.getBlob(5);
                    Parcelable.Creator<zzau> creator = zzau.CREATOR;
                    zzau zzauVar = (zzau) mf4VarG0.B(blob, creator);
                    long j3 = cursorQuery.getLong(6);
                    zzau zzauVar2 = (zzau) this.b.g0().B(cursorQuery.getBlob(7), creator);
                    long j4 = cursorQuery.getLong(8);
                    long j5 = cursorQuery.getLong(9);
                    zzau zzauVar3 = (zzau) this.b.g0().B(cursorQuery.getBlob(10), creator);
                    str3 = str2;
                    try {
                        zzac zzacVar = new zzac(str, str4, new zzlk(str3, j4, objY, str4), j3, z, string2, zzauVar, j2, zzauVar2, j5, zzauVar3);
                        if (cursorQuery.moveToNext()) {
                            this.a.d().r().c("Got multiple records for conditional property, expected one", w24.z(str), this.a.D().f(str3));
                        }
                        cursorQuery.close();
                        return zzacVar;
                    } catch (SQLiteException e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e2) {
                e = e2;
                str3 = str2;
            }
        } catch (SQLiteException e3) {
            e = e3;
            str3 = str2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        this.a.d().r().d("Error querying conditional property", w24.z(str), this.a.D().f(str3), e);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public final ht3 T(long j2, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return U(j2, str, 1L, false, false, z3, false, z5);
    }

    public final ht3 U(long j2, String str, long j3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        c82.d(str);
        h();
        i();
        String[] strArr = {str};
        ht3 ht3Var = new ht3();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseP = P();
                Cursor cursorQuery = sQLiteDatabaseP.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    this.a.d().w().b("Not updating daily counts, app is not known. appId", w24.z(str));
                    cursorQuery.close();
                    return ht3Var;
                }
                if (cursorQuery.getLong(0) == j2) {
                    ht3Var.b = cursorQuery.getLong(1);
                    ht3Var.a = cursorQuery.getLong(2);
                    ht3Var.c = cursorQuery.getLong(3);
                    ht3Var.d = cursorQuery.getLong(4);
                    ht3Var.e = cursorQuery.getLong(5);
                }
                if (z) {
                    ht3Var.b += j3;
                }
                if (z2) {
                    ht3Var.a += j3;
                }
                if (z3) {
                    ht3Var.c += j3;
                }
                if (z4) {
                    ht3Var.d += j3;
                }
                if (z5) {
                    ht3Var.e += j3;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j2));
                contentValues.put("daily_public_events_count", Long.valueOf(ht3Var.a));
                contentValues.put("daily_events_count", Long.valueOf(ht3Var.b));
                contentValues.put("daily_conversions_count", Long.valueOf(ht3Var.c));
                contentValues.put("daily_error_events_count", Long.valueOf(ht3Var.d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(ht3Var.e));
                sQLiteDatabaseP.update("apps", contentValues, "app_id=?", strArr);
                cursorQuery.close();
                return ht3Var;
            } catch (SQLiteException e) {
                this.a.d().r().c("Error updating daily counts. appId", w24.z(str), e);
                if (0 != 0) {
                    cursor.close();
                }
                return ht3Var;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                throw th;
            }
            cursor.close();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0133  */
    /* JADX WARN: Multi-variable type inference failed */
    public final yt3 V(String str, String str2) {
        Cursor cursorQuery;
        Boolean boolValueOf;
        c82.d(str);
        c82.d(str2);
        h();
        i();
        SQLiteCursor sQLiteCursor = 0;
        try {
            try {
                cursorQuery = P().query("events", (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j2 = cursorQuery.getLong(0);
                    long j3 = cursorQuery.getLong(1);
                    long j4 = cursorQuery.getLong(2);
                    long j5 = cursorQuery.isNull(3) ? 0L : cursorQuery.getLong(3);
                    Long lValueOf = cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4));
                    Long lValueOf2 = cursorQuery.isNull(5) ? null : Long.valueOf(cursorQuery.getLong(5));
                    Long lValueOf3 = cursorQuery.isNull(6) ? null : Long.valueOf(cursorQuery.getLong(6));
                    if (cursorQuery.isNull(7)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(cursorQuery.getLong(7) == 1);
                    }
                    yt3 yt3Var = new yt3(str, str2, j2, j3, cursorQuery.isNull(8) ? 0L : cursorQuery.getLong(8), j4, j5, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                    if (cursorQuery.moveToNext()) {
                        this.a.d().r().b("Got multiple records for event aggregates, expected one. appId", w24.z(str));
                    }
                    cursorQuery.close();
                    return yt3Var;
                } catch (SQLiteException e) {
                    e = e;
                    this.a.d().r().d("Error querying events. appId", w24.z(str), this.a.D().d(str2), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                sQLiteCursor = "current_bundle_count";
                if (sQLiteCursor != 0) {
                    sQLiteCursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (sQLiteCursor != 0) {
                sQLiteCursor.close();
            }
            throw th;
        }
    }

    public final pf4 X(String str, String str2) {
        Throwable th;
        String str3;
        String str4;
        SQLiteException sQLiteException;
        Cursor cursorQuery;
        c82.d(str);
        c82.d(str2);
        h();
        i();
        Cursor cursor = null;
        try {
            cursorQuery = P().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j2 = cursorQuery.getLong(0);
                    Object objY = Y(cursorQuery, 1);
                    if (objY == null) {
                        cursorQuery.close();
                        return null;
                    }
                    str3 = str;
                    str4 = str2;
                    try {
                        pf4 pf4Var = new pf4(str3, cursorQuery.getString(2), str4, j2, objY);
                        if (cursorQuery.moveToNext()) {
                            this.a.d().r().b("Got multiple records for user property, expected one. appId", w24.z(str3));
                        }
                        cursorQuery.close();
                        return pf4Var;
                    } catch (SQLiteException e) {
                        e = e;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    str3 = str;
                    str4 = str2;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor == null) {
                    throw th;
                }
                cursor.close();
                throw th;
            }
            sQLiteException = e;
        } catch (SQLiteException e3) {
            str3 = str;
            str4 = str2;
            sQLiteException = e3;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
        }
        this.a.d().r().d("Error querying user property. appId", w24.z(str3), this.a.D().f(str4), sQLiteException);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public final Object Y(Cursor cursor, int i2) {
        int type = cursor.getType(i2);
        if (type == 0) {
            this.a.d().r().a("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i2));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i2));
        }
        if (type == 3) {
            return cursor.getString(i2);
        }
        p54 p54Var = this.a;
        if (type != 4) {
            p54Var.d().r().b("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
            return null;
        }
        p54Var.d().r().a("Loaded invalid blob type value, ignoring it");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final String Z() throws Throwable {
        SQLiteException e;
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseP = P();
        ?? r1 = 0;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseP.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        cursorRawQuery.close();
                        return null;
                    }
                    String string = cursorRawQuery.getString(0);
                    cursorRawQuery.close();
                    return string;
                } catch (SQLiteException e2) {
                    e = e2;
                    this.a.d().r().b("Database error getting next bundle app id", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                r1 = sQLiteDatabaseP;
                th = th;
                if (r1 != 0) {
                    r1.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (r1 != 0) {
                r1.close();
            }
            throw th;
        }
    }

    public final List a0(String str, String str2, String str3) {
        c82.d(str);
        h();
        i();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return b0(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final List b0(String str, String[] strArr) {
        h();
        i();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                this.a.z();
                cursorQuery = P().query("conditional_properties", new String[]{"app_id", "origin", "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, str, strArr, null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                do {
                    int size = arrayList.size();
                    this.a.z();
                    if (size >= 1000) {
                        t24 t24VarR = this.a.d().r();
                        this.a.z();
                        t24VarR.b("Read more than the max allowed conditional properties, ignoring extra", 1000);
                        break;
                    }
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    String string3 = cursorQuery.getString(2);
                    Object objY = Y(cursorQuery, 3);
                    boolean z = cursorQuery.getInt(4) != 0;
                    String string4 = cursorQuery.getString(5);
                    long j2 = cursorQuery.getLong(6);
                    mf4 mf4VarG0 = this.b.g0();
                    byte[] blob = cursorQuery.getBlob(7);
                    Parcelable.Creator<zzau> creator = zzau.CREATOR;
                    zzau zzauVar = (zzau) mf4VarG0.B(blob, creator);
                    arrayList.add(new zzac(string, string2, new zzlk(string3, cursorQuery.getLong(10), objY, string2), cursorQuery.getLong(8), z, string4, zzauVar, j2, (zzau) this.b.g0().B(cursorQuery.getBlob(9), creator), cursorQuery.getLong(11), (zzau) this.b.g0().B(cursorQuery.getBlob(12), creator)));
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e) {
                this.a.d().r().b("Error querying conditional user property value", e);
                List list = Collections.EMPTY_LIST;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return list;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public final List c0(String str) {
        String str2;
        c82.d(str);
        h();
        i();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                this.a.z();
                cursorQuery = P().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return arrayList;
                    }
                    while (true) {
                        String string = cursorQuery.getString(0);
                        String string2 = cursorQuery.getString(1);
                        if (string2 == null) {
                            string2 = "";
                        }
                        String str3 = string2;
                        long j2 = cursorQuery.getLong(2);
                        Object objY = Y(cursorQuery, 3);
                        if (objY == null) {
                            this.a.d().r().b("Read invalid user property value, ignoring it. appId", w24.z(str));
                            str2 = str;
                        } else {
                            str2 = str;
                            arrayList.add(new pf4(str2, str3, string, j2, objY));
                        }
                        try {
                            if (!cursorQuery.moveToNext()) {
                                cursorQuery.close();
                                return arrayList;
                            }
                            str = str2;
                        } catch (SQLiteException e) {
                            e = e;
                        }
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    str2 = str;
                }
            } catch (Throwable th) {
                if (cursorQuery == null) {
                    throw th;
                }
                cursorQuery.close();
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            str2 = str;
        }
        this.a.d().r().c("Error querying user properties. appId", w24.z(str2), e);
        List list = Collections.EMPTY_LIST;
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return list;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0121  */
    public final List d0(String str, String str2, String str3) {
        String str4;
        c82.d(str);
        h();
        i();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                ArrayList arrayList2 = new ArrayList(3);
                String str5 = str;
                arrayList2.add(str5);
                StringBuilder sb = new StringBuilder("app_id=?");
                if (TextUtils.isEmpty(str2)) {
                    str4 = str2;
                } else {
                    str4 = str2;
                    try {
                        arrayList2.add(str4);
                        sb.append(" and origin=?");
                    } catch (SQLiteException e) {
                        e = e;
                        this.a.d().r().d("(2)Error querying user properties", w24.z(str), str4, e);
                        List list = Collections.EMPTY_LIST;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return list;
                    }
                }
                if (!TextUtils.isEmpty(str3)) {
                    arrayList2.add(str3 + "*");
                    sb.append(" and name glob ?");
                }
                String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
                String string = sb.toString();
                this.a.z();
                cursorQuery = P().query("user_attributes", new String[]{"name", "set_timestamp", "value", "origin"}, string, strArr, null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (true) {
                    int size = arrayList.size();
                    this.a.z();
                    if (size >= 1000) {
                        t24 t24VarR = this.a.d().r();
                        this.a.z();
                        t24VarR.b("Read more than the max allowed user properties, ignoring excess", 1000);
                        break;
                    }
                    String string2 = cursorQuery.getString(0);
                    long j2 = cursorQuery.getLong(1);
                    Object objY = Y(cursorQuery, 2);
                    String string3 = cursorQuery.getString(3);
                    if (objY == null) {
                        try {
                            this.a.d().r().d("(2)Read invalid user property value, ignoring it", w24.z(str5), string3, str3);
                        } catch (SQLiteException e2) {
                            e = e2;
                            str4 = string3;
                            this.a.d().r().d("(2)Error querying user properties", w24.z(str), str4, e);
                            List list2 = Collections.EMPTY_LIST;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return list2;
                        }
                    } else {
                        arrayList.add(new pf4(str5, string3, string2, j2, objY));
                    }
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    str5 = str;
                    str4 = string3;
                }
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e3) {
                e = e3;
                str4 = str2;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public final void e0() {
        i();
        P().beginTransaction();
    }

    public final void f0() {
        i();
        P().endTransaction();
    }

    public final void g0(List list) {
        h();
        i();
        c82.h(list);
        c82.j(list.size());
        if (u()) {
            String str = "(" + TextUtils.join(",", list) + ")";
            if (I("SELECT COUNT(1) FROM queue WHERE rowid IN " + str + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                this.a.d().w().a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                P().execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + str + " AND (retry_count IS NULL OR retry_count < 2147483647)");
            } catch (SQLiteException e) {
                this.a.d().r().b("Error incrementing retry count. error", e);
            }
        }
    }

    public final void h0() {
        h();
        i();
        if (u()) {
            long jA = this.b.e0().e.a();
            long jB = this.a.a().b();
            long jAbs = Math.abs(jB - jA);
            this.a.z();
            if (jAbs > ((Long) a24.A.a(null)).longValue()) {
                this.b.e0().e.b(jB);
                h();
                i();
                if (u()) {
                    SQLiteDatabase sQLiteDatabaseP = P();
                    String strValueOf = String.valueOf(this.a.a().a());
                    this.a.z();
                    int iDelete = sQLiteDatabaseP.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{strValueOf, String.valueOf(at3.i())});
                    if (iDelete > 0) {
                        this.a.d().v().b("Deleted stale rows. rowsDeleted", Integer.valueOf(iDelete));
                    }
                }
            }
        }
    }

    @Override // defpackage.he4
    public final boolean l() {
        return false;
    }

    public final void m(String str, String str2) {
        c82.d(str);
        c82.d(str2);
        h();
        i();
        try {
            P().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            this.a.d().r().d("Error deleting user property. appId", w24.z(str), this.a.D().f(str2), e);
        }
    }

    public final void n(String str, List list) throws Throwable {
        SQLiteDatabase sQLiteDatabase;
        boolean z;
        c82.h(list);
        for (int i2 = 0; i2 < list.size(); i2++) {
            d24 d24Var = (d24) ((a) list.get(i2)).m();
            if (d24Var.s() != 0) {
                for (int i3 = 0; i3 < d24Var.s(); i3++) {
                    g24 g24Var = (g24) d24Var.w(i3).m();
                    g24 g24Var2 = (g24) g24Var.clone();
                    String strB = k74.b(g24Var.w());
                    if (strB != null) {
                        g24Var2.t(strB);
                        z = true;
                    } else {
                        z = false;
                    }
                    int i4 = 0;
                    while (i4 < g24Var.s()) {
                        c cVarV = g24Var.v(i4);
                        g24 g24Var3 = g24Var;
                        boolean z2 = z;
                        String strA = na4.a(cVarV.H(), m74.a, m74.b);
                        if (strA != null) {
                            j24 j24Var = (j24) cVarV.m();
                            j24Var.s(strA);
                            g24Var2.u(i4, (c) j24Var.o());
                            z = true;
                        } else {
                            z = z2;
                        }
                        i4++;
                        g24Var = g24Var3;
                    }
                    if (z) {
                        d24Var.u(i3, g24Var2);
                        list.set(i2, (a) d24Var.o());
                    }
                }
            }
            if (d24Var.t() != 0) {
                for (int i5 = 0; i5 < d24Var.t(); i5++) {
                    e eVarX = d24Var.x(i5);
                    String strA2 = na4.a(eVarX.H(), o74.a, o74.b);
                    if (strA2 != null) {
                        v24 v24Var = (v24) eVarX.m();
                        v24Var.s(strA2);
                        d24Var.v(i5, v24Var);
                        list.set(i2, (a) d24Var.o());
                    }
                }
            }
        }
        i();
        h();
        c82.d(str);
        c82.h(list);
        SQLiteDatabase sQLiteDatabaseP = P();
        sQLiteDatabaseP.beginTransaction();
        try {
            i();
            h();
            c82.d(str);
            SQLiteDatabase sQLiteDatabaseP2 = P();
            sQLiteDatabaseP2.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseP2.delete("event_filters", "app_id=?", new String[]{str});
            Iterator it = list.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                i();
                h();
                c82.d(str);
                c82.h(aVar);
                if (aVar.N()) {
                    int iD = aVar.D();
                    Iterator it2 = aVar.J().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (!((b) it2.next()).R()) {
                                this.a.d().w().c("Event filter with no ID. Audience definition ignored. appId, audienceId", w24.z(str), Integer.valueOf(iD));
                                break;
                            }
                        } else {
                            Iterator it3 = aVar.K().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    Iterator it4 = aVar.J().iterator();
                                    while (true) {
                                        a aVar2 = aVar;
                                        String str2 = "app_id";
                                        try {
                                            if (!it4.hasNext()) {
                                                sQLiteDatabase = sQLiteDatabaseP;
                                                Iterator it5 = aVar2.K().iterator();
                                                while (true) {
                                                    if (it5.hasNext()) {
                                                        e eVar = (e) it5.next();
                                                        i();
                                                        h();
                                                        c82.d(str);
                                                        c82.h(eVar);
                                                        if (eVar.H().isEmpty()) {
                                                            this.a.d().w().d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", w24.z(str), Integer.valueOf(iD), String.valueOf(eVar.M() ? Integer.valueOf(eVar.D()) : null));
                                                        } else {
                                                            byte[] bArrJ = eVar.j();
                                                            ContentValues contentValues = new ContentValues();
                                                            contentValues.put(str2, str);
                                                            String str3 = str2;
                                                            contentValues.put("audience_id", Integer.valueOf(iD));
                                                            contentValues.put("filter_id", eVar.M() ? Integer.valueOf(eVar.D()) : null);
                                                            Iterator it6 = it5;
                                                            contentValues.put("property_name", eVar.H());
                                                            contentValues.put("session_scoped", eVar.N() ? Boolean.valueOf(eVar.L()) : null);
                                                            contentValues.put("data", bArrJ);
                                                            try {
                                                                if (P().insertWithOnConflict("property_filters", null, contentValues, 5) == -1) {
                                                                    this.a.d().r().b("Failed to insert property filter (got -1). appId", w24.z(str));
                                                                } else {
                                                                    str2 = str3;
                                                                    it5 = it6;
                                                                }
                                                            } catch (SQLiteException e) {
                                                                this.a.d().r().c("Error storing property filter. appId", w24.z(str), e);
                                                            }
                                                        }
                                                    }
                                                    sQLiteDatabaseP = sQLiteDatabase;
                                                    break;
                                                }
                                            }
                                            b bVar = (b) it4.next();
                                            i();
                                            h();
                                            c82.d(str);
                                            c82.h(bVar);
                                            if (!bVar.J().isEmpty()) {
                                                byte[] bArrJ2 = bVar.j();
                                                sQLiteDatabase = sQLiteDatabaseP;
                                                ContentValues contentValues2 = new ContentValues();
                                                contentValues2.put("app_id", str);
                                                contentValues2.put("audience_id", Integer.valueOf(iD));
                                                contentValues2.put("filter_id", bVar.R() ? Integer.valueOf(bVar.E()) : null);
                                                contentValues2.put("event_name", bVar.J());
                                                contentValues2.put("session_scoped", bVar.S() ? Boolean.valueOf(bVar.P()) : null);
                                                contentValues2.put("data", bArrJ2);
                                                try {
                                                    if (P().insertWithOnConflict("event_filters", null, contentValues2, 5) == -1) {
                                                        this.a.d().r().b("Failed to insert event filter (got -1). appId", w24.z(str));
                                                    }
                                                    aVar = aVar2;
                                                    sQLiteDatabaseP = sQLiteDatabase;
                                                } catch (SQLiteException e2) {
                                                    this.a.d().r().c("Error storing event filter. appId", w24.z(str), e2);
                                                    i();
                                                    h();
                                                    c82.d(str);
                                                    SQLiteDatabase sQLiteDatabaseP3 = P();
                                                    sQLiteDatabaseP3.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iD)});
                                                    sQLiteDatabaseP3.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iD)});
                                                    sQLiteDatabaseP = sQLiteDatabase;
                                                    break;
                                                }
                                            } else {
                                                this.a.d().w().d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", w24.z(str), Integer.valueOf(iD), String.valueOf(bVar.R() ? Integer.valueOf(bVar.E()) : null));
                                                sQLiteDatabase = sQLiteDatabaseP;
                                            }
                                            i();
                                            h();
                                            c82.d(str);
                                            SQLiteDatabase sQLiteDatabaseP4 = P();
                                            sQLiteDatabaseP4.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iD)});
                                            sQLiteDatabaseP4.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iD)});
                                            sQLiteDatabaseP = sQLiteDatabase;
                                            break;
                                            break;
                                        } catch (Throwable th) {
                                            th = th;
                                            sQLiteDatabase.endTransaction();
                                            throw th;
                                        }
                                    }
                                }
                                if (!((e) it3.next()).M()) {
                                    this.a.d().w().c("Property filter with no ID. Audience definition ignored. appId, audienceId", w24.z(str), Integer.valueOf(iD));
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    this.a.d().w().b("Audience with no ID. appId", w24.z(str));
                }
            }
            sQLiteDatabase = sQLiteDatabaseP;
            ArrayList arrayList = new ArrayList();
            Iterator it7 = list.iterator();
            while (it7.hasNext()) {
                a aVar3 = (a) it7.next();
                arrayList.add(aVar3.N() ? Integer.valueOf(aVar3.D()) : null);
            }
            c82.d(str);
            i();
            h();
            SQLiteDatabase sQLiteDatabaseP5 = P();
            try {
                long jI = I("select count(1) from audience_filter_values where app_id=?", new String[]{str});
                int i6 = 0;
                int iMax = Math.max(0, Math.min(2000, this.a.z().o(str, a24.H)));
                if (jI > iMax) {
                    ArrayList arrayList2 = new ArrayList();
                    while (true) {
                        if (i6 >= arrayList.size()) {
                            sQLiteDatabaseP5.delete("audience_filter_values", "audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in " + ("(" + TextUtils.join(",", arrayList2) + ")") + " order by rowid desc limit -1 offset ?)", new String[]{str, Integer.toString(iMax)});
                            break;
                        }
                        Integer num = (Integer) arrayList.get(i6);
                        if (num == null) {
                            break;
                        }
                        arrayList2.add(Integer.toString(num.intValue()));
                        i6++;
                    }
                }
            } catch (SQLiteException e3) {
                this.a.d().r().c("Database error querying filters. appId", w24.z(str), e3);
            }
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabase = sQLiteDatabaseP;
        }
    }

    public final void o() {
        i();
        P().setTransactionSuccessful();
    }

    public final void p(d74 d74Var) {
        c82.h(d74Var);
        h();
        i();
        String strL0 = d74Var.l0();
        c82.h(strL0);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strL0);
        contentValues.put("app_instance_id", d74Var.m0());
        contentValues.put("gmp_app_id", d74Var.a());
        contentValues.put("resettable_device_id_hash", d74Var.c());
        contentValues.put("last_bundle_index", Long.valueOf(d74Var.e0()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(d74Var.f0()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(d74Var.d0()));
        contentValues.put("app_version", d74Var.o0());
        contentValues.put("app_store", d74Var.n0());
        contentValues.put("gmp_version", Long.valueOf(d74Var.c0()));
        contentValues.put("dev_cert_hash", Long.valueOf(d74Var.Z()));
        contentValues.put("measurement_enabled", Boolean.valueOf(d74Var.O()));
        contentValues.put("day", Long.valueOf(d74Var.Y()));
        contentValues.put("daily_public_events_count", Long.valueOf(d74Var.W()));
        contentValues.put("daily_events_count", Long.valueOf(d74Var.V()));
        contentValues.put("daily_conversions_count", Long.valueOf(d74Var.T()));
        contentValues.put("config_fetched_time", Long.valueOf(d74Var.S()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(d74Var.b0()));
        contentValues.put("app_version_int", Long.valueOf(d74Var.R()));
        contentValues.put("firebase_instance_id", d74Var.p0());
        contentValues.put("daily_error_events_count", Long.valueOf(d74Var.U()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(d74Var.X()));
        contentValues.put("health_monitor_sample", d74Var.b());
        d74Var.A();
        contentValues.put("android_id", (Long) 0L);
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(d74Var.N()));
        contentValues.put("admob_app_id", d74Var.j0());
        contentValues.put("dynamite_version", Long.valueOf(d74Var.a0()));
        contentValues.put("session_stitching_token", d74Var.d());
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(d74Var.Q()));
        contentValues.put("target_os_version", Long.valueOf(d74Var.h0()));
        contentValues.put("session_stitching_token_hash", Long.valueOf(d74Var.g0()));
        List listE = d74Var.e();
        if (listE != null) {
            if (listE.isEmpty()) {
                this.a.d().w().b("Safelisted events should not be an empty list. appId", strL0);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", listE));
            }
        }
        ni4.b();
        if (this.a.z().B(null, a24.m0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        try {
            SQLiteDatabase sQLiteDatabaseP = P();
            if (sQLiteDatabaseP.update("apps", contentValues, "app_id = ?", new String[]{strL0}) == 0 && sQLiteDatabaseP.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                this.a.d().r().b("Failed to insert/update app (got -1). appId", w24.z(strL0));
            }
        } catch (SQLiteException e) {
            this.a.d().r().c("Error storing app. appId", w24.z(strL0), e);
        }
    }

    public final void q(yt3 yt3Var) {
        c82.h(yt3Var);
        h();
        i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", yt3Var.a);
        contentValues.put("name", yt3Var.b);
        contentValues.put("lifetime_count", Long.valueOf(yt3Var.c));
        contentValues.put("current_bundle_count", Long.valueOf(yt3Var.d));
        contentValues.put("last_fire_timestamp", Long.valueOf(yt3Var.f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(yt3Var.g));
        contentValues.put("last_bundled_day", yt3Var.h);
        contentValues.put("last_sampled_complex_event_id", yt3Var.i);
        contentValues.put("last_sampling_rate", yt3Var.j);
        contentValues.put("current_session_count", Long.valueOf(yt3Var.e));
        Boolean bool = yt3Var.k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (P().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                this.a.d().r().b("Failed to insert/update event aggregates (got -1). appId", w24.z(yt3Var.a));
            }
        } catch (SQLiteException e) {
            this.a.d().r().c("Error storing event aggregates. appId", w24.z(yt3Var.a), e);
        }
    }

    public final boolean r() {
        return I("select count(1) > 0 from raw_events", null) != 0;
    }

    public final boolean s() {
        return I("select count(1) > 0 from queue where has_realtime = 1", null) != 0;
    }

    public final boolean t() {
        return I("select count(1) > 0 from raw_events where realtime = 1", null) != 0;
    }

    public final boolean u() {
        Context contextC = this.a.c();
        this.a.z();
        return contextC.getDatabasePath("google_app_measurement.db").exists();
    }

    public final boolean v(String str, Long l2, long j2, o oVar) {
        h();
        i();
        c82.h(oVar);
        c82.d(str);
        c82.h(l2);
        byte[] bArrJ = oVar.j();
        this.a.d().v().c("Saving complex main event, appId, data size", this.a.D().d(str), Integer.valueOf(bArrJ.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l2);
        contentValues.put("children_to_process", Long.valueOf(j2));
        contentValues.put("main_event", bArrJ);
        try {
            if (P().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            this.a.d().r().b("Failed to insert complex main event (got -1). appId", w24.z(str));
            return false;
        } catch (SQLiteException e) {
            this.a.d().r().c("Error storing complex main event. appId", w24.z(str), e);
            return false;
        }
    }

    public final boolean w(zzac zzacVar) {
        c82.h(zzacVar);
        h();
        i();
        String str = zzacVar.c;
        c82.h(str);
        if (X(str, zzacVar.m.e) == null) {
            long jI = I("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            this.a.z();
            if (jI >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", zzacVar.e);
        contentValues.put("name", zzacVar.m.e);
        H(contentValues, "value", c82.h(zzacVar.m.c()));
        contentValues.put("active", Boolean.valueOf(zzacVar.o));
        contentValues.put("trigger_event_name", zzacVar.p);
        contentValues.put("trigger_timeout", Long.valueOf(zzacVar.r));
        contentValues.put("timed_out_event", this.a.N().e0(zzacVar.q));
        contentValues.put("creation_timestamp", Long.valueOf(zzacVar.n));
        contentValues.put("triggered_event", this.a.N().e0(zzacVar.s));
        contentValues.put("triggered_timestamp", Long.valueOf(zzacVar.m.m));
        contentValues.put("time_to_live", Long.valueOf(zzacVar.t));
        contentValues.put("expired_event", this.a.N().e0(zzacVar.u));
        try {
            if (P().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            this.a.d().r().b("Failed to insert/update conditional user property (got -1)", w24.z(str));
            return true;
        } catch (SQLiteException e) {
            this.a.d().r().c("Error storing conditional user property", w24.z(str), e);
            return true;
        }
    }

    public final boolean x(pf4 pf4Var) {
        c82.h(pf4Var);
        h();
        i();
        if (X(pf4Var.a, pf4Var.c) == null) {
            if (sf4.Z(pf4Var.c)) {
                if (I("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{pf4Var.a}) >= this.a.z().p(pf4Var.a, a24.I, 25, 100)) {
                    return false;
                }
            } else if (!"_npa".equals(pf4Var.c)) {
                long jI = I("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{pf4Var.a, pf4Var.b});
                this.a.z();
                if (jI >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", pf4Var.a);
        contentValues.put("origin", pf4Var.b);
        contentValues.put("name", pf4Var.c);
        contentValues.put("set_timestamp", Long.valueOf(pf4Var.d));
        H(contentValues, "value", pf4Var.e);
        try {
            if (P().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            this.a.d().r().b("Failed to insert/update user property (got -1). appId", w24.z(pf4Var.a));
            return true;
        } catch (SQLiteException e) {
            this.a.d().r().c("Error storing user property. appId", w24.z(pf4Var.a), e);
            return true;
        }
    }
}
