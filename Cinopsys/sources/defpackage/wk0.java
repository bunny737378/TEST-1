package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class wk0 {
    public static final /* synthetic */ wk0[] A;
    public static final wk0 q;
    public static final wk0 t;
    public static final wk0 u;
    public static final wk0 v;
    public static final wk0 w;
    public static final wk0 x;
    public static final wk0 y;
    public static final wk0 z;

    static {
        wk0 wk0Var = new wk0("WATCHED", 0);
        q = wk0Var;
        wk0 wk0Var2 = new wk0("RATING", 1);
        t = wk0Var2;
        wk0 wk0Var3 = new wk0("WATCHLIST", 2);
        u = wk0Var3;
        wk0 wk0Var4 = new wk0("COLLECTION", 3);
        v = wk0Var4;
        wk0 wk0Var5 = new wk0("FAVOURITE", 4);
        w = wk0Var5;
        wk0 wk0Var6 = new wk0("NOTE", 5);
        x = wk0Var6;
        wk0 wk0Var7 = new wk0("DROPPED", 6);
        y = wk0Var7;
        wk0 wk0Var8 = new wk0("HOLD", 7);
        z = wk0Var8;
        A = new wk0[]{wk0Var, wk0Var2, wk0Var3, wk0Var4, wk0Var5, wk0Var6, wk0Var7, wk0Var8};
    }

    public static wk0 valueOf(String str) {
        return (wk0) Enum.valueOf(wk0.class, str);
    }

    public static wk0[] values() {
        return (wk0[]) A.clone();
    }
}
