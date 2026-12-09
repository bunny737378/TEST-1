package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class s46 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ s46[] $VALUES;
    public static final s46 CHARGE_FULL_PRICE;
    public static final s46 CHARGE_PRORATED_PRICE;
    public static final s46 DEFERRED;
    public static final s46 WITHOUT_PRORATION;
    public static final s46 WITH_TIME_PRORATION;

    static {
        s46 s46Var = new s46("WITHOUT_PRORATION", 0);
        WITHOUT_PRORATION = s46Var;
        s46 s46Var2 = new s46("WITH_TIME_PRORATION", 1);
        WITH_TIME_PRORATION = s46Var2;
        s46 s46Var3 = new s46("CHARGE_FULL_PRICE", 2);
        CHARGE_FULL_PRICE = s46Var3;
        s46 s46Var4 = new s46("CHARGE_PRORATED_PRICE", 3);
        CHARGE_PRORATED_PRICE = s46Var4;
        s46 s46Var5 = new s46("DEFERRED", 4);
        DEFERRED = s46Var5;
        s46[] s46VarArr = {s46Var, s46Var2, s46Var3, s46Var4, s46Var5};
        $VALUES = s46VarArr;
        $ENTRIES = new ws4(s46VarArr);
    }

    public static s46 valueOf(String str) {
        return (s46) Enum.valueOf(s46.class, str);
    }

    public static s46[] values() {
        return (s46[]) $VALUES.clone();
    }
}
