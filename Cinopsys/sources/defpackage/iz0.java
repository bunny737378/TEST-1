package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class iz0 {
    public static final iz0 q;
    public static final iz0 t;
    public static final iz0 u;
    public static final /* synthetic */ iz0[] v;

    static {
        iz0 iz0Var = new iz0("SIGN_IN", 0);
        q = iz0Var;
        iz0 iz0Var2 = new iz0("RECONNECT", 1);
        t = iz0Var2;
        iz0 iz0Var3 = new iz0("CHOOSE", 2);
        u = iz0Var3;
        v = new iz0[]{iz0Var, iz0Var2, iz0Var3};
    }

    public static iz0 valueOf(String str) {
        return (iz0) Enum.valueOf(iz0.class, str);
    }

    public static iz0[] values() {
        return (iz0[]) v.clone();
    }
}
