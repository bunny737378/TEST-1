package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dug implements sv5 {
    public static final dug a;
    private static final i9e descriptor;

    static {
        dug dugVar = new dug();
        a = dugVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.SyncResponse", dugVar, 5);
        zlbVar.l("added", true);
        zlbVar.l("deleted", true);
        zlbVar.l("existing", true);
        zlbVar.l("updated", true);
        zlbVar.l("not_found", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        tkg tkgVar = tkg.a;
        return new id7[]{rn3.C(tkgVar), rn3.C(tkgVar), rn3.C(tkgVar), rn3.C(tkgVar), rn3.C(omg.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        vkg vkgVar = null;
        vkg vkgVar2 = null;
        vkg vkgVar3 = null;
        vkg vkgVar4 = null;
        qmg qmgVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                vkgVar = (vkg) h13VarC.y(i9eVar, 0, tkg.a, vkgVar);
                i |= 1;
            } else if (iK == 1) {
                vkgVar2 = (vkg) h13VarC.y(i9eVar, 1, tkg.a, vkgVar2);
                i |= 2;
            } else if (iK == 2) {
                vkgVar3 = (vkg) h13VarC.y(i9eVar, 2, tkg.a, vkgVar3);
                i |= 4;
            } else if (iK == 3) {
                vkgVar4 = (vkg) h13VarC.y(i9eVar, 3, tkg.a, vkgVar4);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                qmgVar = (qmg) h13VarC.y(i9eVar, 4, omg.a, qmgVar);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new fug(i, vkgVar, vkgVar2, vkgVar3, vkgVar4, qmgVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        fug fugVar = (fug) obj;
        fugVar.getClass();
        qmg qmgVar = fugVar.e;
        vkg vkgVar = fugVar.d;
        vkg vkgVar2 = fugVar.c;
        vkg vkgVar3 = fugVar.b;
        vkg vkgVar4 = fugVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || vkgVar4 != null) {
            i13VarC.z(i9eVar, 0, tkg.a, vkgVar4);
        }
        if (i13VarC.f(i9eVar) || vkgVar3 != null) {
            i13VarC.z(i9eVar, 1, tkg.a, vkgVar3);
        }
        if (i13VarC.f(i9eVar) || vkgVar2 != null) {
            i13VarC.z(i9eVar, 2, tkg.a, vkgVar2);
        }
        if (i13VarC.f(i9eVar) || vkgVar != null) {
            i13VarC.z(i9eVar, 3, tkg.a, vkgVar);
        }
        if (i13VarC.f(i9eVar) || qmgVar != null) {
            i13VarC.z(i9eVar, 4, omg.a, qmgVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
