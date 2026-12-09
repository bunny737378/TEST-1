package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class tn1 {
    public static final y3a a = b(true);
    public static final y3a b = b(false);
    public static final sn1 c = sn1.b;

    public static final void a(final int i, uu5 uu5Var, final sr9 sr9Var) {
        int i2;
        uu5Var.k0(-211209833);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            int iHashCode = Long.hashCode(uu5Var.U);
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var);
            scb scbVarM = uu5Var.m();
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, c);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: qn1
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    tn1.a(nal.K(i | 1), (uu5) obj, sr9Var);
                    return woi.a;
                }
            };
        }
    }

    public static final y3a b(boolean z) {
        y3a y3aVar = new y3a(9);
        rg1 rg1Var = xe8.u;
        y3aVar.m(rg1Var, new wn1(rg1Var, z));
        rg1 rg1Var2 = xe8.v;
        y3aVar.m(rg1Var2, new wn1(rg1Var2, z));
        rg1 rg1Var3 = xe8.w;
        y3aVar.m(rg1Var3, new wn1(rg1Var3, z));
        rg1 rg1Var4 = xe8.x;
        y3aVar.m(rg1Var4, new wn1(rg1Var4, z));
        rg1 rg1Var5 = xe8.y;
        y3aVar.m(rg1Var5, new wn1(rg1Var5, z));
        rg1 rg1Var6 = xe8.z;
        y3aVar.m(rg1Var6, new wn1(rg1Var6, z));
        rg1 rg1Var7 = xe8.A;
        y3aVar.m(rg1Var7, new wn1(rg1Var7, z));
        rg1 rg1Var8 = xe8.B;
        y3aVar.m(rg1Var8, new wn1(rg1Var8, z));
        rg1 rg1Var9 = xe8.C;
        y3aVar.m(rg1Var9, new wn1(rg1Var9, z));
        return y3aVar;
    }

    public static final wa9 c(um umVar, boolean z) {
        wa9 wa9Var = (wa9) (z ? a : b).g(umVar);
        return wa9Var == null ? new wn1(umVar, z) : wa9Var;
    }

    public static final void d(kib kibVar, lib libVar, sa9 sa9Var, eh7 eh7Var, int i, int i2, um umVar) {
        rg1 rg1Var;
        Object objO = sa9Var.O();
        on1 on1Var = objO instanceof on1 ? (on1) objO : null;
        kib.k(kibVar, libVar, ((on1Var == null || (rg1Var = on1Var.G) == null) ? umVar : rg1Var).a((((long) libVar.q) << 32) | (((long) libVar.t) & 4294967295L), (((long) i) << 32) | (((long) i2) & 4294967295L), eh7Var));
    }
}
