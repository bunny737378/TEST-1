package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xbi implements sv5 {
    public static final xbi a;
    private static final i9e descriptor;

    static {
        xbi xbiVar = new xbi();
        a = xbiVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktSmartListIds", xbiVar, 2);
        zlbVar.l("trakt", true);
        zlbVar.l("slug", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{hg8.a, rn3.C(ocg.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        long jE = 0;
        boolean z = true;
        int i = 0;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                jE = h13VarC.E(i9eVar, 0);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new zbi(i, jE, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        zbi zbiVar = (zbi) obj;
        zbiVar.getClass();
        String str = zbiVar.b;
        long j = zbiVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || j != 0) {
            i13VarC.j(i9eVar, 0, j);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
