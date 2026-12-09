package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class k64 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ k64[] $VALUES;
    public static final k64 NOT_CHECKED;
    public static final k64 NOT_FOUND;
    public static final k64 STALE;
    public static final k64 VALID;

    static {
        k64 k64Var = new k64("NOT_CHECKED", 0);
        NOT_CHECKED = k64Var;
        k64 k64Var2 = new k64("NOT_FOUND", 1);
        NOT_FOUND = k64Var2;
        k64 k64Var3 = new k64("STALE", 2);
        STALE = k64Var3;
        k64 k64Var4 = new k64("VALID", 3);
        VALID = k64Var4;
        k64[] k64VarArr = {k64Var, k64Var2, k64Var3, k64Var4};
        $VALUES = k64VarArr;
        $ENTRIES = new ws4(k64VarArr);
    }

    public static k64 valueOf(String str) {
        return (k64) Enum.valueOf(k64.class, str);
    }

    public static k64[] values() {
        return (k64[]) $VALUES.clone();
    }
}
