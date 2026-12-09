package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nt7 implements sv5 {
    public static final nt7 a;
    private static final i9e descriptor;

    static {
        nt7 nt7Var = new nt7();
        a = nt7Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.LikedListWrapper", nt7Var, 3);
        zlbVar.l("liked_at", false);
        zlbVar.l("type", false);
        zlbVar.l("list", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, ocgVar, lzh.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        String strO2 = null;
        nzh nzhVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                strO2 = h13VarC.o(i9eVar, 1);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                nzhVar = (nzh) h13VarC.s(i9eVar, 2, lzh.a, nzhVar);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new pt7(i, strO, strO2, nzhVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        pt7 pt7Var = (pt7) obj;
        pt7Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.w(i9eVar, 0, pt7Var.a);
        i13VarC.w(i9eVar, 1, pt7Var.b);
        i13VarC.o(i9eVar, 2, lzh.a, pt7Var.c);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
