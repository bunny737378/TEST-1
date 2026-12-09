package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class dw4 {
    public static final dw4 q;
    public static final dw4 t;
    public static final dw4 u;
    public static final /* synthetic */ dw4[] v;

    static {
        dw4 dw4Var = new dw4("LOADING", 0);
        q = dw4Var;
        dw4 dw4Var2 = new dw4("READY", 1);
        t = dw4Var2;
        dw4 dw4Var3 = new dw4("ABSENT", 2);
        u = dw4Var3;
        v = new dw4[]{dw4Var, dw4Var2, dw4Var3};
    }

    public static dw4 valueOf(String str) {
        return (dw4) Enum.valueOf(dw4.class, str);
    }

    public static dw4[] values() {
        return (dw4[]) v.clone();
    }
}
