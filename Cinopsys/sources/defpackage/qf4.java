package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class qf4 {
    public static final qf4 q;
    public static final qf4 t;
    public static final qf4 u;
    public static final /* synthetic */ qf4[] v;

    static {
        qf4 qf4Var = new qf4("Yes", 0);
        q = qf4Var;
        qf4 qf4Var2 = new qf4("No", 1);
        t = qf4Var2;
        qf4 qf4Var3 = new qf4("NotInitialized", 2);
        u = qf4Var3;
        v = new qf4[]{qf4Var, qf4Var2, qf4Var3};
    }

    public static qf4 valueOf(String str) {
        return (qf4) Enum.valueOf(qf4.class, str);
    }

    public static qf4[] values() {
        return (qf4[]) v.clone();
    }
}
