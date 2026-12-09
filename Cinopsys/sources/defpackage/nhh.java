package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nhh implements sv5 {
    public static final nhh a;
    private static final i9e descriptor;

    static {
        nhh nhhVar = new nhh();
        a = nhhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbFindPersonResult", nhhVar, 2);
        zlbVar.l("id", false);
        zlbVar.l("name", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{y47.a, rn3.C(ocg.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                iT = h13VarC.t(i9eVar, 0);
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
        return new phh(i, iT, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        phh phhVar = (phh) obj;
        phhVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        int i = phhVar.a;
        String str = phhVar.b;
        i13VarC.v(0, i, i9eVar);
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
