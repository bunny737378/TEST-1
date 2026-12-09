package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class wa2 {
    public static final wa2 q;
    public static final /* synthetic */ wa2[] t;

    static {
        wa2 wa2Var = new wa2("Simple", 0);
        q = wa2Var;
        t = new wa2[]{wa2Var, new wa2("Full", 1)};
    }

    public static wa2 valueOf(String str) {
        return (wa2) Enum.valueOf(wa2.class, str);
    }

    public static wa2[] values() {
        return (wa2[]) t.clone();
    }
}
