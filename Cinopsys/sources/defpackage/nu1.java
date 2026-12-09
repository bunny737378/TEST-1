package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class nu1 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ nu1[] $VALUES;
    public static final nu1 CACHED_OR_FETCHED;
    public static final nu1 CACHE_ONLY;
    public static final lu1 Companion;
    public static final nu1 FETCH_CURRENT;
    public static final nu1 NOT_STALE_CACHED_OR_CURRENT;

    static {
        nu1 nu1Var = new nu1("CACHE_ONLY", 0);
        CACHE_ONLY = nu1Var;
        nu1 nu1Var2 = new nu1("FETCH_CURRENT", 1);
        FETCH_CURRENT = nu1Var2;
        nu1 nu1Var3 = new nu1("NOT_STALE_CACHED_OR_CURRENT", 2);
        NOT_STALE_CACHED_OR_CURRENT = nu1Var3;
        nu1 nu1Var4 = new nu1("CACHED_OR_FETCHED", 3);
        CACHED_OR_FETCHED = nu1Var4;
        nu1[] nu1VarArr = {nu1Var, nu1Var2, nu1Var3, nu1Var4};
        $VALUES = nu1VarArr;
        $ENTRIES = new ws4(nu1VarArr);
        Companion = new lu1();
    }

    public static nu1 valueOf(String str) {
        return (nu1) Enum.valueOf(nu1.class, str);
    }

    public static nu1[] values() {
        return (nu1[]) $VALUES.clone();
    }
}
