package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class fa6 {
    public static final fa6 q;
    public static final fa6 t;
    public static final /* synthetic */ fa6[] u;

    static {
        fa6 fa6Var = new fa6("Effect", 0);
        q = fa6Var;
        fa6 fa6Var2 = new fa6("Source", 1);
        t = fa6Var2;
        u = new fa6[]{fa6Var, fa6Var2};
    }

    public static fa6 valueOf(String str) {
        return (fa6) Enum.valueOf(fa6.class, str);
    }

    public static fa6[] values() {
        return (fa6[]) u.clone();
    }
}
