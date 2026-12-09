package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class lc5 {
    public static final s1b a = leg.L(2, 8.0f);

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    public static ll1 a(boolean z, boolean z2, long j, long j2, uu5 uu5Var, int i) {
        if ((i & 4) != 0) {
            j = dn2.e(24, uu5Var);
        }
        if ((i & 16) != 0) {
            j2 = wl2.c(0.12f, dn2.e(17, uu5Var));
        }
        if (z) {
            if (z2) {
                j = 0;
            }
        } else if (z2) {
            j = 0;
        } else {
            j = j2;
        }
        return h8e.c(z2 ? 0.0f : 1.0f, j);
    }

    public static n6e b(long j, long j2, long j3, long j4, long j5, long j6, uu5 uu5Var, int i) {
        long j7;
        long j8;
        long jE = (i & 1) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u) : j;
        long jE2 = (i & 2) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u) : j2;
        ned nedVar = in2.u;
        long jE3 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
        long jE4 = (i & 8) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar) : j3;
        long jE5 = (i & 16) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar) : j4;
        long jE6 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
        long jE7 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
        long jE8 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
        long jE9 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
        long jE10 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
        n6e n6eVarC = c(((pl8) uu5Var.k(sl8.a)).a);
        if (jE == 16) {
            jE = n6eVarC.a;
        }
        long j9 = jE;
        if (jE2 == 16) {
            jE2 = n6eVarC.b;
        }
        long j10 = jE2;
        if (jE3 != 16) {
            j8 = jE3;
            j7 = j8;
        } else {
            long j11 = n6eVarC.c;
            j7 = n6eVarC.d;
            j8 = j11;
        }
        if (jE4 == 16) {
            jE4 = n6eVarC.e;
        }
        long j12 = jE4;
        if (jE5 == 16) {
            jE5 = n6eVarC.f;
        }
        long j13 = jE5;
        if (jE6 == 16) {
            jE6 = n6eVarC.g;
        }
        long j14 = jE6;
        if (jE7 == 16) {
            jE7 = n6eVarC.h;
        }
        return new n6e(j9, j10, j8, j7, j12, j13, j14, jE7, j5 != 16 ? j5 : n6eVarC.i, jE8 != 16 ? jE8 : n6eVarC.j, j6 != 16 ? j6 : n6eVarC.k, jE9 != 16 ? jE9 : n6eVarC.l, jE10 != 16 ? jE10 : n6eVarC.m);
    }

    public static n6e c(cn2 cn2Var) {
        n6e n6eVar = cn2Var.d0;
        if (n6eVar != null) {
            return n6eVar;
        }
        n6e n6eVar2 = new n6e(0L, dn2.d(cn2Var, 18), dn2.d(cn2Var, 25), dn2.d(cn2Var, 18), 0L, wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), dn2.d(cn2Var, 31), wl2.c(0.12f, dn2.d(cn2Var, 17)), dn2.d(cn2Var, 14), dn2.d(cn2Var, 14), dn2.d(cn2Var, 14));
        cn2Var.d0 = n6eVar2;
        return n6eVar2;
    }
}
