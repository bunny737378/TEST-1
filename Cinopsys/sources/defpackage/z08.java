package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z08 implements wt5 {
    public final /* synthetic */ int q;
    public final /* synthetic */ pz7 t;

    public z08(int i, pz7 pz7Var) {
        this.q = i;
        this.t = pz7Var;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        l8d l8dVar = (l8d) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue = ((Number) obj4).intValue();
        l8dVar.getClass();
        if ((iIntValue & 6) == 0) {
            i = (uu5Var.g(l8dVar) ? 4 : 2) | iIntValue;
        } else {
            i = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i |= uu5Var.h(zBooleanValue) ? 32 : 16;
        }
        if (uu5Var.Y(i & 1, (i & 147) != 146)) {
            z3g z3gVar = f8d.a;
            zz zzVarB = b00.b(zBooleanValue ? 1.0f : 0.0f, ayc.e0(1.0f, 1500.0f, null, 4), "reorderLift", null, uu5Var, 3072, 20);
            int i2 = this.q + 1;
            boolean zG = uu5Var.g(zzVarB);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                objT = new uw(zzVarB, (byte) 6);
                uu5Var.t0(objT);
            }
            sr9 sr9VarK = ick.Z(pr9.q, (gt5) objT).K(f8d.c(l8dVar, uu5Var, 0));
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = bi.w;
                uu5Var.t0(objT2);
            }
            et5 et5Var = (et5) objT2;
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = bi.x;
                uu5Var.t0(objT3);
            }
            et5 et5Var2 = (et5) objT3;
            Object objT4 = uu5Var.T();
            if (objT4 == jy1Var) {
                objT4 = bi.y;
                uu5Var.t0(objT4);
            }
            a18.d(this.t, false, false, false, false, et5Var, et5Var2, (et5) objT4, sr9VarK, Integer.valueOf(i2), uu5Var, 14380464, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }
}
