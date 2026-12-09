package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class k8d extends qf7 implements vt5 {
    public final /* synthetic */ l8d t;
    public final /* synthetic */ g u;
    public final /* synthetic */ gt5 v;
    public final /* synthetic */ et5 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8d(l8d l8dVar, g gVar, gt5 gt5Var, et5 et5Var) {
        super(3);
        this.t = l8dVar;
        this.u = gVar;
        this.v = gt5Var;
        this.w = et5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        sr9 sr9Var = (sr9) obj;
        uu5 uu5Var = (uu5) obj2;
        ((Number) obj3).intValue();
        l8d l8dVar = this.t;
        z8d z8dVar = l8dVar.a;
        sr9Var.getClass();
        uu5Var.i0(231415144);
        uu5Var.i0(-1020090083);
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (objT == jy1Var) {
            objT = tl8.B(new rma(0L));
            uu5Var.t0(objT);
        }
        e4a e4aVar = (e4a) objT;
        uu5Var.r(false);
        uu5Var.i0(-1020087938);
        Object objT2 = uu5Var.T();
        if (objT2 == jy1Var) {
            objT2 = tl8.B(new a57(0L));
            uu5Var.t0(objT2);
        }
        e4a e4aVar2 = (e4a) objT2;
        uu5Var.r(false);
        Object objT3 = uu5Var.T();
        if (objT3 == jy1Var) {
            y13 y13Var = new y13(jn4.B(uu5Var));
            uu5Var.t0(y13Var);
            objT3 = y13Var;
        }
        hc3 hc3Var = ((y13) objT3).q;
        uu5Var.i0(-1020083824);
        Object objT4 = uu5Var.T();
        if (objT4 == jy1Var) {
            objT4 = new g8d(e4aVar, e4aVar2, (byte) 0);
            uu5Var.t0(objT4);
        }
        uu5Var.r(false);
        sr9 sr9VarS = ayc.S(sr9Var, (gt5) objT4);
        boolean z = true;
        if (!((Boolean) gzf.a(new i8d(l8dVar.b, z8dVar, (byte) 1)).getValue()).booleanValue() && ((Boolean) z8dVar.l.getValue()).booleanValue()) {
            z = false;
        }
        uu5Var.i0(-1020069521);
        boolean zI = uu5Var.i(hc3Var) | uu5Var.g(l8dVar) | uu5Var.g(this.v);
        Object objT5 = uu5Var.T();
        if (zI || objT5 == jy1Var) {
            h8d h8dVar = new h8d(hc3Var, this.v, l8dVar, e4aVar, e4aVar2);
            uu5Var.t0(h8dVar);
            objT5 = h8dVar;
        }
        gt5 gt5Var = (gt5) objT5;
        uu5Var.r(false);
        uu5Var.i0(-1020052768);
        boolean zG = uu5Var.g(l8dVar);
        et5 et5Var = this.w;
        boolean zG2 = zG | uu5Var.g(et5Var);
        Object objT6 = uu5Var.T();
        if (zG2 || objT6 == jy1Var) {
            objT6 = new i8d(l8dVar, et5Var, (byte) 0);
            uu5Var.t0(objT6);
        }
        et5 et5Var2 = (et5) objT6;
        uu5Var.r(false);
        uu5Var.i0(-1020048579);
        boolean zG3 = uu5Var.g(l8dVar);
        Object objT7 = uu5Var.T();
        if (zG3 || objT7 == jy1Var) {
            objT7 = new j8d(l8dVar);
            uu5Var.t0(objT7);
        }
        ut5 ut5Var = (ut5) objT7;
        uu5Var.r(false);
        sr9VarS.getClass();
        gt5Var.getClass();
        et5Var2.getClass();
        ut5Var.getClass();
        sr9 sr9VarO = v7h.O(sr9VarS, new gh4(z8dVar, et5Var2, z, this.u, gt5Var, ut5Var));
        uu5Var.r(false);
        return sr9VarO;
    }
}
