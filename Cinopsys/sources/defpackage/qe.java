package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qe implements sv5 {
    public static final qe a;
    private static final i9e descriptor;

    static {
        qe qeVar = new qe();
        a = qeVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.ActionSurrogate", qeVar, 4);
        zlbVar.l("type", false);
        zlbVar.l("destination", true);
        zlbVar.l("url", true);
        zlbVar.l("sheet", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{xe.e, rn3.C(q14.e), rn3.C(wsi.a), rn3.C(cr1.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        we weVar = null;
        p14 p14Var = null;
        ysi ysiVar = null;
        er1 er1Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                weVar = (we) h13VarC.s(i9eVar, 0, xe.e, weVar);
                i |= 1;
            } else if (iK == 1) {
                p14Var = (p14) h13VarC.y(i9eVar, 1, q14.e, p14Var);
                i |= 2;
            } else if (iK == 2) {
                ysiVar = (ysi) h13VarC.y(i9eVar, 2, wsi.a, ysiVar);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                er1Var = (er1) h13VarC.y(i9eVar, 3, cr1.a, er1Var);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new te(i, weVar, p14Var, ysiVar, er1Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        te teVar = (te) obj;
        teVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        xe xeVar = xe.e;
        we weVar = teVar.a;
        er1 er1Var = teVar.d;
        ysi ysiVar = teVar.c;
        p14 p14Var = teVar.b;
        i13VarC.o(i9eVar, 0, xeVar, weVar);
        if (i13VarC.f(i9eVar) || p14Var != null) {
            i13VarC.z(i9eVar, 1, q14.e, p14Var);
        }
        if (i13VarC.f(i9eVar) || ysiVar != null) {
            i13VarC.z(i9eVar, 2, wsi.a, ysiVar);
        }
        if (i13VarC.f(i9eVar) || er1Var != null) {
            i13VarC.z(i9eVar, 3, cr1.a, er1Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
