package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class lsf {
    public static final x3g a = ayc.e0(0.0f, 0.0f, null, 7);

    public static final zz a(long j, b30 b30Var, String str, uu5 uu5Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            b30Var = a;
        }
        b30 b30Var2 = b30Var;
        if ((i2 & 4) != 0) {
            str = "ColorAnimation";
        }
        String str2 = str;
        boolean zG = uu5Var.g(wl2.f(j));
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            zji zjiVar = new zji(ee2.M, new uo1(wl2.f(j), (byte) 1));
            uu5Var.t0(zjiVar);
            objT = zjiVar;
        }
        wl2 wl2Var = new wl2(j);
        int i3 = (i & 14) | ((i << 3) & 896);
        int i4 = i << 6;
        return b00.c(wl2Var, (zji) objT, b30Var2, null, str2, null, uu5Var, i3 | (57344 & i4) | (i4 & 458752), 8);
    }
}
