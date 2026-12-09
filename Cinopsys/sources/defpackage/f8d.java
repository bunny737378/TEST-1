package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f8d {
    public static final z3g a = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
    public static final float b = 8.0f;

    public static final void a(boolean z, sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(-2101798563);
        byte b2 = 2;
        if ((i & 6) == 0) {
            i2 = (uu5Var.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 256 : 128;
        }
        int i3 = i2;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            zz zzVarB = b00.b(z ? 1.0f : 0.0f, ayc.e0(1.0f, 1500.0f, null, 4), "reorderLift", null, uu5Var, 3072, 20);
            zz zzVarB2 = b00.b(z ? 1.0f : 0.0f, ayc.o0(150, 0, null, 6), "reorderTint", null, uu5Var, 3072, 20);
            long j = ((pl8) uu5Var.k(sl8.a)).a.r;
            boolean zG = uu5Var.g(zzVarB);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (zG || objT == obj) {
                objT = new cb(zzVarB, (byte) 18);
                uu5Var.t0(objT);
            }
            sr9 sr9VarZ = ick.Z(sr9Var, (gt5) objT);
            boolean zG2 = uu5Var.g(zzVarB2) | uu5Var.f(j);
            Object objT2 = uu5Var.T();
            if (zG2 || objT2 == obj) {
                objT2 = new e20(j, zzVarB2, b2);
                uu5Var.t0(objT2);
            }
            gjg.a(bv3.r(sr9VarZ, (gt5) objT2), a, 0L, 0L, 0.0f, 0.0f, null, cz2Var, uu5Var, ((i3 << 15) & 29360128) | 432, 120);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new vj2(z, sr9Var, cz2Var, i, (byte) 1);
        }
    }

    public static final et5 b(uu5 uu5Var) {
        l76 l76Var = (l76) uu5Var.k(x13.h);
        boolean zG = uu5Var.g(l76Var);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = new ja1(l76Var, (byte) 1);
            uu5Var.t0(objT);
        }
        return (et5) objT;
    }

    public static final sr9 c(l8d l8dVar, uu5 uu5Var, int i) {
        l8dVar.getClass();
        boolean z = (i & 1) == 0;
        l76 l76Var = (l76) uu5Var.k(x13.h);
        boolean zI = uu5Var.i(l76Var);
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (zI || objT == obj) {
            objT = new njc(l76Var, (byte) 10);
            uu5Var.t0(objT);
        }
        gt5 gt5Var = (gt5) objT;
        boolean zI2 = uu5Var.i(l76Var);
        Object objT2 = uu5Var.T();
        if (zI2 || objT2 == obj) {
            objT2 = new ja1(l76Var, (byte) 2);
            uu5Var.t0(objT2);
        }
        et5 et5Var = (et5) objT2;
        pr9 pr9Var = pr9.q;
        if (z) {
            gt5Var.getClass();
            et5Var.getClass();
            return v7h.O(pr9Var, new k8d(l8dVar, g.F, gt5Var, et5Var));
        }
        g gVar = g.G;
        gt5Var.getClass();
        et5Var.getClass();
        return v7h.O(pr9Var, new k8d(l8dVar, gVar, gt5Var, et5Var));
    }
}
