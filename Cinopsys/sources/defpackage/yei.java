package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yei implements sv5 {
    public static final yei a;
    private static final i9e descriptor;

    static {
        yei yeiVar = new yei();
        a = yeiVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktUserSettings", yeiVar, 5);
        zlbVar.l("user", false);
        zlbVar.l("account", true);
        zlbVar.l("limits", true);
        zlbVar.l("permissions", true);
        zlbVar.l("sharing_text", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{vei.a, rn3.C(tsh.a), rn3.C(izh.a), rn3.C(c3i.a), rn3.C(cai.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        xei xeiVar = null;
        vsh vshVar = null;
        kzh kzhVar = null;
        e3i e3iVar = null;
        eai eaiVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                xeiVar = (xei) h13VarC.s(i9eVar, 0, vei.a, xeiVar);
                i |= 1;
            } else if (iK == 1) {
                vshVar = (vsh) h13VarC.y(i9eVar, 1, tsh.a, vshVar);
                i |= 2;
            } else if (iK == 2) {
                kzhVar = (kzh) h13VarC.y(i9eVar, 2, izh.a, kzhVar);
                i |= 4;
            } else if (iK == 3) {
                e3iVar = (e3i) h13VarC.y(i9eVar, 3, c3i.a, e3iVar);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                eaiVar = (eai) h13VarC.y(i9eVar, 4, cai.a, eaiVar);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new afi(i, xeiVar, vshVar, kzhVar, e3iVar, eaiVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        afi afiVar = (afi) obj;
        afiVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        vei veiVar = vei.a;
        xei xeiVar = afiVar.a;
        eai eaiVar = afiVar.e;
        e3i e3iVar = afiVar.d;
        kzh kzhVar = afiVar.c;
        vsh vshVar = afiVar.b;
        i13VarC.o(i9eVar, 0, veiVar, xeiVar);
        if (i13VarC.f(i9eVar) || vshVar != null) {
            i13VarC.z(i9eVar, 1, tsh.a, vshVar);
        }
        if (i13VarC.f(i9eVar) || kzhVar != null) {
            i13VarC.z(i9eVar, 2, izh.a, kzhVar);
        }
        if (i13VarC.f(i9eVar) || e3iVar != null) {
            i13VarC.z(i9eVar, 3, c3i.a, e3iVar);
        }
        if (i13VarC.f(i9eVar) || eaiVar != null) {
            i13VarC.z(i9eVar, 4, cai.a, eaiVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
