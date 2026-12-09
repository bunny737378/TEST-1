package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class rr7 {
    public static final rr7 q;
    public static final rr7 t;
    public static final rr7 u;
    public static final rr7 v;
    public static final rr7 w;
    public static final rr7 x;
    public static final /* synthetic */ rr7[] y;

    static {
        rr7 rr7Var = new rr7("WATCHED", 0);
        q = rr7Var;
        rr7 rr7Var2 = new rr7("WATCHING", 1);
        t = rr7Var2;
        rr7 rr7Var3 = new rr7("CAUGHT_UP", 2);
        u = rr7Var3;
        rr7 rr7Var4 = new rr7("FINISHED", 3);
        v = rr7Var4;
        rr7 rr7Var5 = new rr7("ON_HOLD", 4);
        w = rr7Var5;
        rr7 rr7Var6 = new rr7("WATCHLIST", 5);
        x = rr7Var6;
        y = new rr7[]{rr7Var, rr7Var2, rr7Var3, rr7Var4, rr7Var5, rr7Var6};
    }

    public static rr7 valueOf(String str) {
        return (rr7) Enum.valueOf(rr7.class, str);
    }

    public static rr7[] values() {
        return (rr7[]) y.clone();
    }
}
