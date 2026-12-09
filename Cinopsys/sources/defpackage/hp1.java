package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class hp1 {
    public static final hp1 q;
    public static final hp1 t;
    public static final hp1 u;
    public static final /* synthetic */ hp1[] v;

    static {
        hp1 hp1Var = new hp1("SUSPEND", 0);
        q = hp1Var;
        hp1 hp1Var2 = new hp1("DROP_OLDEST", 1);
        t = hp1Var2;
        hp1 hp1Var3 = new hp1("DROP_LATEST", 2);
        u = hp1Var3;
        v = new hp1[]{hp1Var, hp1Var2, hp1Var3};
    }

    public static hp1 valueOf(String str) {
        return (hp1) Enum.valueOf(hp1.class, str);
    }

    public static hp1[] values() {
        return (hp1[]) v.clone();
    }
}
