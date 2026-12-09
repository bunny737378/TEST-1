package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class yb1 {
    public static final yb1 q;
    public static final yb1 t;
    public static final yb1 u;
    public static final /* synthetic */ yb1[] v;

    static {
        yb1 yb1Var = new yb1("PRESENT", 0);
        q = yb1Var;
        yb1 yb1Var2 = new yb1("ABSENT", 1);
        t = yb1Var2;
        yb1 yb1Var3 = new yb1("PRESENT_OPTIONAL", 2);
        u = yb1Var3;
        v = new yb1[]{yb1Var, yb1Var2, yb1Var3, new yb1("ABSENT_OPTIONAL", 3)};
    }

    public static yb1 valueOf(String str) {
        return (yb1) Enum.valueOf(yb1.class, str);
    }

    public static yb1[] values() {
        return (yb1[]) v.clone();
    }
}
