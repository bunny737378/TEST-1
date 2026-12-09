package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pxh implements sv5 {
    public static final pxh a;
    private static final i9e descriptor;

    static {
        pxh pxhVar = new pxh();
        a = pxhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktFollowRequest", pxhVar, 3);
        zlbVar.l("id", false);
        zlbVar.l("requested_at", false);
        zlbVar.l("user", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{y47.a, ocg.a, mei.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        String strO = null;
        oei oeiVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                iT = h13VarC.t(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                strO = h13VarC.o(i9eVar, 1);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                oeiVar = (oei) h13VarC.s(i9eVar, 2, mei.a, oeiVar);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new rxh(i, iT, strO, oeiVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        rxh rxhVar = (rxh) obj;
        rxhVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.v(0, rxhVar.a, i9eVar);
        i13VarC.w(i9eVar, 1, rxhVar.b);
        i13VarC.o(i9eVar, 2, mei.a, rxhVar.c);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
