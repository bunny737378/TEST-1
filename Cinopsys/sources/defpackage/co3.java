package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class co3 {
    public static final co3 q;
    public static final co3 t;
    public static final /* synthetic */ co3[] u;

    static {
        co3 co3Var = new co3("LOCAL", 0);
        q = co3Var;
        co3 co3Var2 = new co3("REMOTE", 1);
        t = co3Var2;
        u = new co3[]{co3Var, co3Var2};
    }

    public static co3 valueOf(String str) {
        return (co3) Enum.valueOf(co3.class, str);
    }

    public static co3[] values() {
        return (co3[]) u.clone();
    }
}
