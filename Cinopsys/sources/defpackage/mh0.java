package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class mh0 {
    public static final s1b a = leg.L(2, 8.0f);

    public static ea2 a(long j, long j2, uu5 uu5Var) {
        ned nedVar = in2.u;
        long jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
        long jE2 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
        long jE3 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
        long jE4 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
        long jE5 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
        long jE6 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
        cn2 cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
        ea2 ea2Var = cn2Var.b0;
        if (ea2Var == null) {
            ea2 ea2Var2 = new ea2(0L, dn2.d(cn2Var, 17), dn2.d(cn2Var, 25), dn2.d(cn2Var, 25), 0L, wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
            cn2Var.b0 = ea2Var2;
            ea2Var = ea2Var2;
        }
        long j3 = j != 16 ? j : ea2Var.a;
        if (jE == 16) {
            jE = ea2Var.b;
        }
        long j4 = jE;
        long j5 = j2 != 16 ? j2 : ea2Var.c;
        if (jE2 == 16) {
            jE2 = ea2Var.d;
        }
        long j6 = jE2;
        if (jE3 == 16) {
            jE3 = ea2Var.e;
        }
        long j7 = jE3;
        if (jE4 == 16) {
            jE4 = ea2Var.f;
        }
        long j8 = jE4;
        if (jE5 == 16) {
            jE5 = ea2Var.g;
        }
        return new ea2(j3, j4, j5, j6, j7, j8, jE5, jE6 != 16 ? jE6 : ea2Var.h);
    }
}
