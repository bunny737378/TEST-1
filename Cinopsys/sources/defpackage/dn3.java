package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class dn3 {
    public static final dn3 q;
    public static final dn3 t;
    public static final dn3 u;
    public static final /* synthetic */ dn3[] v;

    static {
        dn3 dn3Var = new dn3("OK", 0);
        q = dn3Var;
        dn3 dn3Var2 = new dn3("LOW", 1);
        t = dn3Var2;
        dn3 dn3Var3 = new dn3("EXHAUSTED", 2);
        u = dn3Var3;
        v = new dn3[]{dn3Var, dn3Var2, dn3Var3};
    }

    public static dn3 valueOf(String str) {
        return (dn3) Enum.valueOf(dn3.class, str);
    }

    public static dn3[] values() {
        return (dn3[]) v.clone();
    }
}
