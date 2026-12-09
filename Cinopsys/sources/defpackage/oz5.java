package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class oz5 {
    public static final oz5 q;
    public static final /* synthetic */ oz5[] t;

    static {
        oz5 oz5Var = new oz5("MatchedGeometry", 0);
        q = oz5Var;
        t = new oz5[]{oz5Var, new oz5("Materialize", 1), new oz5("None", 2)};
    }

    public static oz5 valueOf(String str) {
        return (oz5) Enum.valueOf(oz5.class, str);
    }

    public static oz5[] values() {
        return (oz5[]) t.clone();
    }
}
