package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ip7 {
    public static final ip7 q;
    public static final ip7 t;
    public static final ip7 u;
    public static final /* synthetic */ ip7[] v;

    static {
        ip7 ip7Var = new ip7("SYNCHRONIZED", 0);
        q = ip7Var;
        ip7 ip7Var2 = new ip7("PUBLICATION", 1);
        t = ip7Var2;
        ip7 ip7Var3 = new ip7("NONE", 2);
        u = ip7Var3;
        v = new ip7[]{ip7Var, ip7Var2, ip7Var3};
    }

    public static ip7 valueOf(String str) {
        return (ip7) Enum.valueOf(ip7.class, str);
    }

    public static ip7[] values() {
        return (ip7[]) v.clone();
    }
}
