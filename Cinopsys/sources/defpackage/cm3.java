package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class cm3 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ cm3[] $VALUES;
    public static final bm3 Companion;
    private static final cm3 DEFAULT;
    public static final cm3 LOAD_SHEDDER;
    public static final cm3 MAIN;
    public static final cm3 OFFLINE_ENTITLEMENTS;

    static {
        cm3 cm3Var = new cm3("MAIN", 0);
        MAIN = cm3Var;
        cm3 cm3Var2 = new cm3("LOAD_SHEDDER", 1);
        LOAD_SHEDDER = cm3Var2;
        cm3 cm3Var3 = new cm3("OFFLINE_ENTITLEMENTS", 2);
        OFFLINE_ENTITLEMENTS = cm3Var3;
        cm3[] cm3VarArr = {cm3Var, cm3Var2, cm3Var3};
        $VALUES = cm3VarArr;
        $ENTRIES = new ws4(cm3VarArr);
        Companion = new bm3();
        DEFAULT = cm3Var;
    }

    public static cm3 valueOf(String str) {
        return (cm3) Enum.valueOf(cm3.class, str);
    }

    public static cm3[] values() {
        return (cm3[]) $VALUES.clone();
    }
}
