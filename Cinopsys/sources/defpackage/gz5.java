package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class gz5 {
    public static final gz5 q;
    public static final gz5 t;
    public static final gz5 u;
    public static final /* synthetic */ gz5[] v;

    static {
        gz5 gz5Var = new gz5("Focused", 0);
        q = gz5Var;
        gz5 gz5Var2 = new gz5("Hovered", 1);
        t = gz5Var2;
        gz5 gz5Var3 = new gz5("Pressed", 2);
        u = gz5Var3;
        v = new gz5[]{gz5Var, gz5Var2, gz5Var3};
    }

    public static gz5 valueOf(String str) {
        return (gz5) Enum.valueOf(gz5.class, str);
    }

    public static gz5[] values() {
        return (gz5[]) v.clone();
    }
}
