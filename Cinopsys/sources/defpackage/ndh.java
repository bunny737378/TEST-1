package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ndh implements sv5 {
    public static final ndh a;
    private static final i9e descriptor;

    static {
        ndh ndhVar = new ndh();
        a = ndhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.domain.sharecard.TitleSubject.Episode", ndhVar, 3);
        zlbVar.l("season", false);
        zlbVar.l("number", false);
        zlbVar.l("name", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(ocg.a);
        y47 y47Var = y47.a;
        return new id7[]{y47Var, y47Var, id7VarC};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        int iT2 = 0;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                iT = h13VarC.t(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                iT2 = h13VarC.t(i9eVar, 1);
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
        return new pdh(i, iT, iT2, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        pdh pdhVar = (pdh) obj;
        pdhVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        int i = pdhVar.a;
        String str = pdhVar.c;
        i13VarC.v(0, i, i9eVar);
        i13VarC.v(1, pdhVar.b, i9eVar);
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
