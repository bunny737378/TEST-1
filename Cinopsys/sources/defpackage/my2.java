package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class my2 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ my2[] $VALUES;
    private static final zj7 $cachedSerializer$delegate;
    public static final ly2 Companion;
    public static final my2 EQUALS;
    public static final my2 NOT_EQUALS;

    static {
        my2 my2Var = new my2("EQUALS", 0);
        EQUALS = my2Var;
        my2 my2Var2 = new my2("NOT_EQUALS", 1);
        NOT_EQUALS = my2Var2;
        my2[] my2VarArr = {my2Var, my2Var2};
        $VALUES = my2VarArr;
        $ENTRIES = new ws4(my2VarArr);
        Companion = new ly2();
        $cachedSerializer$delegate = e77.H(ip7.t, new by2((byte) 3));
    }

    public static my2 valueOf(String str) {
        return (my2) Enum.valueOf(my2.class, str);
    }

    public static my2[] values() {
        return (my2[]) $VALUES.clone();
    }
}
