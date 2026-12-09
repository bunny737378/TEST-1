package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class e75 {
    public static final e75 q;
    public static final /* synthetic */ e75[] t;
    public static final /* synthetic */ ws4 u;

    static {
        e75 e75Var = new e75("RANK", 0);
        q = e75Var;
        e75[] e75VarArr = {e75Var, new e75("DATE_ADDED", 1), new e75("TITLE", 2), new e75("RATING", 3), new e75("YEAR", 4), new e75("RUNTIME", 5)};
        t = e75VarArr;
        u = new ws4(e75VarArr);
    }

    public static e75 valueOf(String str) {
        return (e75) Enum.valueOf(e75.class, str);
    }

    public static e75[] values() {
        return (e75[]) t.clone();
    }
}
