package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class nz1 {
    public static final nz1 q;
    public static final nz1 t;
    public static final nz1 u;
    public static final /* synthetic */ nz1[] v;
    public static final /* synthetic */ ws4 w;

    static {
        nz1 nz1Var = new nz1("LIGHT", 0);
        q = nz1Var;
        nz1 nz1Var2 = new nz1("DARK", 1);
        t = nz1Var2;
        nz1 nz1Var3 = new nz1("AMOLED", 2);
        u = nz1Var3;
        nz1[] nz1VarArr = {nz1Var, nz1Var2, nz1Var3};
        v = nz1VarArr;
        w = new ws4(nz1VarArr);
    }

    public static nz1 valueOf(String str) {
        return (nz1) Enum.valueOf(nz1.class, str);
    }

    public static nz1[] values() {
        return (nz1[]) v.clone();
    }
}
