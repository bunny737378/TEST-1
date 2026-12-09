package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import java.io.Closeable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class rr5 implements Closeable {
    public static final String[] t = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    public static final String[] u = new String[0];
    public static final zj7 v;
    public static final zj7 w;
    public final SQLiteDatabase q;

    static {
        np2 np2Var = new np2((byte) 22);
        ip7 ip7Var = ip7.t;
        v = e77.H(ip7Var, np2Var);
        w = e77.H(ip7Var, new np2((byte) 23));
    }

    public rr5(SQLiteDatabase sQLiteDatabase) {
        this.q = sQLiteDatabase;
    }

    public final boolean P() {
        return this.q.inTransaction();
    }

    public final void c() {
        this.q.beginTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.q.close();
    }

    public final void g() {
        this.q.beginTransactionNonExclusive();
    }

    public final void i() throws IllegalAccessException, InvocationTargetException {
        zj7 zj7Var = w;
        if (((Method) zj7Var.getValue()) != null) {
            zj7 zj7Var2 = v;
            if (((Method) zj7Var2.getValue()) != null) {
                Method method = (Method) zj7Var.getValue();
                method.getClass();
                Method method2 = (Method) zj7Var2.getValue();
                method2.getClass();
                Object objInvoke = method2.invoke(this.q, null);
                if (objInvoke != null) {
                    method.invoke(objInvoke, 0, null, 0, null);
                    return;
                } else {
                    ds.r("Required value was null.");
                    return;
                }
            }
        }
        c();
    }

    public final yr5 l(String str) {
        str.getClass();
        SQLiteStatement sQLiteStatementCompileStatement = this.q.compileStatement(str);
        sQLiteStatementCompileStatement.getClass();
        return new yr5(sQLiteStatementCompileStatement);
    }

    public final void m() {
        this.q.endTransaction();
    }

    public final void p(String str) {
        this.q.execSQL(str);
    }

    public final void r(Object[] objArr) {
        this.q.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
    }

    public final Cursor v(wgg wggVar) {
        final cw cwVar = new cw(wggVar, (byte) 1);
        Cursor cursorRawQueryWithFactory = this.q.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: qr5
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return (Cursor) cwVar.n(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, wggVar.j(), u, null);
        cursorRawQueryWithFactory.getClass();
        return cursorRawQueryWithFactory;
    }

    public final void w() {
        this.q.setTransactionSuccessful();
    }
}
