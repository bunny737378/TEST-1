package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vyj implements sv5 {
    public static final vyj a;
    private static final i9e descriptor;

    static {
        vyj vyjVar = new vyj();
        a = vyjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.api.service.WetrakrScrobbleAnswer", vyjVar, 2);
        zlbVar.l("action", true);
        zlbVar.l("progress", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(ocg.a), rn3.C(te4.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        Double d = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                d = (Double) h13VarC.y(i9eVar, 1, te4.a, d);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new xyj(i, d, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        xyj xyjVar = (xyj) obj;
        xyjVar.getClass();
        Double d = xyjVar.b;
        String str = xyjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 1, te4.a, d);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
