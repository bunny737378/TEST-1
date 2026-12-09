package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class th9 {
    public static final th9 q;
    public static final th9 t;
    public static final th9 u;
    public static final th9 v;
    public static final /* synthetic */ th9[] w;

    static {
        th9 th9Var = new th9("MOVIES", 0);
        q = th9Var;
        th9 th9Var2 = new th9("SHOWS", 1);
        t = th9Var2;
        th9 th9Var3 = new th9("ANIME", 2);
        u = th9Var3;
        th9 th9Var4 = new th9("LISTS", 3);
        v = th9Var4;
        w = new th9[]{th9Var, th9Var2, th9Var3, th9Var4};
    }

    public static th9 valueOf(String str) {
        return (th9) Enum.valueOf(th9.class, str);
    }

    public static th9[] values() {
        return (th9[]) w.clone();
    }
}
