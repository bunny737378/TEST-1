package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p7h {
    public static final zk4 a = new zk4(new neg((byte) 21), (byte) 1);
    public static final sh3 b = new sh3(0.455f, 0.03f, 0.515f, 0.955f);

    public static final zk4 a() {
        return a;
    }

    public static final o7h b(uu5 uu5Var) {
        f56 f56Var = (f56) uu5Var.k(x13.d);
        boolean zG = uu5Var.g(f56Var);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = new o7h(f56Var);
            uu5Var.t0(objT);
        }
        return (o7h) objT;
    }
}
