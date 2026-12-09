package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kab implements sv5 {
    public static final kab a;
    private static final i9e descriptor;

    static {
        kab kabVar = new kab();
        a = kabVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.PaywallTransition", kabVar, 3);
        zlbVar.l("type", true);
        zlbVar.l("displacement_strategy", false);
        zlbVar.l("animation", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ugi.e, zc4.e, rn3.C(w7b.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        pab pabVar = null;
        nab nabVar = null;
        a8b a8bVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                pabVar = (pab) h13VarC.s(i9eVar, 0, ugi.e, pabVar);
                i |= 1;
            } else if (iK == 1) {
                nabVar = (nab) h13VarC.s(i9eVar, 1, zc4.e, nabVar);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                a8bVar = (a8b) h13VarC.y(i9eVar, 2, w7b.a, a8bVar);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new qab(i, pabVar, nabVar, a8bVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        qab qabVar = (qab) obj;
        qabVar.getClass();
        pab pabVar = qabVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || pabVar != pab.FADE) {
            i13VarC.o(i9eVar, 0, ugi.e, pabVar);
        }
        zc4 zc4Var = zc4.e;
        nab nabVar = qabVar.b;
        a8b a8bVar = qabVar.c;
        i13VarC.o(i9eVar, 1, zc4Var, nabVar);
        if (i13VarC.f(i9eVar) || a8bVar != null) {
            i13VarC.z(i9eVar, 2, w7b.a, a8bVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
