package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class dw6 {
    public static final cw6 Companion;
    public static final zj7 q;
    public static final dw6 t;
    public static final dw6 u;
    public static final /* synthetic */ dw6[] v;
    public static final /* synthetic */ ws4 w;

    static {
        dw6 dw6Var = new dw6("POSTER", 0);
        t = dw6Var;
        dw6 dw6Var2 = new dw6("BACKDROP", 1);
        u = dw6Var2;
        dw6[] dw6VarArr = {dw6Var, dw6Var2};
        v = dw6VarArr;
        w = new ws4(dw6VarArr);
        Companion = new cw6();
        q = e77.H(ip7.t, new rm5((byte) 18));
    }

    public static dw6 valueOf(String str) {
        return (dw6) Enum.valueOf(dw6.class, str);
    }

    public static dw6[] values() {
        return (dw6[]) v.clone();
    }
}
