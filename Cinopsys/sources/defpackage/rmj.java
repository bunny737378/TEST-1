package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rmj implements sv5 {
    public static final rmj a;
    private static final i9e descriptor;

    static {
        rmj rmjVar = new rmj();
        a = rmjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrListInteractions", rmjVar, 2);
        zlbVar.l("counter", true);
        zlbVar.l("user", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(omj.a), rn3.C(rrj.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        qmj qmjVar = null;
        trj trjVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                qmjVar = (qmj) h13VarC.y(i9eVar, 0, omj.a, qmjVar);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                trjVar = (trj) h13VarC.y(i9eVar, 1, rrj.a, trjVar);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new tmj(i, qmjVar, trjVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        tmj tmjVar = (tmj) obj;
        tmjVar.getClass();
        trj trjVar = tmjVar.b;
        qmj qmjVar = tmjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || qmjVar != null) {
            i13VarC.z(i9eVar, 0, omj.a, qmjVar);
        }
        if (i13VarC.f(i9eVar) || trjVar != null) {
            i13VarC.z(i9eVar, 1, rrj.a, trjVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
