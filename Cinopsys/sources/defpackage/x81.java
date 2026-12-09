package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class x81 {
    public static final x81 q;
    public static final x81 t;
    public static final x81 u;
    public static final /* synthetic */ x81[] v;

    static {
        x81 x81Var = new x81("STRIP", 0);
        q = x81Var;
        x81 x81Var2 = new x81("SHELF", 1);
        t = x81Var2;
        x81 x81Var3 = new x81("RAIL", 2);
        u = x81Var3;
        v = new x81[]{x81Var, x81Var2, x81Var3};
    }

    public static x81 valueOf(String str) {
        return (x81) Enum.valueOf(x81.class, str);
    }

    public static x81[] values() {
        return (x81[]) v.clone();
    }
}
