package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class tv1 {
    public static final tv1 q;
    public static final tv1 t;
    public static final tv1 u;
    public static final /* synthetic */ tv1[] v;
    public static final /* synthetic */ ws4 w;

    static {
        tv1 tv1Var = new tv1("SHOWS", 0);
        q = tv1Var;
        tv1 tv1Var2 = new tv1("ANIME", 1);
        t = tv1Var2;
        tv1 tv1Var3 = new tv1("MOVIES", 2);
        u = tv1Var3;
        tv1[] tv1VarArr = {tv1Var, tv1Var2, tv1Var3};
        v = tv1VarArr;
        w = new ws4(tv1VarArr);
    }

    public static tv1 valueOf(String str) {
        return (tv1) Enum.valueOf(tv1.class, str);
    }

    public static tv1[] values() {
        return (tv1[]) v.clone();
    }
}
