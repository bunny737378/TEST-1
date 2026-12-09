package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qzj implements sv5 {
    public static final qzj a;
    private static final i9e descriptor;

    static {
        qzj qzjVar = new qzj();
        a = qzjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrShowBrief", qzjVar, 5);
        zlbVar.l("ids", true);
        zlbVar.l("title", true);
        zlbVar.l("poster_path", true);
        zlbVar.l("backdrop_path", true);
        zlbVar.l("status_code", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(tkj.a);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        vkj vkjVar = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        Integer num = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                vkjVar = (vkj) h13VarC.y(i9eVar, 0, tkj.a, vkjVar);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            } else if (iK == 2) {
                str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                i |= 4;
            } else if (iK == 3) {
                str3 = (String) h13VarC.y(i9eVar, 3, ocg.a, str3);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                num = (Integer) h13VarC.y(i9eVar, 4, y47.a, num);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new szj(i, vkjVar, str, str2, str3, num);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        szj szjVar = (szj) obj;
        szjVar.getClass();
        Integer num = szjVar.e;
        String str = szjVar.d;
        String str2 = szjVar.c;
        String str3 = szjVar.b;
        vkj vkjVar = szjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || vkjVar != null) {
            i13VarC.z(i9eVar, 0, tkj.a, vkjVar);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 4, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
