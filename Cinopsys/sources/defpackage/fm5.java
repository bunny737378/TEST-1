package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class fm5 {
    public static final fm5 q;
    public static final fm5 t;
    public static final fm5 u;
    public static final /* synthetic */ fm5[] v;

    static {
        fm5 fm5Var = new fm5("STORED", 0);
        q = fm5Var;
        fm5 fm5Var2 = new fm5("GIVE_UP", 1);
        t = fm5Var2;
        fm5 fm5Var3 = new fm5("TRANSIENT", 2);
        u = fm5Var3;
        v = new fm5[]{fm5Var, fm5Var2, fm5Var3};
    }

    public static fm5 valueOf(String str) {
        return (fm5) Enum.valueOf(fm5.class, str);
    }

    public static fm5[] values() {
        return (fm5[]) v.clone();
    }
}
