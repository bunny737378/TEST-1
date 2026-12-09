package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class uw1 {
    public static final uw1 q;
    public static final uw1 t;
    public static final uw1 u;
    public static final uw1 v;
    public static final /* synthetic */ uw1[] w;

    static {
        uw1 uw1Var = new uw1("TODAY", 0);
        q = uw1Var;
        uw1 uw1Var2 = new uw1("TOMORROW", 1);
        t = uw1Var2;
        uw1 uw1Var3 = new uw1("YESTERDAY", 2);
        u = uw1Var3;
        uw1 uw1Var4 = new uw1("IN_DAYS", 3);
        v = uw1Var4;
        w = new uw1[]{uw1Var, uw1Var2, uw1Var3, uw1Var4};
    }

    public static uw1 valueOf(String str) {
        return (uw1) Enum.valueOf(uw1.class, str);
    }

    public static uw1[] values() {
        return (uw1[]) w.clone();
    }
}
