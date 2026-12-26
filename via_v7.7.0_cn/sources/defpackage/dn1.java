package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class dn1 extends SQLiteOpenHelper implements sl0 {
    public dn1(Context context) {
        super(context, "downloader", (SQLiteDatabase.CursorFactory) null, 3);
    }

    @Override // defpackage.sl0
    public List a() {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = u().query("tasks", null, null, null, null, null, "id DESC");
            while (cursorQuery.moveToNext()) {
                try {
                    arrayList.add(w(cursorQuery));
                } catch (Throwable th) {
                    if (cursorQuery == null) {
                        throw th;
                    }
                    try {
                        cursorQuery.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            cursorQuery.close();
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            return arrayList;
        }
    }

    @Override // defpackage.sl0
    public boolean b(rl0 rl0Var) {
        SQLiteDatabase sQLiteDatabaseU = u();
        rl0Var.S(System.currentTimeMillis() / 1000);
        return sQLiteDatabaseU.update("tasks", t(rl0Var), "id = ?", new String[]{String.valueOf(rl0Var.j())}) > 0;
    }

    @Override // defpackage.sl0
    public boolean d(List list) {
        int i;
        SQLiteDatabase sQLiteDatabaseU = u();
        try {
            try {
                sQLiteDatabaseU.beginTransaction();
                Iterator it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    try {
                        rl0 rl0Var = (rl0) it.next();
                        if (rl0Var.j() > 0 && sQLiteDatabaseU.update("tasks", t(rl0Var), "id = ?", new String[]{String.valueOf(rl0Var.j())}) > 0) {
                            i++;
                        }
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                    }
                }
                sQLiteDatabaseU.setTransactionSuccessful();
            } catch (Throwable th) {
                sQLiteDatabaseU.endTransaction();
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            i = 0;
        }
        sQLiteDatabaseU.endTransaction();
        return i == list.size();
    }

    @Override // defpackage.sl0
    public List e(int[] iArr) {
        ArrayList arrayList = new ArrayList();
        if (iArr != null && iArr.length > 0) {
            try {
                Cursor cursorQuery = u().query("tasks", null, v(iArr), null, null, null, "created_at ASC");
                while (cursorQuery.moveToNext()) {
                    try {
                        arrayList.add(w(cursorQuery));
                    } catch (Throwable th) {
                        if (cursorQuery == null) {
                            throw th;
                        }
                        try {
                            cursorQuery.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                }
                cursorQuery.close();
                return arrayList;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return arrayList;
    }

    @Override // defpackage.sl0
    public boolean f(long j) {
        return u().delete("tasks", "id = ?", new String[]{String.valueOf(j)}) > 0;
    }

    @Override // defpackage.sl0
    public List g(long j) {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = u().query("chunks", null, "task_id= ?", new String[]{String.valueOf(j)}, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    arrayList.add(r(cursorQuery));
                } catch (Throwable th) {
                    if (cursorQuery == null) {
                        throw th;
                    }
                    try {
                        cursorQuery.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            cursorQuery.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    @Override // defpackage.sl0
    public boolean h(int[] iArr) {
        boolean zMoveToNext = false;
        if (iArr != null && iArr.length > 0) {
            try {
                Cursor cursorQuery = u().query("tasks", new String[]{"id"}, v(iArr), null, null, null, null);
                try {
                    zMoveToNext = cursorQuery.moveToNext();
                    cursorQuery.close();
                    return zMoveToNext;
                } catch (Throwable th) {
                    if (cursorQuery == null) {
                        throw th;
                    }
                    try {
                        cursorQuery.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return zMoveToNext;
    }

    @Override // defpackage.sl0
    public boolean j(List list) {
        int i;
        SQLiteDatabase sQLiteDatabaseU = u();
        try {
            try {
                sQLiteDatabaseU.beginTransaction();
                Iterator it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    try {
                        if (sQLiteDatabaseU.insert("chunks", null, s((uk0) it.next())) > 0) {
                            i++;
                        }
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                    }
                }
                sQLiteDatabaseU.setTransactionSuccessful();
            } catch (Exception e2) {
                e = e2;
                i = 0;
            }
            sQLiteDatabaseU.endTransaction();
            return i == list.size();
        } catch (Throwable th) {
            sQLiteDatabaseU.endTransaction();
            throw th;
        }
    }

    @Override // defpackage.sl0
    public long k(rl0 rl0Var) {
        SQLiteDatabase sQLiteDatabaseU = u();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        rl0Var.y(jCurrentTimeMillis);
        rl0Var.S(jCurrentTimeMillis);
        return sQLiteDatabaseU.insert("tasks", null, t(rl0Var));
    }

    @Override // defpackage.sl0
    public rl0 l(long j) {
        rl0 rl0VarW = null;
        try {
            Cursor cursorQuery = u().query("tasks", null, "id = ?", new String[]{String.valueOf(j)}, null, null, null);
            try {
                if (cursorQuery.moveToNext()) {
                    rl0VarW = w(cursorQuery);
                }
                cursorQuery.close();
                return rl0VarW;
            } catch (Throwable th) {
                if (cursorQuery == null) {
                    throw th;
                }
                try {
                    cursorQuery.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return rl0VarW;
        }
    }

    @Override // defpackage.sl0
    public boolean m(long j) {
        try {
            u().delete("chunks", "task_id = ?", new String[]{String.valueOf(j)});
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    @Override // defpackage.sl0
    public boolean n(long j, long j2) {
        SQLiteDatabase sQLiteDatabaseU = u();
        ContentValues contentValues = new ContentValues();
        contentValues.put("downloaded", Long.valueOf(j2));
        return sQLiteDatabaseU.update("chunks", contentValues, "id = ?", new String[]{String.valueOf(j)}) > 0;
    }

    @Override // defpackage.sl0
    public boolean o(long j) {
        SQLiteDatabase sQLiteDatabaseU = u();
        ContentValues contentValues = new ContentValues();
        contentValues.put("downloaded", (Integer) 0);
        return sQLiteDatabaseU.update("chunks", contentValues, "task_id = ?", new String[]{String.valueOf(j)}) > 0;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS tasks (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT NOT NULL, url TEXT, header TEXT, mimetype TEXT, path TEXT, file_uri TEXT, downloaded_size INTEGER, total_size INTEGER, chunks INTEGER, priority INTEGER, state INTEGER, error_message TEXT, flags INTEGER, updated_at INTEGER DEFAULT 0, created_at INTEGER DEFAULT 0 ); ");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS chunks (id INTEGER PRIMARY KEY AUTOINCREMENT, task_id INTEGER, start INTEGER, length INTEGER, downloaded INTEGER, flags INTEGER ); ");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i == 1) {
            sQLiteDatabase.execSQL("DELETE FROM tasks");
        } else if (i == 2) {
            sQLiteDatabase.execSQL("ALTER TABLE tasks ADD COLUMN error_message Text;");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS chunks (id INTEGER PRIMARY KEY AUTOINCREMENT, task_id INTEGER, start INTEGER, length INTEGER, downloaded INTEGER, flags INTEGER ); ");
        }
    }

    public final Map p(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!next.isEmpty()) {
                    map.put(next, jSONObject.isNull(next) ? null : jSONObject.optString(next));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    public final String q(Map map) {
        if (map == null || map.size() <= 0) {
            return null;
        }
        return new JSONObject(map).toString();
    }

    public final uk0 r(Cursor cursor) {
        uk0 uk0Var = new uk0();
        uk0Var.j(cursor.getLong(cursor.getColumnIndex("id")));
        uk0Var.n(cursor.getLong(cursor.getColumnIndex("task_id")));
        uk0Var.l(cursor.getLong(cursor.getColumnIndex("start")));
        uk0Var.k(cursor.getLong(cursor.getColumnIndex("length")));
        uk0Var.i(cursor.getLong(cursor.getColumnIndex("downloaded")));
        return uk0Var;
    }

    public final ContentValues s(uk0 uk0Var) {
        ContentValues contentValues = new ContentValues();
        if (uk0Var.d() != 0) {
            contentValues.put("id", Long.valueOf(uk0Var.d()));
        }
        contentValues.put("task_id", Long.valueOf(uk0Var.h()));
        contentValues.put("start", Long.valueOf(uk0Var.f()));
        contentValues.put("length", Long.valueOf(uk0Var.e()));
        contentValues.put("downloaded", Long.valueOf(uk0Var.b()));
        contentValues.put("flags", (Integer) 0);
        return contentValues;
    }

    public final ContentValues t(rl0 rl0Var) {
        ContentValues contentValues = new ContentValues();
        if (rl0Var.j() != 0) {
            contentValues.put("id", Long.valueOf(rl0Var.j()));
        }
        contentValues.put("name", rl0Var.l());
        contentValues.put("downloaded_size", Long.valueOf(rl0Var.c()));
        contentValues.put("total_size", Long.valueOf(rl0Var.r()));
        contentValues.put("state", Integer.valueOf(rl0Var.q()));
        contentValues.put("error_message", rl0Var.d());
        contentValues.put("url", rl0Var.t());
        contentValues.put("header", q(rl0Var.i()));
        contentValues.put("chunks", Integer.valueOf(rl0Var.a()));
        contentValues.put("path", rl0Var.m());
        contentValues.put("file_uri", rl0Var.f() == null ? rl0Var.g() : rl0Var.f().toString());
        contentValues.put("mimetype", rl0Var.k());
        contentValues.put("priority", Integer.valueOf(rl0Var.n()));
        contentValues.put("flags", Integer.valueOf(rl0Var.h()));
        contentValues.put("created_at", Long.valueOf(rl0Var.b()));
        contentValues.put("updated_at", Long.valueOf(rl0Var.s()));
        return contentValues;
    }

    public final SQLiteDatabase u() {
        return getWritableDatabase();
    }

    public final String v(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (iArr.length == 1) {
            sb.append("state = ");
            sb.append(iArr[0]);
            return sb.toString();
        }
        sb.append("state in (");
        for (int i = 0; i < iArr.length; i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(iArr[i]);
        }
        sb.append(')');
        return sb.toString();
    }

    public final rl0 w(Cursor cursor) {
        rl0 rl0Var = new rl0();
        rl0Var.H(cursor.getLong(cursor.getColumnIndex("id")));
        rl0Var.K(cursor.getString(cursor.getColumnIndex("name")));
        rl0Var.z(cursor.getLong(cursor.getColumnIndex("downloaded_size")));
        rl0Var.R(cursor.getLong(cursor.getColumnIndex("total_size")));
        rl0Var.Q(cursor.getInt(cursor.getColumnIndex("state")));
        rl0Var.A(cursor.getString(cursor.getColumnIndex("error_message")));
        rl0Var.T(cursor.getString(cursor.getColumnIndex("url")));
        rl0Var.G(p(cursor.getString(cursor.getColumnIndex("header"))));
        rl0Var.x(cursor.getInt(cursor.getColumnIndex("chunks")));
        rl0Var.L(cursor.getString(cursor.getColumnIndex("path")));
        String string = cursor.getString(cursor.getColumnIndex("file_uri"));
        rl0Var.C(string == null ? null : Uri.parse(string));
        rl0Var.D(string);
        rl0Var.J(cursor.getString(cursor.getColumnIndex("mimetype")));
        rl0Var.M(cursor.getInt(cursor.getColumnIndex("priority")));
        rl0Var.E(cursor.getInt(cursor.getColumnIndex("flags")));
        rl0Var.y(cursor.getLong(cursor.getColumnIndex("created_at")));
        rl0Var.S(cursor.getLong(cursor.getColumnIndex("updated_at")));
        return rl0Var;
    }
}
