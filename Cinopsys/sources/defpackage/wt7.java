package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class wt7 {
    public static final wt7 q;
    public static final wt7 t;
    public static final /* synthetic */ wt7[] u;
    public static final /* synthetic */ ws4 v;

    /* JADX INFO: Fake field, exist only in values array */
    wt7 EF0;

    static {
        wt7 wt7Var = new wt7("TITLE", 0);
        wt7 wt7Var2 = new wt7("LIKED_AT", 1);
        q = wt7Var2;
        wt7 wt7Var3 = new wt7("UPDATED_AT", 2);
        t = wt7Var3;
        wt7[] wt7VarArr = {wt7Var, wt7Var2, wt7Var3, new wt7("ITEM_COUNT", 3)};
        u = wt7VarArr;
        v = new ws4(wt7VarArr);
    }

    public static wt7 valueOf(String str) {
        return (wt7) Enum.valueOf(wt7.class, str);
    }

    public static wt7[] values() {
        return (wt7[]) u.clone();
    }
}
