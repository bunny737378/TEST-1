package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class eqh implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ qt5 x;
    public final /* synthetic */ Object y;

    public /* synthetic */ eqh(e4a e4aVar, ngi ngiVar, ngi ngiVar2, d5g d5gVar, cz2 cz2Var, kqh kqhVar) {
        this.t = e4aVar;
        this.u = ngiVar;
        this.v = ngiVar2;
        this.w = d5gVar;
        this.x = cz2Var;
        this.y = kqhVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.y;
        qt5 qt5Var = this.x;
        Object obj4 = this.w;
        Object obj5 = this.v;
        Object obj6 = this.u;
        Object obj7 = this.t;
        switch (b) {
            case 0:
                e4a e4aVar = (e4a) obj7;
                ngi ngiVar = (ngi) obj6;
                ngi ngiVar2 = (ngi) obj5;
                d5g d5gVar = (d5g) obj4;
                cz2 cz2Var = (cz2) qt5Var;
                kqh kqhVar = (kqh) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    Object objT = uu5Var.T();
                    jy1 jy1Var = a13.a;
                    if (objT == jy1Var) {
                        objT = new axe(e4aVar, (byte) 21);
                        uu5Var.t0(objT);
                    }
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarS = ayc.S(pr9Var, (gt5) objT);
                    rg1 rg1Var = xe8.u;
                    wa9 wa9VarC = tn1.c(rg1Var, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarS);
                    u03.d.getClass();
                    uu5Var.m0();
                    boolean z = uu5Var.T;
                    za7 za7Var = ci7.l0;
                    if (z) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, uu5Var, wa9VarC);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var, scbVarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var, numValueOf);
                    tl8.K(uu5Var);
                    e00 e00Var4 = akd.w;
                    tl8.P(e00Var4, uu5Var, sr9VarF0);
                    uu5Var.f0(-1350495383, Integer.valueOf(((Number) d5gVar.getValue()).intValue()));
                    boolean zG = uu5Var.g(ngiVar) | uu5Var.g(ngiVar2);
                    Object objT2 = uu5Var.T();
                    if (zG || objT2 == jy1Var) {
                        objT2 = new b5h(ngiVar, ngiVar2, (byte) 2);
                        uu5Var.t0(objT2);
                    }
                    sr9 sr9VarZ = ick.Z(pr9Var, (gt5) objT2);
                    wa9 wa9VarC2 = tn1.c(rg1Var, false);
                    int iHashCode2 = Long.hashCode(uu5Var.U);
                    scb scbVarM2 = uu5Var.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarZ);
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var, uu5Var, wa9VarC2);
                    tl8.P(e00Var2, uu5Var, scbVarM2);
                    tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
                    tl8.P(e00Var4, uu5Var, sr9VarF1);
                    cz2Var.g(kqhVar, uu5Var, 6);
                    uu5Var.r(true);
                    uu5Var.r(false);
                    uu5Var.r(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                lri.g((gri) obj7, (List) obj6, (wv0) obj5, (wv0) obj4, (gt5) qt5Var, (gt5) obj3, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ eqh(gri griVar, List list, wv0 wv0Var, wv0 wv0Var2, gt5 gt5Var, gt5 gt5Var2, int i) {
        this.t = griVar;
        this.u = list;
        this.v = wv0Var;
        this.w = wv0Var2;
        this.x = gt5Var;
        this.y = gt5Var2;
    }
}
