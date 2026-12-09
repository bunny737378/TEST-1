package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sgf implements sv5 {
    public static final sgf a;
    private static final i9e descriptor;

    static {
        sgf sgfVar = new sgf();
        a = sgfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklNotFoundItem", sgfVar, 2);
        zlbVar.l("title", true);
        zlbVar.l("ids", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(ocg.a), rn3.C(irf.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        krf krfVar = null;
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
                krfVar = (krf) h13VarC.y(i9eVar, 1, irf.a, krfVar);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new ugf(i, str, krfVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ugf ugfVar = (ugf) obj;
        ugfVar.getClass();
        krf krfVar = ugfVar.b;
        String str = ugfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || krfVar != null) {
            i13VarC.z(i9eVar, 1, irf.a, krfVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
