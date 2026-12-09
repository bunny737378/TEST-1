package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class ue6 {
    public static final ue6 q;
    public static final ue6 t;
    public static final ue6 u;
    public static final /* synthetic */ ue6[] v;

    static {
        ue6 ue6Var = new ue6("NONE", 0);
        q = ue6Var;
        ue6 ue6Var2 = new ue6("ORIGINAL_ROW", 1);
        t = ue6Var2;
        ue6 ue6Var3 = new ue6("UNRESOLVED_SESSION", 2);
        u = ue6Var3;
        v = new ue6[]{ue6Var, ue6Var2, ue6Var3};
    }

    public static ue6 valueOf(String str) {
        return (ue6) Enum.valueOf(ue6.class, str);
    }

    public static ue6[] values() {
        return (ue6[]) v.clone();
    }
}
