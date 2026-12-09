package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class orf implements sv5 {
    public static final orf a;
    private static final i9e descriptor;

    static {
        orf orfVar = new orf();
        a = orfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklWriteRemoveResponse", orfVar, 2);
        zlbVar.l("deleted", true);
        zlbVar.l("not_found", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(frf.a), rn3.C(lrf.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        hrf hrfVar = null;
        nrf nrfVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                hrfVar = (hrf) h13VarC.y(i9eVar, 0, frf.a, hrfVar);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                nrfVar = (nrf) h13VarC.y(i9eVar, 1, lrf.a, nrfVar);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new qrf(i, hrfVar, nrfVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        qrf qrfVar = (qrf) obj;
        qrfVar.getClass();
        nrf nrfVar = qrfVar.b;
        hrf hrfVar = qrfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || hrfVar != null) {
            i13VarC.z(i9eVar, 0, frf.a, hrfVar);
        }
        if (i13VarC.f(i9eVar) || nrfVar != null) {
            i13VarC.z(i9eVar, 1, lrf.a, nrfVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
