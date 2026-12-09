package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zth implements sv5 {
    public static final zth a;
    private static final i9e descriptor;

    static {
        zth zthVar = new zth();
        a = zthVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktCommentActivities", zthVar, 3);
        zlbVar.l("liked_at", true);
        zlbVar.l("reacted_at", true);
        zlbVar.l("blocked_at", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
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
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                str3 = (String) h13VarC.y(i9eVar, 2, ocg.a, str3);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new buh(i, str, str2, str3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        buh buhVar = (buh) obj;
        buhVar.getClass();
        String str = buhVar.c;
        String str2 = buhVar.b;
        String str3 = buhVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
