package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class l64 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ l64[] $VALUES;
    public static final l64 DISABLED;
    public static final l64 ENABLED;
    public static final l64 UNDETERMINED;

    static {
        l64 l64Var = new l64("UNDETERMINED", 0);
        UNDETERMINED = l64Var;
        l64 l64Var2 = new l64("ENABLED", 1);
        ENABLED = l64Var2;
        l64 l64Var3 = new l64("DISABLED", 2);
        DISABLED = l64Var3;
        l64[] l64VarArr = {l64Var, l64Var2, l64Var3};
        $VALUES = l64VarArr;
        $ENTRIES = new ws4(l64VarArr);
    }

    public static l64 valueOf(String str) {
        return (l64) Enum.valueOf(l64.class, str);
    }

    public static l64[] values() {
        return (l64[]) $VALUES.clone();
    }
}
