package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class fs4 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ fs4[] $VALUES;
    public static final fs4 DISABLED;
    public static final fs4 INFORMATIONAL;

    static {
        fs4 fs4Var = new fs4("DISABLED", 0);
        DISABLED = fs4Var;
        fs4 fs4Var2 = new fs4("INFORMATIONAL", 1);
        INFORMATIONAL = fs4Var2;
        fs4[] fs4VarArr = {fs4Var, fs4Var2};
        $VALUES = fs4VarArr;
        $ENTRIES = new ws4(fs4VarArr);
    }

    public static fs4 valueOf(String str) {
        return (fs4) Enum.valueOf(fs4.class, str);
    }

    public static fs4[] values() {
        return (fs4[]) $VALUES.clone();
    }
}
