package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zzc implements sv5 {
    public static final zzc a;
    private static final i9e descriptor;

    static {
        zzc zzcVar = new zzc();
        a = zzcVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.RecentSearchRequest", zzcVar, 3);
        zlbVar.l("query", false);
        zlbVar.l("id", false);
        zlbVar.l("type", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, y47.a, ocgVar};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        String strO = null;
        String strO2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                iT = h13VarC.t(i9eVar, 1);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                strO2 = h13VarC.o(i9eVar, 2);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new b0d(i, iT, strO, strO2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        b0d b0dVar = (b0d) obj;
        b0dVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.w(i9eVar, 0, b0dVar.a);
        i13VarC.v(1, b0dVar.b, i9eVar);
        i13VarC.w(i9eVar, 2, b0dVar.c);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
