package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class ok4 {
    public static final ok4 q;
    public static final /* synthetic */ ok4[] t;

    /* JADX INFO: Fake field, exist only in values array */
    ok4 EF0;

    static {
        ok4 ok4Var = new ok4("CALENDAR", 0);
        ok4 ok4Var2 = new ok4("PROGRESS", 1);
        q = ok4Var2;
        t = new ok4[]{ok4Var, ok4Var2};
    }

    public static ok4 valueOf(String str) {
        return (ok4) Enum.valueOf(ok4.class, str);
    }

    public static ok4[] values() {
        return (ok4[]) t.clone();
    }
}
