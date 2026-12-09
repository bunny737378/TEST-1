package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class db9 {
    public static final db9 q;
    public static final db9 t;
    public static final /* synthetic */ db9[] u;

    static {
        db9 db9Var = new db9("Min", 0);
        q = db9Var;
        db9 db9Var2 = new db9("Max", 1);
        t = db9Var2;
        u = new db9[]{db9Var, db9Var2};
    }

    public static db9 valueOf(String str) {
        return (db9) Enum.valueOf(db9.class, str);
    }

    public static db9[] values() {
        return (db9[]) u.clone();
    }
}
