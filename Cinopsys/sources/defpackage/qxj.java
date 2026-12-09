package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qxj implements sv5 {
    public static final qxj a;
    private static final i9e descriptor;

    static {
        qxj qxjVar = new qxj();
        a = qxjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrRatedShow", qxjVar, 5);
        zlbVar.l("id", true);
        zlbVar.l("ids", true);
        zlbVar.l("title", true);
        zlbVar.l("poster_path", true);
        zlbVar.l("backdrop_path", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(hg8.a);
        id7 id7VarC2 = rn3.C(tkj.a);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, id7VarC2, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        vkj vkjVar = null;
        Long l = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                l = (Long) h13VarC.y(i9eVar, 0, hg8.a, l);
                i |= 1;
            } else if (iK == 1) {
                vkjVar = (vkj) h13VarC.y(i9eVar, 1, tkj.a, vkjVar);
                i |= 2;
            } else if (iK == 2) {
                str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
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
        return new sxj(i, vkjVar, l, str, str2, str3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        sxj sxjVar = (sxj) obj;
        sxjVar.getClass();
        String str = sxjVar.e;
        String str2 = sxjVar.d;
        String str3 = sxjVar.c;
        vkj vkjVar = sxjVar.b;
        Long l = sxjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || vkjVar != null) {
            i13VarC.z(i9eVar, 1, tkj.a, vkjVar);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
