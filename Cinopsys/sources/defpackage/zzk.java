package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class zzk extends bzk {
    public static final String[] w = {"app_version", "ALTER TABLE messages ADD COLUMN app_version TEXT;", "app_version_int", "ALTER TABLE messages ADD COLUMN app_version_int INTEGER;"};
    public final xzk u;
    public boolean v;

    public zzk(f4l f4lVar) {
        super(f4lVar);
        this.u = new xzk(this, ((f4l) this.q).q);
    }

    public final void d0() {
        int iDelete;
        f4l f4lVar = (f4l) this.q;
        P();
        try {
            SQLiteDatabase sQLiteDatabaseF0 = f0();
            if (sQLiteDatabaseF0 == null || (iDelete = sQLiteDatabaseF0.delete("messages", null, null)) <= 0) {
                return;
            }
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.F.b("Reset local analytics data. records", Integer.valueOf(iDelete));
        } catch (SQLiteException e) {
            k2l k2lVar2 = f4lVar.x;
            f4l.m(k2lVar2);
            k2lVar2.x.b("Error resetting local analytics data. error", e);
        }
    }

    public final boolean e0() {
        f4l f4lVar = (f4l) this.q;
        P();
        if (!this.v && f4lVar.q.getDatabasePath("google_app_measurement_local.db").exists()) {
            int i = 5;
            for (int i2 = 0; i2 < 5; i2++) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    SQLiteDatabase sQLiteDatabaseF0 = f0();
                    if (sQLiteDatabaseF0 != null) {
                        sQLiteDatabaseF0.beginTransaction();
                        sQLiteDatabaseF0.delete("messages", "type == ?", new String[]{"3"});
                        sQLiteDatabaseF0.setTransactionSuccessful();
                        sQLiteDatabaseF0.endTransaction();
                        sQLiteDatabaseF0.close();
                        return true;
                    }
                    this.v = true;
                } catch (SQLiteDatabaseLockedException unused) {
                    SystemClock.sleep(i);
                    i += 20;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                } catch (SQLiteFullException e) {
                    k2l k2lVar = f4lVar.x;
                    f4l.m(k2lVar);
                    k2lVar.x.b("Error deleting app launch break from local database", e);
                    this.v = true;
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
                    k2l k2lVar2 = f4lVar.x;
                    f4l.m(k2lVar2);
                    k2lVar2.x.b("Error deleting app launch break from local database", e2);
                    this.v = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            }
            k2l k2lVar3 = f4lVar.x;
            f4l.m(k2lVar3);
            k2lVar3.A.a("Error deleting app launch break from local database in reasonable time");
        }
        return false;
    }

    public final SQLiteDatabase f0() {
        if (this.v) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.u.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.v = true;
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:63:0x010e A[Catch: all -> 0x013f, TRY_ENTER, TryCatch #15 {all -> 0x013f, blocks: (B:22:0x0072, B:24:0x0078, B:27:0x0085, B:29:0x00a6, B:31:0x00af, B:33:0x00b5, B:42:0x00d7, B:63:0x010e, B:65:0x0114, B:66:0x0117, B:83:0x0147, B:73:0x0132), top: B:101:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0127  */
    /* JADX WARN: Code duplicated, block: B:76:0x0139  */
    /* JADX WARN: Code duplicated, block: B:85:0x0156  */
    /* JADX WARN: Code duplicated, block: B:87:0x015b A[PHI: r8 r10 r17
      0x015b: PHI (r8v5 int) = (r8v3 int), (r8v3 int), (r8v6 int) binds: [B:69:0x012a, B:86:0x0159, B:77:0x013c] A[DONT_GENERATE, DONT_INLINE]
      0x015b: PHI (r10v7 android.database.sqlite.SQLiteDatabase) = 
      (r10v5 android.database.sqlite.SQLiteDatabase)
      (r10v6 android.database.sqlite.SQLiteDatabase)
      (r10v8 android.database.sqlite.SQLiteDatabase)
     binds: [B:69:0x012a, B:86:0x0159, B:77:0x013c] A[DONT_GENERATE, DONT_INLINE]
      0x015b: PHI (r17v7 boolean) = (r17v4 boolean), (r17v5 boolean), (r17v8 boolean) binds: [B:69:0x012a, B:86:0x0159, B:77:0x013c] A[DONT_GENERATE, DONT_INLINE]] */
    public final boolean g0(int i, byte[] bArr) {
        SQLiteDatabase sQLiteDatabaseF0;
        boolean z;
        boolean z2;
        Cursor cursorRawQuery;
        f4l f4lVar = (f4l) this.q;
        P();
        boolean z3 = false;
        z3 = false;
        if (!this.v) {
            zrk zrkVar = f4lVar.v;
            k2l k2lVar = f4lVar.x;
            x0l x0lVar = z0l.N0;
            Cursor cursor = null;
            cursor = null;
            vel velVarD0 = zrkVar.j0(null, x0lVar) ? f4lVar.q().d0(null) : null;
            ContentValues contentValues = new ContentValues();
            contentValues.put("type", Integer.valueOf(i));
            contentValues.put("entry", bArr);
            if (f4lVar.v.j0(null, x0lVar) && velVarD0 != null) {
                contentValues.put("app_version", velVarD0.u);
                contentValues.put("app_version_int", Long.valueOf(velVarD0.B));
            }
            int i2 = 5;
            int i3 = 0;
            for (int i4 = 5; i3 < i4; i4 = 5) {
                try {
                    sQLiteDatabaseF0 = f0();
                    if (sQLiteDatabaseF0 == null) {
                        this.v = true;
                    } else {
                        try {
                            sQLiteDatabaseF0.beginTransaction();
                            cursorRawQuery = sQLiteDatabaseF0.rawQuery("select count(1) from messages", null);
                            long j = 0;
                            if (cursorRawQuery != null) {
                                try {
                                    try {
                                        if (cursorRawQuery.moveToFirst()) {
                                            j = cursorRawQuery.getLong(z3 ? 1 : 0);
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        cursor = cursorRawQuery;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabaseF0 != null) {
                                            sQLiteDatabaseF0.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteDatabaseLockedException unused) {
                                    z = z3 ? 1 : 0;
                                    SystemClock.sleep(i2);
                                    i2 += 20;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (sQLiteDatabaseF0 != null) {
                                        sQLiteDatabaseF0.close();
                                    }
                                    i3++;
                                    z3 = z;
                                } catch (SQLiteFullException e) {
                                    e = e;
                                    z = z3 ? 1 : 0;
                                    f4l.m(k2lVar);
                                    k2lVar.x.b("Error writing entry; local database full", e);
                                    this.v = true;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (sQLiteDatabaseF0 != null) {
                                        sQLiteDatabaseF0.close();
                                    }
                                    i3++;
                                    z3 = z;
                                } catch (SQLiteException e2) {
                                    e = e2;
                                    z = z3 ? 1 : 0;
                                    z2 = true;
                                    if (sQLiteDatabaseF0 != null) {
                                        sQLiteDatabaseF0.endTransaction();
                                    }
                                    f4l.m(k2lVar);
                                    k2lVar.x.b("Error writing entry to local database", e);
                                    this.v = z2;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (sQLiteDatabaseF0 != null) {
                                        sQLiteDatabaseF0.close();
                                    }
                                    i3++;
                                    z3 = z;
                                }
                            }
                            if (j >= 100000) {
                                f4l.m(k2lVar);
                                k2lVar.x.a("Data loss, local db full");
                                long j2 = 100001 - j;
                                long jDelete = sQLiteDatabaseF0.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j2)});
                                if (jDelete != j2) {
                                    f4l.m(k2lVar);
                                    h2l h2lVar = k2lVar.x;
                                    z = z3 ? 1 : 0;
                                    try {
                                        try {
                                            z2 = true;
                                            try {
                                                h2lVar.d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j2), Long.valueOf(jDelete), Long.valueOf(j2 - jDelete));
                                            } catch (SQLiteException e3) {
                                                e = e3;
                                                if (sQLiteDatabaseF0 != null) {
                                                    sQLiteDatabaseF0.endTransaction();
                                                }
                                                f4l.m(k2lVar);
                                                k2lVar.x.b("Error writing entry to local database", e);
                                                this.v = z2;
                                                if (cursorRawQuery != null) {
                                                    cursorRawQuery.close();
                                                }
                                                if (sQLiteDatabaseF0 != null) {
                                                    sQLiteDatabaseF0.close();
                                                }
                                                i3++;
                                                z3 = z;
                                            }
                                        } catch (SQLiteException e4) {
                                            e = e4;
                                            z2 = true;
                                            if (sQLiteDatabaseF0 != null && sQLiteDatabaseF0.inTransaction()) {
                                                sQLiteDatabaseF0.endTransaction();
                                            }
                                            f4l.m(k2lVar);
                                            k2lVar.x.b("Error writing entry to local database", e);
                                            this.v = z2;
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                            if (sQLiteDatabaseF0 != null) {
                                                sQLiteDatabaseF0.close();
                                            }
                                            i3++;
                                            z3 = z;
                                        }
                                    } catch (SQLiteDatabaseLockedException unused2) {
                                        SystemClock.sleep(i2);
                                        i2 += 20;
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                        if (sQLiteDatabaseF0 != null) {
                                            sQLiteDatabaseF0.close();
                                        }
                                        i3++;
                                        z3 = z;
                                    } catch (SQLiteFullException e5) {
                                        e = e5;
                                        f4l.m(k2lVar);
                                        k2lVar.x.b("Error writing entry; local database full", e);
                                        this.v = true;
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                        if (sQLiteDatabaseF0 != null) {
                                            sQLiteDatabaseF0.close();
                                        }
                                        i3++;
                                        z3 = z;
                                    }
                                } else {
                                    z = z3 ? 1 : 0;
                                    z2 = true;
                                }
                            } else {
                                z = z3 ? 1 : 0;
                                z2 = true;
                            }
                            sQLiteDatabaseF0.insertOrThrow("messages", null, contentValues);
                            sQLiteDatabaseF0.setTransactionSuccessful();
                            sQLiteDatabaseF0.endTransaction();
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            sQLiteDatabaseF0.close();
                            return z2;
                        } catch (SQLiteDatabaseLockedException unused3) {
                            z = z3 ? 1 : 0;
                            cursorRawQuery = null;
                        } catch (SQLiteFullException e6) {
                            e = e6;
                            z = z3 ? 1 : 0;
                            cursorRawQuery = null;
                        } catch (SQLiteException e7) {
                            e = e7;
                            z = z3 ? 1 : 0;
                            z2 = true;
                            cursorRawQuery = null;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                } catch (SQLiteDatabaseLockedException unused4) {
                    z = z3 ? 1 : 0;
                    sQLiteDatabaseF0 = null;
                    cursorRawQuery = null;
                } catch (SQLiteFullException e8) {
                    e = e8;
                    z = z3 ? 1 : 0;
                    sQLiteDatabaseF0 = null;
                    cursorRawQuery = null;
                } catch (SQLiteException e9) {
                    e = e9;
                    z = z3 ? 1 : 0;
                    z2 = true;
                    sQLiteDatabaseF0 = null;
                    cursorRawQuery = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteDatabaseF0 = null;
                }
            }
            boolean z4 = z3 ? 1 : 0;
            f4l.m(k2lVar);
            k2lVar.F.a("Failed to write entry to local database");
            return z4;
        }
        return z3;
    }
}
