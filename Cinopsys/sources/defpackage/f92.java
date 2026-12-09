package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class f92 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ f92[] $VALUES;
    private static final zj7 $cachedSerializer$delegate;
    public static final f92 CONFIGURATION_UNAVAILABLE;
    public static final e92 Companion;
    public static final f92 NO_MATCH;
    public static final f92 PRESENT_UI;
    public static final f92 RETURN_DATA;
    public static final f92 UNKNOWN_CHECKPOINT;

    static {
        f92 f92Var = new f92("PRESENT_UI", 0);
        PRESENT_UI = f92Var;
        f92 f92Var2 = new f92("RETURN_DATA", 1);
        RETURN_DATA = f92Var2;
        f92 f92Var3 = new f92("NO_MATCH", 2);
        NO_MATCH = f92Var3;
        f92 f92Var4 = new f92("CONFIGURATION_UNAVAILABLE", 3);
        CONFIGURATION_UNAVAILABLE = f92Var4;
        f92 f92Var5 = new f92("UNKNOWN_CHECKPOINT", 4);
        UNKNOWN_CHECKPOINT = f92Var5;
        f92[] f92VarArr = {f92Var, f92Var2, f92Var3, f92Var4, f92Var5};
        $VALUES = f92VarArr;
        $ENTRIES = new ws4(f92VarArr);
        Companion = new e92();
        $cachedSerializer$delegate = e77.H(ip7.t, new rq1((byte) 11));
    }

    public static f92 valueOf(String str) {
        return (f92) Enum.valueOf(f92.class, str);
    }

    public static f92[] values() {
        return (f92[]) $VALUES.clone();
    }
}
