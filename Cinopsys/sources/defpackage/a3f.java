package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a3f implements sv5 {
    public static final a3f a;
    private static final i9e descriptor;

    static {
        a3f a3fVar = new a3f();
        a = a3fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklAddStatusRequest", a3fVar, 3);
        zlbVar.l("ids", true);
        zlbVar.l("type", true);
        zlbVar.l("watched_at", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(irf.a);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        krf krfVar = null;
        String str = null;
        String str2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                krfVar = (krf) h13VarC.y(i9eVar, 0, irf.a, krfVar);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new c3f(i, krfVar, str, str2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        c3f c3fVar = (c3f) obj;
        c3fVar.getClass();
        String str = c3fVar.c;
        String str2 = c3fVar.b;
        krf krfVar = c3fVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || krfVar != null) {
            i13VarC.z(i9eVar, 0, irf.a, krfVar);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
