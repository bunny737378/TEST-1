package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class se8 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ se8[] $VALUES;
    public static final re8 Companion;
    public static final se8 DEBUG;
    public static final se8 ERROR;
    public static final se8 INFO;
    public static final se8 VERBOSE;
    public static final se8 WARN;

    static {
        se8 se8Var = new se8("VERBOSE", 0);
        VERBOSE = se8Var;
        se8 se8Var2 = new se8("DEBUG", 1);
        DEBUG = se8Var2;
        se8 se8Var3 = new se8("INFO", 2);
        INFO = se8Var3;
        se8 se8Var4 = new se8("WARN", 3);
        WARN = se8Var4;
        se8 se8Var5 = new se8("ERROR", 4);
        ERROR = se8Var5;
        se8[] se8VarArr = {se8Var, se8Var2, se8Var3, se8Var4, se8Var5};
        $VALUES = se8VarArr;
        $ENTRIES = new ws4(se8VarArr);
        Companion = new re8();
    }

    public static se8 valueOf(String str) {
        return (se8) Enum.valueOf(se8.class, str);
    }

    public static se8[] values() {
        return (se8[]) $VALUES.clone();
    }
}
