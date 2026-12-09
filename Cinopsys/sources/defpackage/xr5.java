package defpackage;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: loaded from: classes.dex */
public class xr5 implements vgg {
    public final SQLiteProgram q;

    public xr5(SQLiteProgram sQLiteProgram) {
        this.q = sQLiteProgram;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.q.close();
    }

    @Override // defpackage.vgg
    public final void e(int i, long j) {
        this.q.bindLong(i, j);
    }

    @Override // defpackage.vgg
    public final void f(int i, byte[] bArr) {
        this.q.bindBlob(i, bArr);
    }

    @Override // defpackage.vgg
    public final void h(double d, int i) {
        this.q.bindDouble(i, d);
    }

    @Override // defpackage.vgg
    public final void j(int i) {
        this.q.bindNull(i);
    }

    @Override // defpackage.vgg
    public final void k() {
        this.q.clearBindings();
    }

    @Override // defpackage.vgg
    public final void o(int i, String str) {
        str.getClass();
        this.q.bindString(i, str);
    }
}
