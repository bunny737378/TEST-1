package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class se6 {
    public static final se6 q;
    public static final se6 t;
    public static final se6 u;
    public static final se6 v;
    public static final se6 w;
    public static final /* synthetic */ se6[] x;

    static {
        se6 se6Var = new se6("SYNCED", 0);
        q = se6Var;
        se6 se6Var2 = new se6("LOCAL", 1);
        t = se6Var2;
        se6 se6Var3 = new se6("UNBOUND", 2);
        u = se6Var3;
        se6 se6Var4 = new se6("RESTORED", 3);
        v = se6Var4;
        se6 se6Var5 = new se6("UNKNOWN", 4);
        w = se6Var5;
        x = new se6[]{se6Var, se6Var2, se6Var3, se6Var4, se6Var5};
    }

    public static se6 valueOf(String str) {
        return (se6) Enum.valueOf(se6.class, str);
    }

    public static se6[] values() {
        return (se6[]) x.clone();
    }
}
