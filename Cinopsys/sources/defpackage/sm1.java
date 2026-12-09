package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class sm1 {
    public static final sm1 q;
    public static final sm1 t;
    public static final sm1 u;
    public static final sm1 v;
    public static final /* synthetic */ sm1[] w;
    public static final /* synthetic */ ws4 x;

    static {
        sm1 sm1Var = new sm1("DISCOVER", 0);
        q = sm1Var;
        sm1 sm1Var2 = new sm1("PROGRESS", 1);
        t = sm1Var2;
        sm1 sm1Var3 = new sm1("SEARCH", 2);
        u = sm1Var3;
        sm1 sm1Var4 = new sm1("PROFILE", 3);
        v = sm1Var4;
        sm1[] sm1VarArr = {sm1Var, sm1Var2, sm1Var3, sm1Var4};
        w = sm1VarArr;
        x = new ws4(sm1VarArr);
    }

    public static sm1 valueOf(String str) {
        return (sm1) Enum.valueOf(sm1.class, str);
    }

    public static sm1[] values() {
        return (sm1[]) w.clone();
    }
}
