package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class fc5 {
    public static final fc5 q;
    public static final fc5 t;
    public static final /* synthetic */ fc5[] u;
    public static final /* synthetic */ ws4 v;

    static {
        fc5 fc5Var = new fc5("ALL", 0);
        q = fc5Var;
        fc5 fc5Var2 = new fc5("MOVIES", 1);
        fc5 fc5Var3 = new fc5("SHOWS", 2);
        fc5 fc5Var4 = new fc5("WATCHED", 3);
        t = fc5Var4;
        fc5[] fc5VarArr = {fc5Var, fc5Var2, fc5Var3, fc5Var4};
        u = fc5VarArr;
        v = new ws4(fc5VarArr);
    }

    public static fc5 valueOf(String str) {
        return (fc5) Enum.valueOf(fc5.class, str);
    }

    public static fc5[] values() {
        return (fc5[]) u.clone();
    }
}
