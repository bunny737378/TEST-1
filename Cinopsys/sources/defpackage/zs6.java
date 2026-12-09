package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class zs6 {
    public static final zs6 A;
    public static final /* synthetic */ zs6[] B;
    public static final zs6 q;
    public static final zs6 t;
    public static final zs6 u;
    public static final zs6 v;
    public static final zs6 w;
    public static final zs6 x;
    public static final zs6 y;
    public static final zs6 z;

    static {
        zs6 zs6Var = new zs6("SIMKL", 0);
        q = zs6Var;
        zs6 zs6Var2 = new zs6("TRAKT", 1);
        t = zs6Var2;
        zs6 zs6Var3 = new zs6("IMDB", 2);
        u = zs6Var3;
        zs6 zs6Var4 = new zs6("TMDB", 3);
        v = zs6Var4;
        zs6 zs6Var5 = new zs6("TVDB", 4);
        w = zs6Var5;
        zs6 zs6Var6 = new zs6("MAL", 5);
        x = zs6Var6;
        zs6 zs6Var7 = new zs6("ANILIST", 6);
        zs6 zs6Var8 = new zs6("ANIDB", 7);
        y = zs6Var8;
        zs6 zs6Var9 = new zs6("SLUG", 8);
        z = zs6Var9;
        zs6 zs6Var10 = new zs6("WETRAKR", 9);
        A = zs6Var10;
        B = new zs6[]{zs6Var, zs6Var2, zs6Var3, zs6Var4, zs6Var5, zs6Var6, zs6Var7, zs6Var8, zs6Var9, zs6Var10};
    }

    public static zs6 valueOf(String str) {
        return (zs6) Enum.valueOf(zs6.class, str);
    }

    public static zs6[] values() {
        return (zs6[]) B.clone();
    }
}
