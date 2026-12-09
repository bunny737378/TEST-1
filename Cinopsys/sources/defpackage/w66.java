package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class w66 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ w66[] $VALUES;
    public static final w66 MAIN_SOURCE_TIMED_OUT;
    public static final w66 OTHER_RESULT;
    public static final w66 SUCCESS_ON_MAIN_BACKEND;

    static {
        w66 w66Var = new w66("SUCCESS_ON_MAIN_BACKEND", 0);
        SUCCESS_ON_MAIN_BACKEND = w66Var;
        w66 w66Var2 = new w66("MAIN_SOURCE_TIMED_OUT", 1);
        MAIN_SOURCE_TIMED_OUT = w66Var2;
        w66 w66Var3 = new w66("OTHER_RESULT", 2);
        OTHER_RESULT = w66Var3;
        w66[] w66VarArr = {w66Var, w66Var2, w66Var3};
        $VALUES = w66VarArr;
        $ENTRIES = new ws4(w66VarArr);
    }

    public static w66 valueOf(String str) {
        return (w66) Enum.valueOf(w66.class, str);
    }

    public static w66[] values() {
        return (w66[]) $VALUES.clone();
    }
}
