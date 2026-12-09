package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class c18 {
    public static final c18 A;
    public static final c18 B;
    public static final c18 C;
    public static final /* synthetic */ c18[] D;
    public static final c18 q;
    public static final c18 t;
    public static final c18 u;
    public static final c18 v;
    public static final c18 w;
    public static final c18 x;
    public static final c18 y;
    public static final c18 z;

    static {
        c18 c18Var = new c18("RANK", 0);
        q = c18Var;
        c18 c18Var2 = new c18("TITLE", 1);
        t = c18Var2;
        c18 c18Var3 = new c18("RATING", 2);
        u = c18Var3;
        c18 c18Var4 = new c18("YEAR", 3);
        v = c18Var4;
        c18 c18Var5 = new c18("DATE_ADDED", 4);
        w = c18Var5;
        c18 c18Var6 = new c18("MY_RATING", 5);
        x = c18Var6;
        c18 c18Var7 = new c18("RUNTIME", 6);
        y = c18Var7;
        c18 c18Var8 = new c18("POPULARITY", 7);
        z = c18Var8;
        c18 c18Var9 = new c18("VOTES", 8);
        A = c18Var9;
        c18 c18Var10 = new c18("WATCHED", 9);
        B = c18Var10;
        c18 c18Var11 = new c18("COLLECTED", 10);
        C = c18Var11;
        D = new c18[]{c18Var, c18Var2, c18Var3, c18Var4, c18Var5, c18Var6, c18Var7, c18Var8, c18Var9, c18Var10, c18Var11};
    }

    public static c18 valueOf(String str) {
        return (c18) Enum.valueOf(c18.class, str);
    }

    public static c18[] values() {
        return (c18[]) D.clone();
    }
}
