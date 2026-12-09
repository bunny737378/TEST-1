package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class kz1 {
    public static final kz1 q;
    public static final kz1 t;
    public static final kz1 u;
    public static final /* synthetic */ kz1[] v;

    static {
        kz1 kz1Var = new kz1("ALL_TIME", 0);
        q = kz1Var;
        kz1 kz1Var2 = new kz1("THIS_YEAR", 1);
        t = kz1Var2;
        kz1 kz1Var3 = new kz1("THIS_MONTH", 2);
        u = kz1Var3;
        v = new kz1[]{kz1Var, kz1Var2, kz1Var3};
    }

    public static kz1 valueOf(String str) {
        return (kz1) Enum.valueOf(kz1.class, str);
    }

    public static kz1[] values() {
        return (kz1[]) v.clone();
    }
}
