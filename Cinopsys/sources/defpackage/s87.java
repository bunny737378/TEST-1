package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class s87 {
    public static final s87 q;
    public static final s87 t;
    public static final s87 u;
    public static final s87 v;
    public static final /* synthetic */ s87[] w;

    static {
        s87 s87Var = new s87("LookaheadMeasurement", 0);
        q = s87Var;
        s87 s87Var2 = new s87("LookaheadPlacement", 1);
        t = s87Var2;
        s87 s87Var3 = new s87("Measurement", 2);
        u = s87Var3;
        s87 s87Var4 = new s87("Placement", 3);
        v = s87Var4;
        w = new s87[]{s87Var, s87Var2, s87Var3, s87Var4};
    }

    public static s87 valueOf(String str) {
        return (s87) Enum.valueOf(s87.class, str);
    }

    public static s87[] values() {
        return (s87[]) w.clone();
    }
}
