package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dc6 implements sv5 {
    public static final dc6 a;
    private static final i9e descriptor;

    static {
        dc6 dc6Var = new dc6();
        a = dc6Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.HiddenItem", dc6Var, 5);
        zlbVar.l("hidden_at", false);
        zlbVar.l("type", false);
        zlbVar.l("movie", true);
        zlbVar.l("show", true);
        zlbVar.l("season", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(j1i.a);
        id7 id7VarC2 = rn3.C(fai.a);
        id7 id7VarC3 = rn3.C(t8i.a);
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, ocgVar, id7VarC, id7VarC2, id7VarC3};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        String strO2 = null;
        l1i l1iVar = null;
        hai haiVar = null;
        v8i v8iVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                strO2 = h13VarC.o(i9eVar, 1);
                i |= 2;
            } else if (iK == 2) {
                l1iVar = (l1i) h13VarC.y(i9eVar, 2, j1i.a, l1iVar);
                i |= 4;
            } else if (iK == 3) {
                haiVar = (hai) h13VarC.y(i9eVar, 3, fai.a, haiVar);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                v8iVar = (v8i) h13VarC.y(i9eVar, 4, t8i.a, v8iVar);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new fc6(i, strO, strO2, l1iVar, haiVar, v8iVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        fc6 fc6Var = (fc6) obj;
        fc6Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = fc6Var.a;
        v8i v8iVar = fc6Var.e;
        hai haiVar = fc6Var.d;
        l1i l1iVar = fc6Var.c;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.w(i9eVar, 1, fc6Var.b);
        if (i13VarC.f(i9eVar) || l1iVar != null) {
            i13VarC.z(i9eVar, 2, j1i.a, l1iVar);
        }
        if (i13VarC.f(i9eVar) || haiVar != null) {
            i13VarC.z(i9eVar, 3, fai.a, haiVar);
        }
        if (i13VarC.f(i9eVar) || v8iVar != null) {
            i13VarC.z(i9eVar, 4, t8i.a, v8iVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
