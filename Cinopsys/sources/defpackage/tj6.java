package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class tj6 {
    public static final tj6 q;
    public static final tj6 t;
    public static final tj6 u;
    public static final tj6 v;
    public static final /* synthetic */ tj6[] w;

    static {
        tj6 tj6Var = new tj6("MOVIES", 0);
        q = tj6Var;
        tj6 tj6Var2 = new tj6("SHOWS", 1);
        t = tj6Var2;
        tj6 tj6Var3 = new tj6("ANIME", 2);
        u = tj6Var3;
        tj6 tj6Var4 = new tj6("LISTS", 3);
        v = tj6Var4;
        w = new tj6[]{tj6Var, tj6Var2, tj6Var3, tj6Var4};
    }

    public static tj6 valueOf(String str) {
        return (tj6) Enum.valueOf(tj6.class, str);
    }

    public static tj6[] values() {
        return (tj6[]) w.clone();
    }
}
