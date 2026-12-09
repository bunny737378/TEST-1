package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ow implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ nnb t;
    public final /* synthetic */ e4a u;

    public /* synthetic */ ow(nnb nnbVar, e4a e4aVar, byte b) {
        this.q = b;
        this.t = nnbVar;
        this.u = e4aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.u;
        nnb nnbVar = this.t;
        byte b2 = 1;
        uu5 uu5Var = (uu5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    ick.c(ww.b.a(Boolean.TRUE), ul8.N(1022273628, new ow(nnbVar, e4aVar, b2), uu5Var), uu5Var, 56);
                }
                break;
            default:
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    Object objT = uu5Var.T();
                    jy1 jy1Var = a13.a;
                    if (objT == jy1Var) {
                        objT = new mh((byte) 16);
                        uu5Var.t0(objT);
                    }
                    sr9 sr9VarB = a8e.b(pr9.q, false, (gt5) objT);
                    boolean zI = uu5Var.i(nnbVar);
                    Object objT2 = uu5Var.T();
                    if (zI || objT2 == jy1Var) {
                        objT2 = new nw(nnbVar, (byte) 0);
                        uu5Var.t0(objT2);
                    }
                    sr9 sr9VarK = h8e.k(d77.k(sr9VarB, (gt5) objT2), nnbVar.getCanCalculatePosition() ? 1.0f : 0.0f);
                    ut5 ut5Var = (ut5) e4aVar.getValue();
                    Object objT3 = uu5Var.T();
                    if (objT3 == jy1Var) {
                        objT3 = ou.c;
                        uu5Var.t0(objT3);
                    }
                    wa9 wa9Var = (wa9) objT3;
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarK);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, wa9Var);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    ut5Var.p(uu5Var, 0);
                    uu5Var.r(true);
                }
                break;
        }
        return woiVar;
    }
}
