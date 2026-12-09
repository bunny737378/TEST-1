package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sxh implements sv5 {
    public static final sxh a;
    private static final i9e descriptor;

    static {
        sxh sxhVar = new sxh();
        a = sxhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktFollowRequestApproval", sxhVar, 2);
        zlbVar.l("followed_at", false);
        zlbVar.l("user", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ocg.a, mei.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        oei oeiVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                oeiVar = (oei) h13VarC.s(i9eVar, 1, mei.a, oeiVar);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new uxh(i, strO, oeiVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        uxh uxhVar = (uxh) obj;
        uxhVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.w(i9eVar, 0, uxhVar.a);
        i13VarC.o(i9eVar, 1, mei.a, uxhVar.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
