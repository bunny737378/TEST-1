package defpackage;

import android.database.sqlite.SQLiteStatement;

/* JADX INFO: loaded from: classes.dex */
public final class yr5 extends xr5 implements vgg {
    public final SQLiteStatement t;

    public yr5(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.t = sQLiteStatement;
    }

    public final void c() {
        this.t.execute();
    }
}
