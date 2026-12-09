package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class iy5 {
    public static final iy5 q;
    public static final iy5 t;
    public static final iy5 u;
    public static final /* synthetic */ iy5[] v;

    static {
        iy5 iy5Var = new iy5("Full", 0);
        q = iy5Var;
        iy5 iy5Var2 = new iy5("Native", 1);
        t = iy5Var2;
        iy5 iy5Var3 = new iy5("None", 2);
        u = iy5Var3;
        v = new iy5[]{iy5Var, iy5Var2, iy5Var3};
    }

    public static iy5 valueOf(String str) {
        return (iy5) Enum.valueOf(iy5.class, str);
    }

    public static iy5[] values() {
        return (iy5[]) v.clone();
    }
}
