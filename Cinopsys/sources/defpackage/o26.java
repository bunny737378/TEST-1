package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class o26 {
    public static final o26 q;
    public static final o26 t;
    public static final /* synthetic */ o26[] u;

    static {
        o26 o26Var = new o26("MaterialOnly", 0);
        q = o26Var;
        o26 o26Var2 = new o26("MaterialAndContent", 1);
        t = o26Var2;
        u = new o26[]{o26Var, o26Var2};
    }

    public static o26 valueOf(String str) {
        return (o26) Enum.valueOf(o26.class, str);
    }

    public static o26[] values() {
        return (o26[]) u.clone();
    }
}
