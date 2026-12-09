package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fzh implements sv5 {
    public static final fzh a;
    private static final i9e descriptor;

    static {
        fzh fzhVar = new fzh();
        a = fzhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktLikedList", fzhVar, 3);
        zlbVar.l("liked_at", true);
        zlbVar.l("type", true);
        zlbVar.l("list", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(k4i.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        m4i m4iVar = null;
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
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                m4iVar = (m4i) h13VarC.y(i9eVar, 2, k4i.a, m4iVar);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new hzh(i, str, str2, m4iVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        hzh hzhVar = (hzh) obj;
        hzhVar.getClass();
        m4i m4iVar = hzhVar.c;
        String str = hzhVar.b;
        String str2 = hzhVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || m4iVar != null) {
            i13VarC.z(i9eVar, 2, k4i.a, m4iVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
