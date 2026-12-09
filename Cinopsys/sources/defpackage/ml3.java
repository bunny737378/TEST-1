package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class ml3 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ ml3[] $VALUES;
    private static final zj7 $cachedSerializer$delegate;
    public static final ll3 Companion;
    public static final ml3 IMPRESSION;
    public static final ml3 SURVEY_OPTION_CHOSEN;

    static {
        ml3 ml3Var = new ml3("IMPRESSION", 0);
        IMPRESSION = ml3Var;
        ml3 ml3Var2 = new ml3("SURVEY_OPTION_CHOSEN", 1);
        SURVEY_OPTION_CHOSEN = ml3Var2;
        ml3[] ml3VarArr = {ml3Var, ml3Var2};
        $VALUES = ml3VarArr;
        $ENTRIES = new ws4(ml3VarArr);
        Companion = new ll3();
        $cachedSerializer$delegate = e77.H(ip7.t, new k23((byte) 16));
    }

    public static ml3 valueOf(String str) {
        return (ml3) Enum.valueOf(ml3.class, str);
    }

    public static ml3[] values() {
        return (ml3[]) $VALUES.clone();
    }
}
