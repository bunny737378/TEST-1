package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class ue4 {
    public static final ue4 q;
    public static final ue4 t;
    public static final ue4 u;
    public static final ue4 v;
    public static final /* synthetic */ ue4[] w;

    static {
        ue4 ue4Var = new ue4("Up", 0);
        q = ue4Var;
        ue4 ue4Var2 = new ue4("Drag", 1);
        t = ue4Var2;
        ue4 ue4Var3 = new ue4("Timeout", 2);
        u = ue4Var3;
        ue4 ue4Var4 = new ue4("Cancel", 3);
        v = ue4Var4;
        w = new ue4[]{ue4Var, ue4Var2, ue4Var3, ue4Var4};
    }

    public static ue4 valueOf(String str) {
        return (ue4) Enum.valueOf(ue4.class, str);
    }

    public static ue4[] values() {
        return (ue4[]) w.clone();
    }
}
