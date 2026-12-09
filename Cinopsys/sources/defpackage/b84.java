package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class b84 {
    public static final b84 q;
    public static final b84 t;
    public static final b84 u;
    public static final /* synthetic */ b84[] v;

    static {
        b84 b84Var = new b84("Vertical", 0);
        q = b84Var;
        b84 b84Var2 = new b84("Horizontal", 1);
        t = b84Var2;
        b84 b84Var3 = new b84("Both", 2);
        u = b84Var3;
        v = new b84[]{b84Var, b84Var2, b84Var3};
    }

    public static b84 valueOf(String str) {
        return (b84) Enum.valueOf(b84.class, str);
    }

    public static b84[] values() {
        return (b84[]) v.clone();
    }
}
