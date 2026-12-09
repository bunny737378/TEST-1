package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class q66 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ q66[] $VALUES;
    public static final q66 FALLBACK;
    public static final q66 LOAD_SHEDDER;
    public static final q66 MAIN;

    static {
        q66 q66Var = new q66("MAIN", 0);
        MAIN = q66Var;
        q66 q66Var2 = new q66("LOAD_SHEDDER", 1);
        LOAD_SHEDDER = q66Var2;
        q66 q66Var3 = new q66("FALLBACK", 2);
        FALLBACK = q66Var3;
        q66[] q66VarArr = {q66Var, q66Var2, q66Var3};
        $VALUES = q66VarArr;
        $ENTRIES = new ws4(q66VarArr);
    }

    public static q66 valueOf(String str) {
        return (q66) Enum.valueOf(q66.class, str);
    }

    public static q66[] values() {
        return (q66[]) $VALUES.clone();
    }
}
