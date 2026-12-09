package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class tb9 {
    public static final tb9 q;
    public static final tb9 t;
    public static final /* synthetic */ tb9[] u;

    static {
        tb9 tb9Var = new tb9("HIGH", 0);
        q = tb9Var;
        tb9 tb9Var2 = new tb9("LOW", 1);
        t = tb9Var2;
        u = new tb9[]{tb9Var, tb9Var2};
    }

    public static tb9 valueOf(String str) {
        return (tb9) Enum.valueOf(tb9.class, str);
    }

    public static tb9[] values() {
        return (tb9[]) u.clone();
    }
}
