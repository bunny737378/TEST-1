package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class v42 {
    public static final ae0 q;
    public static final v42 t;
    public static final v42 u;
    public static final v42 v;
    public static final /* synthetic */ v42[] w;
    public static final /* synthetic */ ws4 x;

    /* JADX INFO: Fake field, exist only in values array */
    v42 EF1;

    static {
        v42 v42Var = new v42("UNASSIGNED", 0);
        v42 v42Var2 = new v42("UPPERCASE_LETTER", 1);
        v42 v42Var3 = new v42("LOWERCASE_LETTER", 2);
        v42 v42Var4 = new v42("TITLECASE_LETTER", 3);
        v42 v42Var5 = new v42("MODIFIER_LETTER", 4);
        v42 v42Var6 = new v42("OTHER_LETTER", 5);
        v42 v42Var7 = new v42("NON_SPACING_MARK", 6);
        t = v42Var7;
        v42 v42Var8 = new v42("ENCLOSING_MARK", 7);
        u = v42Var8;
        v42 v42Var9 = new v42("COMBINING_SPACING_MARK", 8);
        v = v42Var9;
        v42[] v42VarArr = {v42Var, v42Var2, v42Var3, v42Var4, v42Var5, v42Var6, v42Var7, v42Var8, v42Var9, new v42("DECIMAL_DIGIT_NUMBER", 9), new v42("LETTER_NUMBER", 10), new v42("OTHER_NUMBER", 11), new v42("SPACE_SEPARATOR", 12), new v42("LINE_SEPARATOR", 13), new v42("PARAGRAPH_SEPARATOR", 14), new v42("CONTROL", 15), new v42("FORMAT", 16), new v42("PRIVATE_USE", 17), new v42("SURROGATE", 18), new v42("DASH_PUNCTUATION", 19), new v42("START_PUNCTUATION", 20), new v42("END_PUNCTUATION", 21), new v42("CONNECTOR_PUNCTUATION", 22), new v42("OTHER_PUNCTUATION", 23), new v42("MATH_SYMBOL", 24), new v42("CURRENCY_SYMBOL", 25), new v42("MODIFIER_SYMBOL", 26), new v42("OTHER_SYMBOL", 27), new v42("INITIAL_QUOTE_PUNCTUATION", 28), new v42("FINAL_QUOTE_PUNCTUATION", 29)};
        w = v42VarArr;
        x = new ws4(v42VarArr);
        q = new ae0((byte) 11);
    }

    public static v42 valueOf(String str) {
        return (v42) Enum.valueOf(v42.class, str);
    }

    public static v42[] values() {
        return (v42[]) w.clone();
    }
}
