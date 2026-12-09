package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class gh4 extends qf7 implements vt5 {
    public final /* synthetic */ Object t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ g w;
    public final /* synthetic */ gt5 x;
    public final /* synthetic */ ut5 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh4(Object obj, et5 et5Var, boolean z, g gVar, gt5 gt5Var, ut5 ut5Var) {
        super(3);
        this.t = obj;
        this.u = et5Var;
        this.v = z;
        this.w = gVar;
        this.x = gt5Var;
        this.y = ut5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        sr9 sr9Var = (sr9) obj;
        uu5 uu5Var = (uu5) obj2;
        ((Number) obj3).intValue();
        sr9Var.getClass();
        uu5Var.i0(1321786060);
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (objT == jy1Var) {
            y13 y13Var = new y13(jn4.B(uu5Var));
            uu5Var.t0(y13Var);
            objT = y13Var;
        }
        hc3 hc3Var = ((y13) objT).q;
        uu5Var.i0(-98757340);
        Object objT2 = uu5Var.T();
        if (objT2 == jy1Var) {
            objT2 = tl8.B(null);
            uu5Var.t0(objT2);
        }
        e4a e4aVar = (e4a) objT2;
        uu5Var.r(false);
        uu5Var.i0(-98754771);
        Object objT3 = uu5Var.T();
        if (objT3 == jy1Var) {
            objT3 = tl8.B(Boolean.FALSE);
            uu5Var.t0(objT3);
        }
        e4a e4aVar2 = (e4a) objT3;
        uu5Var.r(false);
        uu5Var.i0(-98752375);
        boolean zI = uu5Var.i(hc3Var) | uu5Var.g(null);
        et5 et5Var = this.u;
        boolean zG = zI | uu5Var.g(et5Var);
        Object objT4 = uu5Var.T();
        if (zG || objT4 == jy1Var) {
            objT4 = new dh4(et5Var, e4aVar2, e4aVar, hc3Var);
            uu5Var.t0(objT4);
        }
        uu5Var.r(false);
        Object obj4 = this.t;
        jn4.c(obj4, (gt5) objT4, uu5Var);
        boolean z = this.v;
        Boolean boolValueOf = Boolean.valueOf(z);
        uu5Var.i0(-98737076);
        boolean zH = uu5Var.h(z);
        g gVar = this.w;
        boolean zI2 = zH | uu5Var.i(gVar) | uu5Var.i(hc3Var) | uu5Var.g(null);
        gt5 gt5Var = this.x;
        boolean zG2 = zI2 | uu5Var.g(gt5Var) | uu5Var.g(et5Var);
        ut5 ut5Var = this.y;
        boolean zG3 = zG2 | uu5Var.g(ut5Var);
        Object objT5 = uu5Var.T();
        if (zG3 || objT5 == jy1Var) {
            objT5 = new fh4(this.v, gVar, ut5Var, gt5Var, e4aVar2, hc3Var, e4aVar, et5Var, null);
            uu5Var.t0(objT5);
        }
        uu5Var.r(false);
        bmb bmbVar = rjg.a;
        sr9 sr9VarK = sr9Var.K(new pjg(obj4, boolValueOf, null, new qjg((ut5) objT5), 4));
        uu5Var.r(false);
        return sr9VarK;
    }
}
