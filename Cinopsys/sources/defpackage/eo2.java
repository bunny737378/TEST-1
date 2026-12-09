package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class eo2 {
    public static final eo2 q;
    public static final eo2 t;
    public static final /* synthetic */ eo2[] u;

    static {
        eo2 eo2Var = new eo2("Full", 0);
        q = eo2Var;
        eo2 eo2Var2 = new eo2("Silhouette", 1);
        t = eo2Var2;
        u = new eo2[]{eo2Var, eo2Var2};
    }

    public static eo2 valueOf(String str) {
        return (eo2) Enum.valueOf(eo2.class, str);
    }

    public static eo2[] values() {
        return (eo2[]) u.clone();
    }
}
