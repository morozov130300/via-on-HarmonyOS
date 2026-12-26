package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Parcel;
import android.os.SystemClock;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.measurement.internal.zzac;
import com.google.android.gms.measurement.internal.zzau;
import com.google.android.gms.measurement.internal.zzlk;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class k24 extends l34 {
    public final i24 c;
    public boolean d;

    public k24(p54 p54Var) {
        super(p54Var);
        Context contextC = this.a.c();
        this.a.z();
        this.c = new i24(this, contextC, "google_app_measurement_local.db");
    }

    @Override // defpackage.l34
    public final boolean n() {
        return false;
    }

    public final SQLiteDatabase o() {
        if (this.d) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.c.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.d = true;
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01f4 A[PHI: r9 r11
  0x01f4: PHI (r9v3 int) = (r9v1 int), (r9v1 int), (r9v4 int) binds: [B:110:0x01e2, B:127:0x0211, B:118:0x01f2] A[DONT_GENERATE, DONT_INLINE]
  0x01f4: PHI (r11v7 android.database.sqlite.SQLiteDatabase) = 
  (r11v5 android.database.sqlite.SQLiteDatabase)
  (r11v6 android.database.sqlite.SQLiteDatabase)
  (r11v8 android.database.sqlite.SQLiteDatabase)
 binds: [B:110:0x01e2, B:127:0x0211, B:118:0x01f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:131:0x021a  */
    /* JADX WARN: Code duplicated, block: B:133:0x021f  */
    public final List p(int i) {
        SQLiteDatabase sQLiteDatabaseO;
        Cursor cursorQuery;
        Cursor cursorQuery2;
        long j;
        String str;
        String[] strArr;
        zzlk zzlkVarCreateFromParcel;
        zzac zzacVarCreateFromParcel;
        h();
        Cursor cursor = null;
        if (this.d) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!s()) {
            return arrayList;
        }
        int i2 = 5;
        for (int i3 = 0; i3 < 5; i3++) {
            try {
                sQLiteDatabaseO = o();
                if (sQLiteDatabaseO == null) {
                    this.d = true;
                    return null;
                }
                try {
                    sQLiteDatabaseO.beginTransaction();
                    try {
                        cursorQuery2 = sQLiteDatabaseO.query("messages", new String[]{"rowid"}, "type=?", new String[]{"3"}, null, null, "rowid desc", "1");
                        try {
                            long j2 = -1;
                            if (cursorQuery2.moveToFirst()) {
                                j = cursorQuery2.getLong(0);
                                cursorQuery2.close();
                            } else {
                                cursorQuery2.close();
                                j = -1;
                            }
                            if (j != -1) {
                                str = "rowid<?";
                                strArr = new String[]{String.valueOf(j)};
                            } else {
                                str = null;
                                strArr = null;
                            }
                            cursorQuery = sQLiteDatabaseO.query("messages", new String[]{"rowid", "type", "entry"}, str, strArr, null, null, "rowid asc", Integer.toString(100));
                            while (cursorQuery.moveToNext()) {
                                try {
                                    j2 = cursorQuery.getLong(0);
                                    int i4 = cursorQuery.getInt(1);
                                    byte[] blob = cursorQuery.getBlob(2);
                                    if (i4 == 0) {
                                        Parcel parcelObtain = Parcel.obtain();
                                        try {
                                            try {
                                                parcelObtain.unmarshall(blob, 0, blob.length);
                                                parcelObtain.setDataPosition(0);
                                                zzau zzauVarCreateFromParcel = zzau.CREATOR.createFromParcel(parcelObtain);
                                                parcelObtain.recycle();
                                                if (zzauVarCreateFromParcel != null) {
                                                    arrayList.add(zzauVarCreateFromParcel);
                                                }
                                            } catch (SafeParcelReader.ParseException unused) {
                                                this.a.d().r().a("Failed to load event from local database");
                                                parcelObtain.recycle();
                                            }
                                        } catch (Throwable th) {
                                            parcelObtain.recycle();
                                            throw th;
                                        }
                                    } else if (i4 == 1) {
                                        Parcel parcelObtain2 = Parcel.obtain();
                                        try {
                                            try {
                                                parcelObtain2.unmarshall(blob, 0, blob.length);
                                                parcelObtain2.setDataPosition(0);
                                                zzlkVarCreateFromParcel = zzlk.CREATOR.createFromParcel(parcelObtain2);
                                                parcelObtain2.recycle();
                                            } catch (SafeParcelReader.ParseException unused2) {
                                                this.a.d().r().a("Failed to load user property from local database");
                                                parcelObtain2.recycle();
                                                zzlkVarCreateFromParcel = null;
                                            }
                                            if (zzlkVarCreateFromParcel != null) {
                                                arrayList.add(zzlkVarCreateFromParcel);
                                            }
                                        } catch (Throwable th2) {
                                            parcelObtain2.recycle();
                                            throw th2;
                                        }
                                    } else if (i4 == 2) {
                                        Parcel parcelObtain3 = Parcel.obtain();
                                        try {
                                            try {
                                                parcelObtain3.unmarshall(blob, 0, blob.length);
                                                parcelObtain3.setDataPosition(0);
                                                zzacVarCreateFromParcel = zzac.CREATOR.createFromParcel(parcelObtain3);
                                                parcelObtain3.recycle();
                                            } catch (SafeParcelReader.ParseException unused3) {
                                                this.a.d().r().a("Failed to load conditional user property from local database");
                                                parcelObtain3.recycle();
                                                zzacVarCreateFromParcel = null;
                                            }
                                            if (zzacVarCreateFromParcel != null) {
                                                arrayList.add(zzacVarCreateFromParcel);
                                            }
                                        } catch (Throwable th3) {
                                            parcelObtain3.recycle();
                                            throw th3;
                                        }
                                    } else {
                                        p54 p54Var = this.a;
                                        if (i4 == 3) {
                                            p54Var.d().w().a("Skipping app launch break");
                                        } else {
                                            p54Var.d().r().a("Unknown record type in local database");
                                        }
                                    }
                                } catch (SQLiteDatabaseLockedException unused4) {
                                    SystemClock.sleep(i2);
                                    i2 += 20;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    if (sQLiteDatabaseO != null) {
                                        sQLiteDatabaseO.close();
                                    }
                                } catch (SQLiteFullException e) {
                                    e = e;
                                    this.a.d().r().b("Error reading entries from local database", e);
                                    this.d = true;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    if (sQLiteDatabaseO != null) {
                                        sQLiteDatabaseO.close();
                                    }
                                } catch (SQLiteException e2) {
                                    e = e2;
                                    if (sQLiteDatabaseO != null) {
                                        try {
                                            if (sQLiteDatabaseO.inTransaction()) {
                                                sQLiteDatabaseO.endTransaction();
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            cursor = cursorQuery;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            if (sQLiteDatabaseO != null) {
                                                sQLiteDatabaseO.close();
                                            }
                                            throw th;
                                        }
                                    }
                                    this.a.d().r().b("Error reading entries from local database", e);
                                    this.d = true;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    if (sQLiteDatabaseO != null) {
                                        sQLiteDatabaseO.close();
                                    }
                                }
                            }
                            if (sQLiteDatabaseO.delete("messages", "rowid <= ?", new String[]{Long.toString(j2)}) < arrayList.size()) {
                                this.a.d().r().a("Fewer entries removed from local database than expected");
                            }
                            sQLiteDatabaseO.setTransactionSuccessful();
                            sQLiteDatabaseO.endTransaction();
                            cursorQuery.close();
                            sQLiteDatabaseO.close();
                            return arrayList;
                        } catch (Throwable th5) {
                            th = th5;
                            if (cursorQuery2 != null) {
                                cursorQuery2.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        cursorQuery2 = null;
                    }
                } catch (SQLiteDatabaseLockedException unused5) {
                    cursorQuery = null;
                } catch (SQLiteFullException e3) {
                    e = e3;
                    cursorQuery = null;
                } catch (SQLiteException e4) {
                    e = e4;
                    cursorQuery = null;
                } catch (Throwable th7) {
                    th = th7;
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (sQLiteDatabaseO != null) {
                        sQLiteDatabaseO.close();
                    }
                    throw th;
                }
            } catch (SQLiteDatabaseLockedException unused6) {
                sQLiteDatabaseO = null;
                cursorQuery = null;
            } catch (SQLiteFullException e5) {
                e = e5;
                sQLiteDatabaseO = null;
                cursorQuery = null;
            } catch (SQLiteException e6) {
                e = e6;
                sQLiteDatabaseO = null;
                cursorQuery = null;
            } catch (Throwable th8) {
                th = th8;
                sQLiteDatabaseO = null;
            }
        }
        this.a.d().w().a("Failed to read events from database in reasonable time");
        return null;
    }

    public final void q() {
        int iDelete;
        h();
        try {
            SQLiteDatabase sQLiteDatabaseO = o();
            if (sQLiteDatabaseO == null || (iDelete = sQLiteDatabaseO.delete("messages", null, null)) <= 0) {
                return;
            }
            this.a.d().v().b("Reset local analytics data. records", Integer.valueOf(iDelete));
        } catch (SQLiteException e) {
            this.a.d().r().b("Error resetting local analytics data. error", e);
        }
    }

    public final boolean r() {
        return x(3, new byte[0]);
    }

    public final boolean s() {
        Context contextC = this.a.c();
        this.a.z();
        return contextC.getDatabasePath("google_app_measurement_local.db").exists();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0066 A[PHI: r4
  0x0066: PHI (r4v3 int) = (r4v1 int), (r4v1 int), (r4v4 int) binds: [B:26:0x005d, B:33:0x007a, B:29:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    public final boolean t() {
        h();
        if (!this.d && s()) {
            int i = 5;
            for (int i2 = 0; i2 < 5; i2++) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabaseO = o();
                        if (sQLiteDatabaseO == null) {
                            this.d = true;
                            return false;
                        }
                        sQLiteDatabaseO.beginTransaction();
                        sQLiteDatabaseO.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                        sQLiteDatabaseO.setTransactionSuccessful();
                        sQLiteDatabaseO.endTransaction();
                        sQLiteDatabaseO.close();
                        return true;
                    } catch (SQLiteDatabaseLockedException unused) {
                        SystemClock.sleep(i);
                        i += 20;
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                    }
                } catch (SQLiteFullException e) {
                    this.a.d().r().b("Error deleting app launch break from local database", e);
                    this.d = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                } catch (SQLiteException e2) {
                    if (0 != 0) {
                        try {
                            if (sQLiteDatabase.inTransaction()) {
                                sQLiteDatabase.endTransaction();
                            }
                        } catch (Throwable th) {
                            if (0 != 0) {
                                sQLiteDatabase.close();
                            }
                            throw th;
                        }
                    }
                    this.a.d().r().b("Error deleting app launch break from local database", e2);
                    this.d = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            }
            this.a.d().w().a("Error deleting app launch break from local database in reasonable time");
        }
        return false;
    }

    public final boolean u(zzac zzacVar) {
        byte[] bArrE0 = this.a.N().e0(zzacVar);
        if (bArrE0.length <= 131072) {
            return x(2, bArrE0);
        }
        this.a.d().t().a("Conditional user property too long for local database. Sending directly to service");
        return false;
    }

    public final boolean v(zzau zzauVar) {
        Parcel parcelObtain = Parcel.obtain();
        gu3.a(zzauVar, parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length <= 131072) {
            return x(0, bArrMarshall);
        }
        this.a.d().t().a("Event is too long for local database. Sending event directly to service");
        return false;
    }

    public final boolean w(zzlk zzlkVar) {
        Parcel parcelObtain = Parcel.obtain();
        of4.a(zzlkVar, parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length <= 131072) {
            return x(1, bArrMarshall);
        }
        this.a.d().t().a("User property too long for local database. Sending directly to service");
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x00ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:67:0x0105 A[Catch: all -> 0x0109, TryCatch #7 {all -> 0x0109, blocks: (B:65:0x00ff, B:67:0x0105, B:70:0x010b, B:88:0x0144), top: B:104:0x00ff }] */
    /* JADX WARN: Code duplicated, block: B:72:0x011f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0124 A[PHI: r8
  0x0124: PHI (r8v3 android.database.sqlite.SQLiteDatabase) = (r8v2 android.database.sqlite.SQLiteDatabase), (r8v4 android.database.sqlite.SQLiteDatabase) binds: [B:73:0x0122, B:91:0x015b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:81:0x0135  */
    /* JADX WARN: Code duplicated, block: B:83:0x013a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0158  */
    /* JADX WARN: Code duplicated, block: B:95:0x0166  */
    /* JADX WARN: Code duplicated, block: B:97:0x016b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v7 */
    public final boolean x(int i, byte[] bArr) throws Throwable {
        SQLiteDatabase sQLiteDatabaseO;
        ?? RawQuery;
        ?? r10;
        boolean z;
        ?? r11;
        ?? r12;
        h();
        ?? r2 = 0;
        if (this.d) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", Integer.valueOf(i));
        contentValues.put("entry", bArr);
        this.a.z();
        int i2 = 0;
        int i3 = 5;
        for (int i4 = 5; i2 < i4; i4 = 5) {
            ?? r8 = 0;
            r8 = 0;
             = 0;
            ?? r9 = 0;
            sQLiteDatabase = null;
            SQLiteDatabase sQLiteDatabase = null;
            try {
                sQLiteDatabaseO = o();
                if (sQLiteDatabaseO == null) {
                    this.d = true;
                    return r2;
                }
                try {
                    try {
                        sQLiteDatabaseO.beginTransaction();
                        RawQuery = sQLiteDatabaseO.rawQuery("select count(1) from messages", null);
                        long j = 0;
                        if (RawQuery != 0) {
                            try {
                                try {
                                    if (RawQuery.moveToFirst()) {
                                        j = RawQuery.getLong(r2);
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    r8 = RawQuery;
                                    if (r8 != 0) {
                                        r8.close();
                                    }
                                    if (sQLiteDatabaseO != null) {
                                        sQLiteDatabaseO.close();
                                    }
                                    throw th;
                                }
                            } catch (SQLiteDatabaseLockedException unused) {
                                r9 = RawQuery;
                                SystemClock.sleep(i3);
                                i3 += 20;
                                if (r9 != 0) {
                                    r9.close();
                                }
                                if (sQLiteDatabaseO != null) {
                                    sQLiteDatabaseO.close();
                                }
                                i2++;
                                r2 = 0;
                            } catch (SQLiteFullException e) {
                                e = e;
                                r12 = RawQuery;
                                sQLiteDatabase = sQLiteDatabaseO;
                                r10 = r12;
                                this.a.d().r().b("Error writing entry; local database full", e);
                                this.d = true;
                                if (r10 != 0) {
                                    r10.close();
                                }
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.close();
                                }
                                i2++;
                                r2 = 0;
                            } catch (SQLiteException e2) {
                                e = e2;
                                r11 = RawQuery;
                                sQLiteDatabase = sQLiteDatabaseO;
                                RawQuery = r11;
                                if (sQLiteDatabase != null) {
                                    try {
                                        if (sQLiteDatabase.inTransaction()) {
                                            sQLiteDatabase.endTransaction();
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        sQLiteDatabaseO = sQLiteDatabase;
                                        r8 = RawQuery;
                                        if (r8 != 0) {
                                            r8.close();
                                        }
                                        if (sQLiteDatabaseO != null) {
                                            sQLiteDatabaseO.close();
                                        }
                                        throw th;
                                    }
                                }
                                this.a.d().r().b("Error writing entry to local database", e);
                                this.d = true;
                                if (RawQuery != 0) {
                                    RawQuery.close();
                                }
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.close();
                                }
                                i2++;
                                r2 = 0;
                            }
                        }
                        if (j >= 100000) {
                            this.a.d().r().a("Data loss, local db full");
                            long j2 = 100001 - j;
                            long jDelete = sQLiteDatabaseO.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j2)});
                            if (jDelete != j2) {
                                try {
                                    try {
                                        z = true;
                                        try {
                                            this.a.d().r().d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j2), Long.valueOf(jDelete), Long.valueOf(j2 - jDelete));
                                        } catch (SQLiteFullException e3) {
                                            e = e3;
                                            r12 = RawQuery;
                                            sQLiteDatabase = sQLiteDatabaseO;
                                            r10 = r12;
                                            this.a.d().r().b("Error writing entry; local database full", e);
                                            this.d = true;
                                            if (r10 != 0) {
                                                r10.close();
                                            }
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.close();
                                            }
                                            i2++;
                                            r2 = 0;
                                        } catch (SQLiteException e4) {
                                            e = e4;
                                            r11 = RawQuery;
                                            sQLiteDatabase = sQLiteDatabaseO;
                                            RawQuery = r11;
                                            if (sQLiteDatabase != null) {
                                                if (sQLiteDatabase.inTransaction()) {
                                                    sQLiteDatabase.endTransaction();
                                                }
                                            }
                                            this.a.d().r().b("Error writing entry to local database", e);
                                            this.d = true;
                                            if (RawQuery != 0) {
                                                RawQuery.close();
                                            }
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.close();
                                            }
                                            i2++;
                                            r2 = 0;
                                        }
                                    } catch (SQLiteDatabaseLockedException unused2) {
                                        r9 = RawQuery;
                                        SystemClock.sleep(i3);
                                        i3 += 20;
                                        if (r9 != 0) {
                                            r9.close();
                                        }
                                        if (sQLiteDatabaseO != null) {
                                            sQLiteDatabaseO.close();
                                        }
                                        i2++;
                                        r2 = 0;
                                    }
                                } catch (SQLiteFullException e5) {
                                    e = e5;
                                    r12 = RawQuery;
                                } catch (SQLiteException e6) {
                                    e = e6;
                                    r11 = RawQuery;
                                }
                            } else {
                                z = true;
                            }
                        } else {
                            z = true;
                        }
                        sQLiteDatabaseO.insertOrThrow("messages", null, contentValues);
                        sQLiteDatabaseO.setTransactionSuccessful();
                        sQLiteDatabaseO.endTransaction();
                        if (RawQuery != 0) {
                            RawQuery.close();
                        }
                        sQLiteDatabaseO.close();
                        return z;
                    } catch (Throwable th3) {
                        th = th3;
                        if (r8 != 0) {
                            r8.close();
                        }
                        if (sQLiteDatabaseO != null) {
                            sQLiteDatabaseO.close();
                        }
                        throw th;
                    }
                } catch (SQLiteDatabaseLockedException unused3) {
                } catch (SQLiteFullException e7) {
                    e = e7;
                    r12 = 0;
                } catch (SQLiteException e8) {
                    e = e8;
                    r11 = 0;
                }
            } catch (SQLiteDatabaseLockedException unused4) {
                sQLiteDatabaseO = null;
            } catch (SQLiteFullException e9) {
                e = e9;
                r10 = 0;
            } catch (SQLiteException e10) {
                e = e10;
                RawQuery = 0;
            } catch (Throwable th4) {
                th = th4;
                sQLiteDatabaseO = null;
            }
        }
        this.a.d().v().a("Failed to write entry to local database");
        return false;
    }
}
