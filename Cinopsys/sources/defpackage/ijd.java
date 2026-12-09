package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ijd implements Closeable {
    public static final bq4 x = new bq4("proto");
    public final xod q;
    public final evg t;
    public final evg u;
    public final jq0 v;
    public final kgc w;

    public ijd(evg evgVar, evg evgVar2, jq0 jq0Var, xod xodVar, kgc kgcVar) {
        this.q = xodVar;
        this.t = evgVar;
        this.u = evgVar2;
        this.v = jq0Var;
        this.w = kgcVar;
    }

    public static Long g(SQLiteDatabase sQLiteDatabase, pr0 pr0Var) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(pr0Var.a, String.valueOf(grb.a(pr0Var.c))));
        byte[] bArr = pr0Var.b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !cursorQuery.moveToNext() ? null : Long.valueOf(cursorQuery.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    public static String r(ArrayList arrayList) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append(((yq0) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object v(Cursor cursor, gjd gjdVar) {
        try {
            return gjdVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase c() {
        xod xodVar = this.q;
        Objects.requireNonNull(xodVar);
        evg evgVar = this.u;
        long jC = evgVar.c();
        while (true) {
            try {
                return xodVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (evgVar.c() >= ((long) this.v.c) + jC) {
                    throw new avg("Timed out while trying to open db.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.q.close();
    }

    public final Object i(gjd gjdVar) {
        SQLiteDatabase sQLiteDatabaseC = c();
        sQLiteDatabaseC.beginTransaction();
        try {
            Object objApply = gjdVar.apply(sQLiteDatabaseC);
            sQLiteDatabaseC.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseC.endTransaction();
        }
    }

    public final ArrayList l(SQLiteDatabase sQLiteDatabase, pr0 pr0Var, int i) {
        ArrayList arrayList = new ArrayList();
        Long lG = g(sQLiteDatabase, pr0Var);
        if (lG == null) {
            return arrayList;
        }
        v(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob", "experiment_ids_encrypted_list_blob", "pseudonymous_id_update_receiver_class_name"}, "context_id = ?", new String[]{lG.toString()}, null, null, null, String.valueOf(i)), new ne5(this, arrayList, pr0Var, (byte) 5));
        return arrayList;
    }

    public final void m(final long j, final ne8 ne8Var, final String str) {
        i(new gjd() { // from class: fjd
            @Override // defpackage.gjd
            public final Object apply(Object obj) {
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                byte b = ne8Var.q;
                String string = Integer.toString(b);
                String str2 = str;
                Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str2, string});
                try {
                    boolean z = cursorRawQuery.getCount() > 0;
                    cursorRawQuery.close();
                    long j2 = j;
                    if (z) {
                        sQLiteDatabase.execSQL(bjb.k(j2, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str2, Integer.toString(b)});
                        return null;
                    }
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("log_source", str2);
                    contentValues.put("reason", Integer.valueOf(b));
                    contentValues.put("events_dropped_count", Long.valueOf(j2));
                    sQLiteDatabase.insert("log_event_dropped", null, contentValues);
                    return null;
                } catch (Throwable th) {
                    cursorRawQuery.close();
                    throw th;
                }
            }
        });
    }

    public final Object p(bvg bvgVar) {
        SQLiteDatabase sQLiteDatabaseC = c();
        evg evgVar = this.u;
        long jC = evgVar.c();
        while (true) {
            try {
                sQLiteDatabaseC.beginTransaction();
                try {
                    Object objF = bvgVar.f();
                    sQLiteDatabaseC.setTransactionSuccessful();
                    return objF;
                } finally {
                    sQLiteDatabaseC.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (evgVar.c() >= ((long) this.v.c) + jC) {
                    throw new avg("Timed out while trying to acquire the lock.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
