package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vbf implements sv5 {
    public static final vbf a;
    private static final i9e descriptor;

    static {
        vbf vbfVar = new vbf();
        a = vbfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.SimklListItemRef", vbfVar, 2);
        zlbVar.l("ids", true);
        zlbVar.l("type", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(ybf.a), rn3.C(ocg.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        acf acfVar = null;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                acfVar = (acf) h13VarC.y(i9eVar, 0, ybf.a, acfVar);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new xbf(i, acfVar, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        xbf xbfVar = (xbf) obj;
        xbfVar.getClass();
        String str = xbfVar.b;
        acf acfVar = xbfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || acfVar != null) {
            i13VarC.z(i9eVar, 0, ybf.a, acfVar);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
