package defpackage;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class vr5 extends SQLiteOpenHelper {
    public static final /* synthetic */ int z = 0;
    public final Context q;
    public final vgl t;
    public final xv2 u;
    public final boolean v;
    public boolean w;
    public final nsb x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vr5(Context context, String str, final vgl vglVar, final xv2 xv2Var, boolean z2) {
        String string;
        super(context, str, null, xv2Var.t, new DatabaseErrorHandler() { // from class: sr5
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                int i = vr5.z;
                sQLiteDatabase.getClass();
                vgl vglVar2 = vglVar;
                rr5 rr5Var = (rr5) vglVar2.t;
                if (rr5Var == null || !rr5Var.q.equals(sQLiteDatabase)) {
                    rr5Var = new rr5(sQLiteDatabase);
                    vglVar2.t = rr5Var;
                }
                SQLiteDatabase sQLiteDatabase2 = rr5Var.q;
                xv2Var.getClass();
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + rr5Var + ".path");
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        xv2.d(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> attachedDbs = null;
                try {
                    try {
                        attachedDbs = sQLiteDatabase2.getAttachedDbs();
                    } finally {
                        if (attachedDbs != null) {
                            Iterator<T> it = attachedDbs.iterator();
                            while (it.hasNext()) {
                                Object obj = ((Pair) it.next()).second;
                                obj.getClass();
                                xv2.d((String) obj);
                            }
                        } else {
                            String path2 = sQLiteDatabase2.getPath();
                            if (path2 != null) {
                                xv2.d(path2);
                            }
                        }
                    }
                } catch (SQLiteException unused) {
                }
                try {
                    rr5Var.close();
                } catch (IOException unused2) {
                }
                if (attachedDbs != null) {
                    return;
                }
            }
        });
        xv2Var.getClass();
        this.q = context;
        this.t = vglVar;
        this.u = xv2Var;
        this.v = z2;
        if (str == null) {
            string = UUID.randomUUID().toString();
            string.getClass();
        } else {
            string = str;
        }
        this.x = new nsb(context.getCacheDir(), string, false);
    }

    public final rr5 c(boolean z2) {
        rr5 rr5VarG;
        nsb nsbVar = this.x;
        try {
            nsbVar.a((this.y || getDatabaseName() == null) ? false : true);
            this.w = false;
            SQLiteDatabase sQLiteDatabaseI = i(z2);
            if (this.w) {
                close();
                rr5VarG = c(z2);
            } else {
                rr5VarG = g(sQLiteDatabaseI);
            }
            return rr5VarG;
        } finally {
            nsbVar.b();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        nsb nsbVar = this.x;
        try {
            nsbVar.a(nsbVar.a);
            super.close();
            this.t.t = null;
            this.y = false;
        } finally {
            nsbVar.b();
        }
    }

    public final rr5 g(SQLiteDatabase sQLiteDatabase) {
        vgl vglVar = this.t;
        vglVar.getClass();
        rr5 rr5Var = (rr5) vglVar.t;
        if (rr5Var != null && rr5Var.q.equals(sQLiteDatabase)) {
            return rr5Var;
        }
        rr5 rr5Var2 = new rr5(sQLiteDatabase);
        vglVar.t = rr5Var2;
        return rr5Var2;
    }

    public final SQLiteDatabase i(boolean z2) throws Throwable {
        SQLiteDatabase readableDatabase;
        SQLiteDatabase readableDatabase2;
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z3 = this.y;
        Context context = this.q;
        if (databaseName != null && !z3 && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            if (z2) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                writableDatabase.getClass();
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase3 = getReadableDatabase();
            readableDatabase3.getClass();
            return readableDatabase3;
        } catch (Throwable unused) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                if (z2) {
                    readableDatabase2 = getWritableDatabase();
                    readableDatabase2.getClass();
                } else {
                    readableDatabase2 = getReadableDatabase();
                    readableDatabase2.getClass();
                }
                return readableDatabase2;
            } catch (Throwable th) {
                th = th;
                if (th instanceof tr5) {
                    tr5 tr5Var = (tr5) th;
                    int iOrdinal = tr5Var.q.ordinal();
                    th = tr5Var.t;
                    if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                        throw th;
                    }
                    if (iOrdinal != 4) {
                        qp3.c();
                        return null;
                    }
                    if (!(th instanceof SQLiteException)) {
                        throw th;
                    }
                }
                if (!(th instanceof SQLiteException) || databaseName == null || !this.v) {
                    throw th;
                }
                context.deleteDatabase(databaseName);
                try {
                    if (z2) {
                        readableDatabase = getWritableDatabase();
                        readableDatabase.getClass();
                    } else {
                        readableDatabase = getReadableDatabase();
                        readableDatabase.getClass();
                    }
                    return readableDatabase;
                } catch (tr5 e) {
                    throw e.t;
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        boolean z2 = this.w;
        xv2 xv2Var = this.u;
        if (!z2 && xv2Var.t != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            g(sQLiteDatabase);
            xv2Var.getClass();
        } catch (Throwable th) {
            throw new tr5(ur5.q, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        try {
            this.u.i(g(sQLiteDatabase));
        } catch (Throwable th) {
            throw new tr5(ur5.t, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.w = true;
        try {
            this.u.k(g(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new tr5(ur5.v, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        if (!this.w) {
            try {
                this.u.j(g(sQLiteDatabase));
            } catch (Throwable th) {
                throw new tr5(ur5.w, th);
            }
        }
        this.y = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.w = true;
        try {
            this.u.k(g(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new tr5(ur5.u, th);
        }
    }
}
