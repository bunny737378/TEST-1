package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class b18 {
    public static final b18 q;
    public static final b18 t;
    public static final /* synthetic */ b18[] u;

    static {
        b18 b18Var = new b18("ASCENDING", 0);
        q = b18Var;
        b18 b18Var2 = new b18("DESCENDING", 1);
        t = b18Var2;
        u = new b18[]{b18Var, b18Var2};
    }

    public static b18 valueOf(String str) {
        return (b18) Enum.valueOf(b18.class, str);
    }

    public static b18[] values() {
        return (b18[]) u.clone();
    }
}
