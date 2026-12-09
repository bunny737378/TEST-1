package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class da1 {
    public static final da1 q;
    public static final da1 t;
    public static final /* synthetic */ da1[] u;

    static {
        da1 da1Var = new da1("GPU", 0);
        q = da1Var;
        da1 da1Var2 = new da1("CPU", 1);
        t = da1Var2;
        u = new da1[]{da1Var, da1Var2};
    }

    public static da1 valueOf(String str) {
        return (da1) Enum.valueOf(da1.class, str);
    }

    public static da1[] values() {
        return (da1[]) u.clone();
    }
}
