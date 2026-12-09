package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class y62 {
    public static final y62 q;
    public static final y62 t;
    public static final y62 u;
    public static final /* synthetic */ y62[] v;

    static {
        y62 y62Var = new y62("APP", 0);
        q = y62Var;
        y62 y62Var2 = new y62("SERVER", 1);
        t = y62Var2;
        y62 y62Var3 = new y62("LOCAL", 2);
        u = y62Var3;
        v = new y62[]{y62Var, y62Var2, y62Var3};
    }

    public static y62 valueOf(String str) {
        return (y62) Enum.valueOf(y62.class, str);
    }

    public static y62[] values() {
        return (y62[]) v.clone();
    }
}
