package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class as9 {
    public static final jy1 q;
    public static final /* synthetic */ as9[] t;
    public static final /* synthetic */ ws4 u;

    /* JADX INFO: Fake field, exist only in values array */
    as9 EF5;

    static {
        as9[] as9VarArr = {new as9("JANUARY", 0), new as9("FEBRUARY", 1), new as9("MARCH", 2), new as9("APRIL", 3), new as9("MAY", 4), new as9("JUNE", 5), new as9("JULY", 6), new as9("AUGUST", 7), new as9("SEPTEMBER", 8), new as9("OCTOBER", 9), new as9("NOVEMBER", 10), new as9("DECEMBER", 11)};
        t = as9VarArr;
        u = new ws4(as9VarArr);
        q = new jy1((byte) 19);
    }

    public static as9 valueOf(String str) {
        return (as9) Enum.valueOf(as9.class, str);
    }

    public static as9[] values() {
        return (as9[]) t.clone();
    }
}
