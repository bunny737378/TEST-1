package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ks6 {
    public static final ks6 q;
    public static final ks6 t;
    public static final ks6 u;
    public static final /* synthetic */ ks6[] v;

    static {
        ks6 ks6Var = new ks6("NOT_NEEDED", 0);
        q = ks6Var;
        ks6 ks6Var2 = new ks6("DONE", 1);
        t = ks6Var2;
        ks6 ks6Var3 = new ks6("FAILED", 2);
        u = ks6Var3;
        v = new ks6[]{ks6Var, ks6Var2, ks6Var3};
    }

    public static ks6 valueOf(String str) {
        return (ks6) Enum.valueOf(ks6.class, str);
    }

    public static ks6[] values() {
        return (ks6[]) v.clone();
    }
}
