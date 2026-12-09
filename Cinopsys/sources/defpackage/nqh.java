package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class nqh {
    public static final s1b a = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
    public static final float b = 64.0f;

    public static mqh a(long j, uu5 uu5Var, int i) {
        long jE = (i & 2) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u) : 0L;
        ned nedVar = in2.u;
        long jE2 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
        long jE3 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
        long jE4 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
        long jE5 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
        cn2 cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
        mqh mqhVar = cn2Var.e0;
        if (mqhVar == null) {
            mqh mqhVar2 = new mqh(dn2.d(cn2Var, 34), dn2.d(cn2Var, 36), dn2.d(cn2Var, 17), dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18));
            cn2Var.e0 = mqhVar2;
            mqhVar = mqhVar2;
        }
        long j2 = j != 16 ? j : mqhVar.a;
        if (jE == 16) {
            jE = mqhVar.b;
        }
        long j3 = jE;
        if (jE2 == 16) {
            jE2 = mqhVar.c;
        }
        long j4 = jE2;
        if (jE3 == 16) {
            jE3 = mqhVar.d;
        }
        long j5 = jE3;
        if (jE4 == 16) {
            jE4 = mqhVar.e;
        }
        long j6 = jE4;
        if (jE5 == 16) {
            jE5 = mqhVar.f;
        }
        return new mqh(j2, j3, j4, j5, j6, jE5);
    }
}
