package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class cv1 {
    public static final cv1 q;
    public static final cv1 t;
    public static final cv1 u;
    public static final cv1 v;
    public static final cv1 w;
    public static final cv1 x;
    public static final cv1 y;
    public static final /* synthetic */ cv1[] z;

    static {
        cv1 cv1Var = new cv1("MEDIA_TYPE", 0);
        q = cv1Var;
        cv1 cv1Var2 = new cv1("SHOW_TYPE", 1);
        t = cv1Var2;
        cv1 cv1Var3 = new cv1("ANIME_TYPE", 2);
        u = cv1Var3;
        cv1 cv1Var4 = new cv1("MOVIE_TYPE", 3);
        v = cv1Var4;
        cv1 cv1Var5 = new cv1("GENRES", 4);
        w = cv1Var5;
        cv1 cv1Var6 = new cv1("NETWORKS", 5);
        x = cv1Var6;
        cv1 cv1Var7 = new cv1("ADVANCED_FILTERS", 6);
        y = cv1Var7;
        z = new cv1[]{cv1Var, cv1Var2, cv1Var3, cv1Var4, cv1Var5, cv1Var6, cv1Var7};
    }

    public static cv1 valueOf(String str) {
        return (cv1) Enum.valueOf(cv1.class, str);
    }

    public static cv1[] values() {
        return (cv1[]) z.clone();
    }
}
