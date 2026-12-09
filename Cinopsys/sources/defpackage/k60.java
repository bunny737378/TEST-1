package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class k60 {
    public static final k60 q;
    public static final k60 t;
    public static final /* synthetic */ k60[] u;
    public static final /* synthetic */ ws4 v;

    static {
        k60 k60Var = new k60("USER_INITIATED", 0);
        q = k60Var;
        k60 k60Var2 = new k60("SYNC", 1);
        t = k60Var2;
        k60[] k60VarArr = {k60Var, k60Var2};
        u = k60VarArr;
        v = new ws4(k60VarArr);
    }

    public static k60 valueOf(String str) {
        return (k60) Enum.valueOf(k60.class, str);
    }

    public static k60[] values() {
        return (k60[]) u.clone();
    }
}
