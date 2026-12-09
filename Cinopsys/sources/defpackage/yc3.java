package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class yc3 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ yc3[] $VALUES;
    private static final zj7 $cachedSerializer$delegate;
    public static final xc3 Companion;
    public static final yc3 DAYS;
    public static final yc3 HOURS;
    public static final yc3 MINUTES;

    static {
        yc3 yc3Var = new yc3("DAYS", 0);
        DAYS = yc3Var;
        yc3 yc3Var2 = new yc3("HOURS", 1);
        HOURS = yc3Var2;
        yc3 yc3Var3 = new yc3("MINUTES", 2);
        MINUTES = yc3Var3;
        yc3[] yc3VarArr = {yc3Var, yc3Var2, yc3Var3};
        $VALUES = yc3VarArr;
        $ENTRIES = new ws4(yc3VarArr);
        Companion = new xc3();
        $cachedSerializer$delegate = e77.H(ip7.t, new k23((byte) 10));
    }

    public static yc3 valueOf(String str) {
        return (yc3) Enum.valueOf(yc3.class, str);
    }

    public static yc3[] values() {
        return (yc3[]) $VALUES.clone();
    }
}
