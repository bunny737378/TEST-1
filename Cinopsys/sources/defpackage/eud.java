package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eud implements sv5 {
    public static final eud a;
    private static final i9e descriptor;

    static {
        eud eudVar = new eud();
        a = eudVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.ui.navigation.SeasonCommentsKey", eudVar, 3);
        zlbVar.l("showBackendId", false);
        zlbVar.l("seasonNumber", false);
        zlbVar.l("title", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, y47.a, rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        String strO = null;
        String str = null;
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
                str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new gud(i, iT, strO, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        gud gudVar = (gud) obj;
        gudVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = gudVar.a;
        String str2 = gudVar.c;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.v(1, gudVar.b, i9eVar);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
