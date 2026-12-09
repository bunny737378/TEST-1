package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p3f implements sv5 {
    public static final p3f a;
    private static final i9e descriptor;

    static {
        p3f p3fVar = new p3f();
        a = p3fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklAddedListItem", p3fVar, 4);
        zlbVar.l("to", true);
        zlbVar.l("title", true);
        zlbVar.l("ids", true);
        zlbVar.l("type", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(irf.a), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        krf krfVar = null;
        String str3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else if (iK == 1) {
                str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                i |= 2;
            } else if (iK == 2) {
                krfVar = (krf) h13VarC.y(i9eVar, 2, irf.a, krfVar);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                str3 = (String) h13VarC.y(i9eVar, 3, ocg.a, str3);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new r3f(i, str, str2, krfVar, str3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        r3f r3fVar = (r3f) obj;
        r3fVar.getClass();
        String str = r3fVar.d;
        krf krfVar = r3fVar.c;
        String str2 = r3fVar.b;
        String str3 = r3fVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || krfVar != null) {
            i13VarC.z(i9eVar, 2, irf.a, krfVar);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
