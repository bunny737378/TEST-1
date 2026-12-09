package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class dx2 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ dx2[] $VALUES;
    private static final zj7 $cachedSerializer$delegate;
    public static final cx2 Companion;
    public static final dx2 EQUALS;
    public static final dx2 GREATER_THAN;
    public static final dx2 GREATER_THAN_OR_EQUAL;
    public static final dx2 LESS_THAN;
    public static final dx2 LESS_THAN_OR_EQUAL;

    static {
        dx2 dx2Var = new dx2("GREATER_THAN_OR_EQUAL", 0);
        GREATER_THAN_OR_EQUAL = dx2Var;
        dx2 dx2Var2 = new dx2("GREATER_THAN", 1);
        GREATER_THAN = dx2Var2;
        dx2 dx2Var3 = new dx2("LESS_THAN_OR_EQUAL", 2);
        LESS_THAN_OR_EQUAL = dx2Var3;
        dx2 dx2Var4 = new dx2("LESS_THAN", 3);
        LESS_THAN = dx2Var4;
        dx2 dx2Var5 = new dx2("EQUALS", 4);
        EQUALS = dx2Var5;
        dx2[] dx2VarArr = {dx2Var, dx2Var2, dx2Var3, dx2Var4, dx2Var5};
        $VALUES = dx2VarArr;
        $ENTRIES = new ws4(dx2VarArr);
        Companion = new cx2();
        $cachedSerializer$delegate = e77.H(ip7.t, new fd2((byte) 15));
    }

    public static dx2 valueOf(String str) {
        return (dx2) Enum.valueOf(dx2.class, str);
    }

    public static dx2[] values() {
        return (dx2[]) $VALUES.clone();
    }
}
