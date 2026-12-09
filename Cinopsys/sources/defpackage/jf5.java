package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class jf5 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ jf5[] $VALUES;
    public static final if5 Companion;
    public static final jf5 FILL;
    public static final jf5 FIT;

    static {
        jf5 jf5Var = new jf5("FIT", 0);
        FIT = jf5Var;
        jf5 jf5Var2 = new jf5("FILL", 1);
        FILL = jf5Var2;
        jf5[] jf5VarArr = {jf5Var, jf5Var2};
        $VALUES = jf5VarArr;
        $ENTRIES = new ws4(jf5VarArr);
        Companion = new if5();
    }

    public static jf5 valueOf(String str) {
        return (jf5) Enum.valueOf(jf5.class, str);
    }

    public static jf5[] values() {
        return (jf5[]) $VALUES.clone();
    }
}
