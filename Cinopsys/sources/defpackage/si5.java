package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class si5 {
    public static final si5 q;
    public static final /* synthetic */ si5[] t;

    /* JADX INFO: Fake field, exist only in values array */
    si5 EF0;

    static {
        si5 si5Var = new si5("Visible", 0);
        si5 si5Var2 = new si5("Clip", 1);
        q = si5Var2;
        t = new si5[]{si5Var, si5Var2, new si5("ExpandIndicator", 2), new si5("ExpandOrCollapseIndicator", 3)};
    }

    public static si5 valueOf(String str) {
        return (si5) Enum.valueOf(si5.class, str);
    }

    public static si5[] values() {
        return (si5[]) t.clone();
    }
}
