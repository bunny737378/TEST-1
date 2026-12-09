package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class bm9 {
    public final byte a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public bm9(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public void a(rr5 rr5Var) {
        rr5Var.getClass();
        throw new zca("Migration functionality with a SupportSQLiteDatabase (without a provided SQLiteDriver) requires overriding the migrate(SupportSQLiteDatabase) function.");
    }

    public void b(bjd bjdVar) {
        bjdVar.getClass();
        if (!(bjdVar instanceof ogg)) {
            throw new zca("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
        }
        a(((ogg) bjdVar).q);
    }
}
