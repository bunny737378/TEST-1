package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m5 {
    public static final sr9 a;
    public static final sr9 b;

    static {
        byte b2 = 0;
        j5 j5Var = new j5(b2);
        pr9 pr9Var = pr9.q;
        sr9 sr9VarJ = qt.J(pr9Var, j5Var);
        k5 k5Var = new k5(b2);
        byte b3 = 1;
        a = leg.H0(a8e.b(sr9VarJ, true, k5Var), 10.0f, 0.0f, 2);
        b = leg.H0(a8e.b(qt.J(pr9Var, new j5(b3)), true, new k5(b3)), 0.0f, 10.0f, 1);
    }

    public static final sr9 a() {
        return b;
    }
}
