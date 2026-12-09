package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class jp2 {
    public static final jp2 q;
    public static final jp2 t;
    public static final jp2 u;
    public static final /* synthetic */ jp2[] v;

    static {
        jp2 jp2Var = new jp2("ALL", 0);
        q = jp2Var;
        jp2 jp2Var2 = new jp2("REVIEWS", 1);
        t = jp2Var2;
        jp2 jp2Var3 = new jp2("SHOUTS", 2);
        u = jp2Var3;
        v = new jp2[]{jp2Var, jp2Var2, jp2Var3};
    }

    public static jp2 valueOf(String str) {
        return (jp2) Enum.valueOf(jp2.class, str);
    }

    public static jp2[] values() {
        return (jp2[]) v.clone();
    }
}
