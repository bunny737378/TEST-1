package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class y68 {
    public static final y68 q;
    public static final y68 t;
    public static final /* synthetic */ y68[] u;

    static {
        y68 y68Var = new y68("Ordered", 0);
        q = y68Var;
        y68 y68Var2 = new y68("Unordered", 1);
        t = y68Var2;
        u = new y68[]{y68Var, y68Var2};
    }

    public static y68 valueOf(String str) {
        return (y68) Enum.valueOf(y68.class, str);
    }

    public static y68[] values() {
        return (y68[]) u.clone();
    }
}
