package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ou1 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ ou1[] $VALUES;
    public static final ou1 CACHED_OR_FETCHED;
    public static final ou1 CACHE_ONLY;
    public static final mu1 Companion;
    public static final ou1 FETCH_CURRENT;
    public static final ou1 NOT_STALE_CACHED_OR_CURRENT;

    static {
        ou1 ou1Var = new ou1("CACHE_ONLY", 0);
        CACHE_ONLY = ou1Var;
        ou1 ou1Var2 = new ou1("FETCH_CURRENT", 1);
        FETCH_CURRENT = ou1Var2;
        ou1 ou1Var3 = new ou1("NOT_STALE_CACHED_OR_CURRENT", 2);
        NOT_STALE_CACHED_OR_CURRENT = ou1Var3;
        ou1 ou1Var4 = new ou1("CACHED_OR_FETCHED", 3);
        CACHED_OR_FETCHED = ou1Var4;
        ou1[] ou1VarArr = {ou1Var, ou1Var2, ou1Var3, ou1Var4};
        $VALUES = ou1VarArr;
        $ENTRIES = new ws4(ou1VarArr);
        Companion = new mu1();
    }

    public static ou1 valueOf(String str) {
        return (ou1) Enum.valueOf(ou1.class, str);
    }

    public static ou1[] values() {
        return (ou1[]) $VALUES.clone();
    }
}
