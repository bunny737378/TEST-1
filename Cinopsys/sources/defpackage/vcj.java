package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vcj implements sv5 {
    public static final vcj a;
    private static final i9e descriptor;

    static {
        vcj vcjVar = new vcj();
        a = vcjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrCollectionDetail", vcjVar, 4);
        zlbVar.l("id", true);
        zlbVar.l("name", true);
        zlbVar.l("overview", true);
        zlbVar.l("parts", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(hg8.a);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ycj.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Long l = null;
        String str = null;
        String str2 = null;
        adj adjVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                l = (Long) h13VarC.y(i9eVar, 0, hg8.a, l);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            } else if (iK == 2) {
                str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                adjVar = (adj) h13VarC.y(i9eVar, 3, ycj.a, adjVar);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new xcj(i, l, str, str2, adjVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        xcj xcjVar = (xcj) obj;
        xcjVar.getClass();
        adj adjVar = xcjVar.d;
        String str = xcjVar.c;
        String str2 = xcjVar.b;
        Long l = xcjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || adjVar != null) {
            i13VarC.z(i9eVar, 3, ycj.a, adjVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
