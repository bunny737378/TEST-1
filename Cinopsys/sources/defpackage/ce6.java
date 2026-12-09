package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class ce6 {
    public static final ce6 q;
    public static final ce6 t;
    public static final ce6 u;
    public static final ce6 v;
    public static final ce6 w;
    public static final ce6 x;
    public static final ce6 y;
    public static final /* synthetic */ ce6[] z;

    static {
        ce6 ce6Var = new ce6("WATCHED", 0);
        q = ce6Var;
        ce6 ce6Var2 = new ce6("WATCHLIST", 1);
        t = ce6Var2;
        ce6 ce6Var3 = new ce6("LISTS", 2);
        u = ce6Var3;
        ce6 ce6Var4 = new ce6("COMMENTS", 3);
        v = ce6Var4;
        ce6 ce6Var5 = new ce6("FAVOURITES", 4);
        w = ce6Var5;
        ce6 ce6Var6 = new ce6("RATINGS", 5);
        x = ce6Var6;
        ce6 ce6Var7 = new ce6("LIKED_LISTS", 6);
        y = ce6Var7;
        z = new ce6[]{ce6Var, ce6Var2, ce6Var3, ce6Var4, ce6Var5, ce6Var6, ce6Var7};
    }

    public static ce6 valueOf(String str) {
        return (ce6) Enum.valueOf(ce6.class, str);
    }

    public static ce6[] values() {
        return (ce6[]) z.clone();
    }
}
