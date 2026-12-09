package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class uk1 {
    public static final uk1 q;
    public static final uk1 t;
    public static final /* synthetic */ uk1[] u;

    static {
        uk1 uk1Var = new uk1("REVIEW", 0);
        q = uk1Var;
        uk1 uk1Var2 = new uk1("DESCRIPTION", 1);
        t = uk1Var2;
        u = new uk1[]{uk1Var, uk1Var2};
    }

    public static uk1 valueOf(String str) {
        return (uk1) Enum.valueOf(uk1.class, str);
    }

    public static uk1[] values() {
        return (uk1[]) u.clone();
    }
}
