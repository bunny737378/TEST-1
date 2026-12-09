package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class ow5 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ ow5[] $VALUES;
    public static final ow5 SHOULD_NOT_TRY_FALLBACK;
    public static final ow5 SHOULD_RETRY;

    static {
        ow5 ow5Var = new ow5("SHOULD_RETRY", 0);
        SHOULD_RETRY = ow5Var;
        ow5 ow5Var2 = new ow5("SHOULD_NOT_TRY_FALLBACK", 1);
        SHOULD_NOT_TRY_FALLBACK = ow5Var2;
        ow5[] ow5VarArr = {ow5Var, ow5Var2};
        $VALUES = ow5VarArr;
        $ENTRIES = new ws4(ow5VarArr);
    }

    public static ow5 valueOf(String str) {
        return (ow5) Enum.valueOf(ow5.class, str);
    }

    public static ow5[] values() {
        return (ow5[]) $VALUES.clone();
    }
}
