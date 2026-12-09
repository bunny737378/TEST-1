package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class br2 {
    public static final br2 q;
    public static final br2 t;
    public static final br2 u;
    public static final /* synthetic */ br2[] v;
    public static final /* synthetic */ ws4 w;

    static {
        br2 br2Var = new br2("BACKEND", 0);
        q = br2Var;
        br2 br2Var2 = new br2("TRAKT", 1);
        t = br2Var2;
        br2 br2Var3 = new br2("TMDB", 2);
        u = br2Var3;
        br2[] br2VarArr = {br2Var, br2Var2, br2Var3};
        v = br2VarArr;
        w = new ws4(br2VarArr);
    }

    public static br2 valueOf(String str) {
        return (br2) Enum.valueOf(br2.class, str);
    }

    public static br2[] values() {
        return (br2[]) v.clone();
    }
}
