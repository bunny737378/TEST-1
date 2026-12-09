package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class r66 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ r66[] $VALUES;
    public static final r66 BACKEND;
    public static final r66 CACHE;

    static {
        r66 r66Var = new r66("BACKEND", 0);
        BACKEND = r66Var;
        r66 r66Var2 = new r66("CACHE", 1);
        CACHE = r66Var2;
        r66[] r66VarArr = {r66Var, r66Var2};
        $VALUES = r66VarArr;
        $ENTRIES = new ws4(r66VarArr);
    }

    public static r66 valueOf(String str) {
        return (r66) Enum.valueOf(r66.class, str);
    }

    public static r66[] values() {
        return (r66[]) $VALUES.clone();
    }
}
