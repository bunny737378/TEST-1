package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class rk4 {
    public static final rk4 q;
    public static final /* synthetic */ rk4[] t;
    public static final /* synthetic */ ws4 u;

    /* JADX INFO: Fake field, exist only in values array */
    rk4 EF0;

    static {
        rk4 rk4Var = new rk4("TITLE", 0);
        rk4 rk4Var2 = new rk4("DROPPED_DATE", 1);
        q = rk4Var2;
        rk4[] rk4VarArr = {rk4Var, rk4Var2};
        t = rk4VarArr;
        u = new ws4(rk4VarArr);
    }

    public static ws4 a() {
        return u;
    }

    public static rk4 valueOf(String str) {
        return (rk4) Enum.valueOf(rk4.class, str);
    }

    public static rk4[] values() {
        return (rk4[]) t.clone();
    }
}
