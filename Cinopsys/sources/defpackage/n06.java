package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class n06 {
    public static final n06 q;
    public static final n06 t;
    public static final /* synthetic */ n06[] u;

    static {
        n06 n06Var = new n06("InvalidGeometry", 0);
        q = n06Var;
        n06 n06Var2 = new n06("ExceedsLimits", 1);
        t = n06Var2;
        u = new n06[]{n06Var, n06Var2};
    }

    public static n06 valueOf(String str) {
        return (n06) Enum.valueOf(n06.class, str);
    }

    public static n06[] values() {
        return (n06[]) u.clone();
    }
}
