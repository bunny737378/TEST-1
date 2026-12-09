package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class z68 {
    public static final z68 q;
    public static final z68 t;
    public static final z68 u;
    public static final z68 v;
    public static final z68 w;
    public static final z68 x;
    public static final /* synthetic */ z68[] y;

    static {
        z68 z68Var = new z68("ALL", 0);
        q = z68Var;
        z68 z68Var2 = new z68("MOVIES", 1);
        t = z68Var2;
        z68 z68Var3 = new z68("SHOWS", 2);
        u = z68Var3;
        z68 z68Var4 = new z68("ANIME", 3);
        v = z68Var4;
        z68 z68Var5 = new z68("SEASONS", 4);
        w = z68Var5;
        z68 z68Var6 = new z68("EPISODES", 5);
        x = z68Var6;
        y = new z68[]{z68Var, z68Var2, z68Var3, z68Var4, z68Var5, z68Var6};
    }

    public static z68 valueOf(String str) {
        return (z68) Enum.valueOf(z68.class, str);
    }

    public static z68[] values() {
        return (z68[]) y.clone();
    }
}
