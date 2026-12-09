package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jf2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ut5 t;

    public /* synthetic */ jf2(ut5 ut5Var, byte b) {
        this.q = b;
        this.t = ut5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        ut5 ut5Var = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                ((Integer) obj2).getClass();
                uu5Var.i0(1651122420);
                du7 du7Var = new du7((e9k) ut5Var.p(uu5Var, 0), 31);
                uu5Var.r(false);
                return du7Var;
            case 1:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ut5Var.p(uu5Var2, 0);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ut5Var.p(uu5Var3, 0);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 3:
                float fFloatValue = ((Float) obj).floatValue();
                float fFloatValue2 = ((Float) obj2).floatValue();
                z3g z3gVar = in4.a;
                ut5Var.p(fFloatValue == 0.0f ? null : Double.valueOf(((double) ul8.R(fFloatValue * 10.0f)) / 10.0d), fFloatValue2 != 10.0f ? Double.valueOf(((double) ul8.R(fFloatValue2 * 10.0f)) / 10.0d) : null);
                return woiVar;
            case 4:
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (uu5Var4.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    sr9 sr9VarB = ttf.b(pr9.q, 24.0f, 0.0f, 2);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var4.U);
                    scb scbVarM = uu5Var4.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var4, sr9VarB);
                    u03.d.getClass();
                    uu5Var4.m0();
                    if (uu5Var4.T) {
                        uu5Var4.l(ci7.l0);
                    } else {
                        uu5Var4.w0();
                    }
                    tl8.P(akd.y, uu5Var4, wa9VarC);
                    tl8.P(akd.x, uu5Var4, scbVarM);
                    tl8.P(akd.z, uu5Var4, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var4);
                    tl8.P(akd.w, uu5Var4, sr9VarF0);
                    ut5Var.p(uu5Var4, 0);
                    uu5Var4.r(true);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            default:
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (uu5Var5.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    ut5Var.p(uu5Var5, 0);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
        }
    }
}
