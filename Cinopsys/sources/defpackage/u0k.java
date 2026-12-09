package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u0k implements sv5 {
    public static final u0k a;
    private static final i9e descriptor;

    static {
        u0k u0kVar = new u0k();
        a = u0kVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrStreamingService", u0kVar, 4);
        zlbVar.l("id", true);
        zlbVar.l("name", true);
        zlbVar.l("logo_path", true);
        zlbVar.l("ids", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(hg8.a);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(tkj.a)};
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
                vkjVar = (vkj) h13VarC.y(i9eVar, 3, tkj.a, vkjVar);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new w0k(i, vkjVar, l, str, str2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        w0k w0kVar = (w0k) obj;
        w0kVar.getClass();
        vkj vkjVar = w0kVar.d;
        String str = w0kVar.c;
        String str2 = w0kVar.b;
        Long l = w0kVar.a;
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
        if (i13VarC.f(i9eVar) || vkjVar != null) {
            i13VarC.z(i9eVar, 3, tkj.a, vkjVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
