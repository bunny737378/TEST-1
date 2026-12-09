package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class hh3 {
    public static final hh3 q;
    public static final hh3 t;
    public static final hh3 u;
    public static final /* synthetic */ hh3[] v;

    static {
        hh3 hh3Var = new hh3("CROSSED", 0);
        q = hh3Var;
        hh3 hh3Var2 = new hh3("NOT_CROSSED", 1);
        t = hh3Var2;
        hh3 hh3Var3 = new hh3("COLLAPSED", 2);
        u = hh3Var3;
        v = new hh3[]{hh3Var, hh3Var2, hh3Var3};
    }

    public static hh3 valueOf(String str) {
        return (hh3) Enum.valueOf(hh3.class, str);
    }

    public static hh3[] values() {
        return (hh3[]) v.clone();
    }
}
