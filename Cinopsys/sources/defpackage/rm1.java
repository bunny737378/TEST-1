package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class rm1 {
    public static final rm1 A;
    public static final rm1 B;
    public static final rm1 C;
    public static final rm1 D;
    public static final rm1 E;
    public static final rm1 F;
    public static final rm1 G;
    public static final /* synthetic */ rm1[] H;
    public static final rm1 q;
    public static final rm1 t;
    public static final rm1 u;
    public static final rm1 v;
    public static final rm1 w;
    public static final rm1 x;
    public static final rm1 y;
    public static final rm1 z;

    static {
        rm1 rm1Var = new rm1("MOVIE_TYPE", 0);
        q = rm1Var;
        rm1 rm1Var2 = new rm1("SHOW_TYPE", 1);
        t = rm1Var2;
        rm1 rm1Var3 = new rm1("ANIME_TYPE", 2);
        u = rm1Var3;
        rm1 rm1Var4 = new rm1("SIMKL_MOVIE_TRENDING_WINDOW", 3);
        v = rm1Var4;
        rm1 rm1Var5 = new rm1("SIMKL_SHOW_TRENDING_WINDOW", 4);
        w = rm1Var5;
        rm1 rm1Var6 = new rm1("SIMKL_ANIME_TRENDING_WINDOW", 5);
        x = rm1Var6;
        rm1 rm1Var7 = new rm1("MOVIE_GENRES", 6);
        y = rm1Var7;
        rm1 rm1Var8 = new rm1("SHOW_GENRES", 7);
        z = rm1Var8;
        rm1 rm1Var9 = new rm1("ANIME_GENRES", 8);
        A = rm1Var9;
        rm1 rm1Var10 = new rm1("NETWORKS", 9);
        B = rm1Var10;
        rm1 rm1Var11 = new rm1("WATCH_PROVIDERS", 10);
        C = rm1Var11;
        rm1 rm1Var12 = new rm1("MOVIE_ADVANCED_FILTERS", 11);
        D = rm1Var12;
        rm1 rm1Var13 = new rm1("SHOW_ADVANCED_FILTERS", 12);
        E = rm1Var13;
        rm1 rm1Var14 = new rm1("LIST_SORT_TYPE", 13);
        F = rm1Var14;
        rm1 rm1Var15 = new rm1("LIST_FILTER_TYPE", 14);
        G = rm1Var15;
        H = new rm1[]{rm1Var, rm1Var2, rm1Var3, rm1Var4, rm1Var5, rm1Var6, rm1Var7, rm1Var8, rm1Var9, rm1Var10, rm1Var11, rm1Var12, rm1Var13, rm1Var14, rm1Var15};
    }

    public static rm1 valueOf(String str) {
        return (rm1) Enum.valueOf(rm1.class, str);
    }

    public static rm1[] values() {
        return (rm1[]) H.clone();
    }
}
