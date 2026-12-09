package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class gs4 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ gs4[] $VALUES;
    public static final es4 Companion;
    public static final gs4 DISABLED;
    public static final gs4 INFORMATIONAL;

    static {
        gs4 gs4Var = new gs4("DISABLED", 0);
        DISABLED = gs4Var;
        gs4 gs4Var2 = new gs4("INFORMATIONAL", 1);
        INFORMATIONAL = gs4Var2;
        gs4[] gs4VarArr = {gs4Var, gs4Var2};
        $VALUES = gs4VarArr;
        $ENTRIES = new ws4(gs4VarArr);
        Companion = new es4();
    }

    public static gs4 valueOf(String str) {
        return (gs4) Enum.valueOf(gs4.class, str);
    }

    public static gs4[] values() {
        return (gs4[]) $VALUES.clone();
    }
}
