package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class w63 {
    public static final w63 q;
    public static final w63 t;
    public static final /* synthetic */ w63[] u;

    static {
        w63 w63Var = new w63("VIEW_APPEAR", 0);
        q = w63Var;
        w63 w63Var2 = new w63("VIEW_DISAPPEAR", 1);
        t = w63Var2;
        u = new w63[]{w63Var, w63Var2};
    }

    public static w63 valueOf(String str) {
        return (w63) Enum.valueOf(w63.class, str);
    }

    public static w63[] values() {
        return (w63[]) u.clone();
    }
}
