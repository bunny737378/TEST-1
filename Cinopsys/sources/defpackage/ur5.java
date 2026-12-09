package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class ur5 {
    public static final ur5 q;
    public static final ur5 t;
    public static final ur5 u;
    public static final ur5 v;
    public static final ur5 w;
    public static final /* synthetic */ ur5[] x;

    static {
        ur5 ur5Var = new ur5("ON_CONFIGURE", 0);
        q = ur5Var;
        ur5 ur5Var2 = new ur5("ON_CREATE", 1);
        t = ur5Var2;
        ur5 ur5Var3 = new ur5("ON_UPGRADE", 2);
        u = ur5Var3;
        ur5 ur5Var4 = new ur5("ON_DOWNGRADE", 3);
        v = ur5Var4;
        ur5 ur5Var5 = new ur5("ON_OPEN", 4);
        w = ur5Var5;
        x = new ur5[]{ur5Var, ur5Var2, ur5Var3, ur5Var4, ur5Var5};
    }

    public static ur5 valueOf(String str) {
        return (ur5) Enum.valueOf(ur5.class, str);
    }

    public static ur5[] values() {
        return (ur5[]) x.clone();
    }
}
