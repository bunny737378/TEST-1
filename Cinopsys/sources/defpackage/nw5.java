package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class nw5 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ nw5[] $VALUES;
    public static final nw5 SHOULD_FALLBACK_TO_CACHED_OFFERINGS;
    public static final nw5 SHOULD_NOT_FALLBACK;

    static {
        nw5 nw5Var = new nw5("SHOULD_FALLBACK_TO_CACHED_OFFERINGS", 0);
        SHOULD_FALLBACK_TO_CACHED_OFFERINGS = nw5Var;
        nw5 nw5Var2 = new nw5("SHOULD_NOT_FALLBACK", 1);
        SHOULD_NOT_FALLBACK = nw5Var2;
        nw5[] nw5VarArr = {nw5Var, nw5Var2};
        $VALUES = nw5VarArr;
        $ENTRIES = new ws4(nw5VarArr);
    }

    public static nw5 valueOf(String str) {
        return (nw5) Enum.valueOf(nw5.class, str);
    }

    public static nw5[] values() {
        return (nw5[]) $VALUES.clone();
    }
}
