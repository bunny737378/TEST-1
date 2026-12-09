package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class pi0 {
    public static final pi0 q;
    public static final pi0 t;
    public static final pi0 u;
    public static final /* synthetic */ pi0[] v;

    static {
        pi0 pi0Var = new pi0("LEFT", 0);
        q = pi0Var;
        pi0 pi0Var2 = new pi0("CENTER", 1);
        t = pi0Var2;
        pi0 pi0Var3 = new pi0("RIGHT", 2);
        u = pi0Var3;
        v = new pi0[]{pi0Var, pi0Var2, pi0Var3};
    }

    public static pi0 valueOf(String str) {
        return (pi0) Enum.valueOf(pi0.class, str);
    }

    public static pi0[] values() {
        return (pi0[]) v.clone();
    }
}
