package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class pl2 {
    public static final pl2 q;
    public static final pl2 t;
    public static final pl2 u;
    public static final pl2 v;
    public static final /* synthetic */ pl2[] w;
    public static final /* synthetic */ ws4 x;

    static {
        pl2 pl2Var = new pl2("ALL", 0);
        q = pl2Var;
        pl2 pl2Var2 = new pl2("MOVIES", 1);
        t = pl2Var2;
        pl2 pl2Var3 = new pl2("SHOWS", 2);
        u = pl2Var3;
        pl2 pl2Var4 = new pl2("ANIME", 3);
        v = pl2Var4;
        pl2[] pl2VarArr = {pl2Var, pl2Var2, pl2Var3, pl2Var4};
        w = pl2VarArr;
        x = new ws4(pl2VarArr);
    }

    public static ws4 a() {
        return x;
    }

    public static pl2 valueOf(String str) {
        return (pl2) Enum.valueOf(pl2.class, str);
    }

    public static pl2[] values() {
        return (pl2[]) w.clone();
    }
}
