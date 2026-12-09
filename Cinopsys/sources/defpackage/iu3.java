package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class iu3 {
    public static final iu3 q;
    public static final iu3 t;
    public static final iu3 u;
    public static final /* synthetic */ iu3[] v;

    static {
        iu3 iu3Var = new iu3("Today", 0);
        q = iu3Var;
        iu3 iu3Var2 = new iu3("Yesterday", 1);
        t = iu3Var2;
        iu3 iu3Var3 = new iu3("Earlier", 2);
        u = iu3Var3;
        v = new iu3[]{iu3Var, iu3Var2, iu3Var3};
    }

    public static iu3 valueOf(String str) {
        return (iu3) Enum.valueOf(iu3.class, str);
    }

    public static iu3[] values() {
        return (iu3[]) v.clone();
    }
}
