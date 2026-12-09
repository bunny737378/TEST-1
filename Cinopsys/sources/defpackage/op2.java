package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class op2 {
    public static final zk4 a = new zk4(new wg((byte) 27), (byte) 1);
    public static final zk4 b = new zk4(new wg((byte) 28), (byte) 1);
    public static final zk4 c = new zk4(new wg((byte) 29), (byte) 1);
    public static final zk4 d = new zk4(new np2((byte) 0), (byte) 1);

    public static final String a(int i, uu5 uu5Var, String str) {
        mp2 mp2Var = (mp2) uu5Var.k(a);
        boolean zE = ((((i & 14) ^ 6) > 4 && uu5Var.g(str)) || (i & 6) == 4) | uu5Var.e(mp2Var.ordinal());
        Object objT = uu5Var.T();
        if (zE || objT == a13.a) {
            if (mp2Var == mp2.t) {
                str = hdj.a(str);
            }
            uu5Var.t0(str);
            objT = str;
        }
        return (String) objT;
    }

    public static final b40 b(String str, uu5 uu5Var) {
        String strA = a(0, uu5Var, str);
        boolean zG = uu5Var.g(strA);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = s17.b(strA);
            uu5Var.t0(objT);
        }
        return (b40) objT;
    }

    public static final String c(Long l, String str, uu5 uu5Var) {
        str.getClass();
        uu5Var.i0(-781849304);
        String str2 = (String) ((mzf) uu5Var.k(b)).get(Long.valueOf(l.longValue()));
        uu5Var.r(false);
        return str2 == null ? str : str2;
    }
}
