package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class o27 {
    public static final o27 q;
    public static final o27 t;
    public static final o27 u;
    public static final /* synthetic */ o27[] v;

    static {
        o27 o27Var = new o27("Focused", 0);
        q = o27Var;
        o27 o27Var2 = new o27("UnfocusedEmpty", 1);
        t = o27Var2;
        o27 o27Var3 = new o27("UnfocusedNotEmpty", 2);
        u = o27Var3;
        v = new o27[]{o27Var, o27Var2, o27Var3};
    }

    public static o27 valueOf(String str) {
        return (o27) Enum.valueOf(o27.class, str);
    }

    public static o27[] values() {
        return (o27[]) v.clone();
    }
}
