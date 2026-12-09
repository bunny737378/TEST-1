package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s01 implements ut5 {
    public final /* synthetic */ byte q = 2;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ s01(i01 i01Var, gt5 gt5Var, ea6 ea6Var, sr9 sr9Var, int i) {
        this.t = i01Var;
        this.u = gt5Var;
        this.v = ea6Var;
        this.w = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        Object objQ;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.v;
        Object obj4 = this.u;
        Object obj5 = this.w;
        Object obj6 = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ayc.c((i01) obj6, (gt5) obj4, (ea6) obj3, (sr9) obj5, (uu5) obj, nal.K(385));
                return woiVar;
            case 1:
                rgi rgiVar = (rgi) obj6;
                id5 id5Var = (id5) obj4;
                cz2 cz2Var = (cz2) obj5;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    t6 t6Var = new t6((Object) id5Var, (byte) 9);
                    zji zjiVar = ick.i;
                    boolean zH = rgiVar.h();
                    znk znkVar = rgiVar.a;
                    jy1 jy1Var = a13.a;
                    if (zH) {
                        uu5Var.i0(1666827533);
                        uu5Var.r(false);
                        objQ = znkVar.q();
                    } else {
                        uu5Var.i0(1666573488);
                        boolean zG = uu5Var.g(rgiVar);
                        objQ = uu5Var.T();
                        if (zG || objQ == jy1Var) {
                            syf syfVarR = xw2.r();
                            gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
                            syf syfVarU = xw2.u(syfVarR);
                            try {
                                Object objQ2 = znkVar.q();
                                xw2.x(syfVarR, syfVarU, gt5VarE);
                                uu5Var.t0(objQ2);
                                objQ = objQ2;
                            } catch (Throwable th) {
                                xw2.x(syfVarR, syfVarU, gt5VarE);
                                throw th;
                            }
                        }
                        uu5Var.r(false);
                    }
                    uu5Var.i0(1378811975);
                    float f = e77.i(objQ, obj3) ? 1.0f : 0.0f;
                    uu5Var.r(false);
                    Float fValueOf = Float.valueOf(f);
                    boolean zG2 = uu5Var.g(rgiVar);
                    Object objT = uu5Var.T();
                    if (zG2 || objT == jy1Var) {
                        objT = gzf.a(new b92(rgiVar, (byte) 4));
                        uu5Var.t0(objT);
                    }
                    Object value = ((d5g) objT).getValue();
                    uu5Var.i0(1378811975);
                    float f2 = e77.i(value, obj3) ? 1.0f : 0.0f;
                    uu5Var.r(false);
                    Float fValueOf2 = Float.valueOf(f2);
                    boolean zG3 = uu5Var.g(rgiVar);
                    Object objT2 = uu5Var.T();
                    if (zG3 || objT2 == jy1Var) {
                        objT2 = gzf.a(new b92(rgiVar, (byte) 5));
                        uu5Var.t0(objT2);
                    }
                    ngi ngiVarO = bki.o(rgiVar, fValueOf, fValueOf2, (id5) t6Var.g(((d5g) objT2).getValue(), uu5Var, 0), zjiVar, uu5Var, 0);
                    boolean zG4 = uu5Var.g(ngiVarO);
                    Object objT3 = uu5Var.T();
                    if (zG4 || objT3 == jy1Var) {
                        objT3 = new j0(ngiVarO, (byte) 22);
                        uu5Var.t0(objT3);
                    }
                    sr9 sr9VarZ = ick.Z(pr9.q, (gt5) objT3);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarZ);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, wa9VarC);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.t(uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    cz2Var.g(obj3, uu5Var, 0);
                    uu5Var.r(true);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            default:
                ((Integer) obj2).getClass();
                bki.b((fd7) obj6, (sr9) obj5, (ym7) obj4, (nm7) obj3, (uu5) obj, nal.K(1));
                return woiVar;
        }
    }

    public /* synthetic */ s01(fd7 fd7Var, sr9 sr9Var, ym7 ym7Var, nm7 nm7Var, int i) {
        this.t = fd7Var;
        this.w = sr9Var;
        this.u = ym7Var;
        this.v = nm7Var;
    }

    public /* synthetic */ s01(rgi rgiVar, id5 id5Var, Object obj, cz2 cz2Var) {
        this.t = rgiVar;
        this.u = id5Var;
        this.v = obj;
        this.w = cz2Var;
    }
}
