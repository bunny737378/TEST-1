package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class alf implements sv5 {
    public static final alf a;
    private static final i9e descriptor;

    static {
        alf alfVar = new alf();
        a = alfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklRatingsMovie", alfVar, 5);
        zlbVar.l("title", true);
        zlbVar.l("ids", false);
        zlbVar.l("rating", true);
        zlbVar.l("rated_at", true);
        zlbVar.l("status", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), irf.a, rn3.C(y47.a), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        krf krfVar = null;
        Integer num = null;
        String str2 = null;
        String str3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else if (iK == 1) {
                krfVar = (krf) h13VarC.s(i9eVar, 1, irf.a, krfVar);
                i |= 2;
            } else if (iK == 2) {
                num = (Integer) h13VarC.y(i9eVar, 2, y47.a, num);
                i |= 4;
            } else if (iK == 3) {
                str2 = (String) h13VarC.y(i9eVar, 3, ocg.a, str2);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                str3 = (String) h13VarC.y(i9eVar, 4, ocg.a, str3);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new clf(i, str, krfVar, num, str2, str3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        clf clfVar = (clf) obj;
        clfVar.getClass();
        String str = clfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        irf irfVar = irf.a;
        krf krfVar = clfVar.b;
        String str2 = clfVar.e;
        String str3 = clfVar.d;
        Integer num = clfVar.c;
        i13VarC.o(i9eVar, 1, irfVar, krfVar);
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 2, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
