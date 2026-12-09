package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class g75 {
    public static final g75 q;
    public static final g75 t;
    public static final g75 u;
    public static final /* synthetic */ g75[] v;
    public static final /* synthetic */ ws4 w;

    static {
        g75 g75Var = new g75("ALL", 0);
        q = g75Var;
        g75 g75Var2 = new g75("MOVIES", 1);
        t = g75Var2;
        g75 g75Var3 = new g75("SHOWS", 2);
        u = g75Var3;
        g75[] g75VarArr = {g75Var, g75Var2, g75Var3, new g75("SEASONS", 3), new g75("EPISODES", 4), new g75("PEOPLE", 5)};
        v = g75VarArr;
        w = new ws4(g75VarArr);
    }

    public static g75 valueOf(String str) {
        return (g75) Enum.valueOf(g75.class, str);
    }

    public static g75[] values() {
        return (g75[]) v.clone();
    }
}
