package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class oo5 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ oo5[] $VALUES;
    public static final oo5 BLACK;
    public static final oo5 BOLD;
    public static final mo5 Companion;
    public static final oo5 EXTRA_BOLD;
    public static final oo5 EXTRA_LIGHT;
    public static final oo5 LIGHT;
    public static final oo5 MEDIUM;
    public static final oo5 REGULAR;
    public static final oo5 SEMI_BOLD;
    public static final oo5 THIN;

    static {
        oo5 oo5Var = new oo5("EXTRA_LIGHT", 0);
        EXTRA_LIGHT = oo5Var;
        oo5 oo5Var2 = new oo5("THIN", 1);
        THIN = oo5Var2;
        oo5 oo5Var3 = new oo5("LIGHT", 2);
        LIGHT = oo5Var3;
        oo5 oo5Var4 = new oo5("REGULAR", 3);
        REGULAR = oo5Var4;
        oo5 oo5Var5 = new oo5("MEDIUM", 4);
        MEDIUM = oo5Var5;
        oo5 oo5Var6 = new oo5("SEMI_BOLD", 5);
        SEMI_BOLD = oo5Var6;
        oo5 oo5Var7 = new oo5("BOLD", 6);
        BOLD = oo5Var7;
        oo5 oo5Var8 = new oo5("EXTRA_BOLD", 7);
        EXTRA_BOLD = oo5Var8;
        oo5 oo5Var9 = new oo5("BLACK", 8);
        BLACK = oo5Var9;
        oo5[] oo5VarArr = {oo5Var, oo5Var2, oo5Var3, oo5Var4, oo5Var5, oo5Var6, oo5Var7, oo5Var8, oo5Var9};
        $VALUES = oo5VarArr;
        $ENTRIES = new ws4(oo5VarArr);
        Companion = new mo5();
    }

    public static oo5 valueOf(String str) {
        return (oo5) Enum.valueOf(oo5.class, str);
    }

    public static oo5[] values() {
        return (oo5[]) $VALUES.clone();
    }
}
