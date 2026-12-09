package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class w81 {
    public static final w81 A;
    public static final w81 B;
    public static final /* synthetic */ w81[] C;
    public static final ae0 q;
    public static final w81 t;
    public static final w81 u;
    public static final w81 v;
    public static final w81 w;
    public static final w81 x;
    public static final w81 y;
    public static final w81 z;

    static {
        w81 w81Var = new w81("BRONZE", 0);
        t = w81Var;
        w81 w81Var2 = new w81("SILVER", 1);
        u = w81Var2;
        w81 w81Var3 = new w81("GOLD", 2);
        v = w81Var3;
        w81 w81Var4 = new w81("PLATINUM", 3);
        w = w81Var4;
        w81 w81Var5 = new w81("SAPPHIRE", 4);
        x = w81Var5;
        w81 w81Var6 = new w81("RUBY", 5);
        y = w81Var6;
        w81 w81Var7 = new w81("EMERALD", 6);
        z = w81Var7;
        w81 w81Var8 = new w81("DIAMOND", 7);
        A = w81Var8;
        w81 w81Var9 = new w81("GRAPHITE", 8);
        B = w81Var9;
        C = new w81[]{w81Var, w81Var2, w81Var3, w81Var4, w81Var5, w81Var6, w81Var7, w81Var8, w81Var9};
        q = new ae0((byte) 4);
    }

    public static w81 valueOf(String str) {
        return (w81) Enum.valueOf(w81.class, str);
    }

    public static w81[] values() {
        return (w81[]) C.clone();
    }
}
