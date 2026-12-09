package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vz1 implements sv5 {
    public static final vz1 a;
    private static final i9e descriptor;

    static {
        vz1 vz1Var = new vz1();
        a = vz1Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.CarouselComponent.AutoAdvancePages", vz1Var, 3);
        zlbVar.l("ms_time_per_page", false);
        zlbVar.l("ms_transition_time", false);
        zlbVar.l("transition_type", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(l02.e);
        y47 y47Var = y47.a;
        return new id7[]{y47Var, y47Var, id7VarC};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        int iT2 = 0;
        yz1 yz1Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                iT = h13VarC.t(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                iT2 = h13VarC.t(i9eVar, 1);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                yz1Var = (yz1) h13VarC.y(i9eVar, 2, l02.e, yz1Var);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new zz1(i, iT, iT2, yz1Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        zz1 zz1Var = (zz1) obj;
        zz1Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        int i = zz1Var.a;
        yz1 yz1Var = zz1Var.c;
        i13VarC.v(0, i, i9eVar);
        i13VarC.v(1, zz1Var.b, i9eVar);
        if (i13VarC.f(i9eVar) || yz1Var != null) {
            i13VarC.z(i9eVar, 2, l02.e, yz1Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
