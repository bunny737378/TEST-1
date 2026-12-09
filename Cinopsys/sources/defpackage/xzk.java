package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;

/* JADX INFO: loaded from: classes.dex */
public final class xzk extends tuk {
    public final /* synthetic */ zzk q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xzk(zzk zzkVar, Context context) {
        super(context, "google_app_measurement_local.db");
        this.q = zzkVar;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getWritableDatabase() {
        try {
            return super.getWritableDatabase();
        } catch (SQLiteDatabaseLockedException e) {
            throw e;
        } catch (SQLiteException unused) {
            zzk zzkVar = this.q;
            k2l k2lVarD = zzkVar.d();
            f4l f4lVar = (f4l) zzkVar.q;
            k2lVarD.x.a("Opening the local database failed, dropping and recreating it");
            zrk zrkVar = f4lVar.v;
            if (!f4lVar.q.getDatabasePath("google_app_measurement_local.db").delete()) {
                zzkVar.d().x.b("Failed to delete corrupted local db file", "google_app_measurement_local.db");
            }
            try {
                return super.getWritableDatabase();
            } catch (SQLiteException e2) {
                zzkVar.d().x.b("Failed to open local database. Events will bypass local storage", e2);
                return null;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        leg.c1(this.q.d(), sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) throws Throwable {
        leg.b1(this.q.d(), sQLiteDatabase, "messages", "create table if not exists messages ( type INTEGER NOT NULL, entry BLOB NOT NULL)", "type,entry", zzk.w);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
