package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class gk5 {
    public static final gk5 q;
    public static final gk5 t;
    public static final gk5 u;
    public static final /* synthetic */ gk5[] v;

    static {
        gk5 gk5Var = new gk5("Active", 0);
        q = gk5Var;
        gk5 gk5Var2 = new gk5("ActiveParent", 1);
        t = gk5Var2;
        gk5 gk5Var3 = new gk5("Captured", 2);
        gk5 gk5Var4 = new gk5("Inactive", 3);
        u = gk5Var4;
        v = new gk5[]{gk5Var, gk5Var2, gk5Var3, gk5Var4};
    }

    public static gk5 valueOf(String str) {
        return (gk5) Enum.valueOf(gk5.class, str);
    }

    public static gk5[] values() {
        return (gk5[]) v.clone();
    }

    public final boolean a() {
        int iOrdinal = ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return false;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return false;
                }
                qp3.c();
                return false;
            }
        }
        return true;
    }
}
