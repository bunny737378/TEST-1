package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class et9 {
    public static final sh3 a = new sh3(0.23f, 1.0f, 0.32f, 1.0f);

    public static final sr9 a(qk7 qk7Var, boolean z) {
        qk7Var.getClass();
        return new sl7(ayc.o0(200, 0, null, 6), z ? ayc.e0(1.0f, 400.0f, null, 4) : null, ayc.o0(150, 0, null, 6));
    }

    public static final sr9 b(rl7 rl7Var, boolean z) {
        rl7Var.getClass();
        return rl7Var.a(pr9.q, ayc.o0(200, 0, null, 6), z ? ayc.e0(1.0f, 400.0f, null, 4) : null, ayc.o0(150, 0, null, 6));
    }

    public static final c30 c(int i, int i2, long j, boolean z, uu5 uu5Var, int i3, int i4) {
        if ((i4 & 4) != 0) {
            j = 0;
        }
        long j2 = j;
        boolean z2 = true;
        boolean z3 = (i4 & 8) != 0 ? true : z;
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (objT == obj) {
            objT = bf3.a(0.0f);
            uu5Var.t0(objT);
        }
        yz yzVar = (yz) objT;
        Boolean boolValueOf = Boolean.valueOf(z3);
        boolean zH = uu5Var.h(z3);
        if ((((i3 & 896) ^ 384) <= 256 || !uu5Var.f(j2)) && (i3 & 384) != 256) {
            z2 = false;
        }
        boolean zI = zH | z2 | uu5Var.i(yzVar);
        Object objT2 = uu5Var.T();
        if (zI || objT2 == obj) {
            Object dt9Var = new dt9(z3, j2, yzVar, i, i2, null);
            uu5Var.t0(dt9Var);
            objT2 = dt9Var;
        }
        jn4.h((ut5) objT2, uu5Var, boolValueOf);
        return yzVar.d;
    }
}
