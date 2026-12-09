package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pv1 implements sv5 {
    public static final pv1 a;
    private static final i9e descriptor;

    static {
        pv1 pv1Var = new pv1();
        a = pv1Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.CalendarHotItem", pv1Var, 5);
        zlbVar.l("movie", true);
        zlbVar.l("released", true);
        zlbVar.l("show", true);
        zlbVar.l("episode", true);
        zlbVar.l("first_aired", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(j1i.a);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, rn3.C(ocgVar), rn3.C(fai.a), rn3.C(xwh.a), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        l1i l1iVar = null;
        String str = null;
        hai haiVar = null;
        zwh zwhVar = null;
        String str2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                l1iVar = (l1i) h13VarC.y(i9eVar, 0, j1i.a, l1iVar);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            } else if (iK == 2) {
                haiVar = (hai) h13VarC.y(i9eVar, 2, fai.a, haiVar);
                i |= 4;
            } else if (iK == 3) {
                zwhVar = (zwh) h13VarC.y(i9eVar, 3, xwh.a, zwhVar);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                str2 = (String) h13VarC.y(i9eVar, 4, ocg.a, str2);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new rv1(i, l1iVar, str, haiVar, zwhVar, str2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        rv1 rv1Var = (rv1) obj;
        rv1Var.getClass();
        String str = rv1Var.e;
        zwh zwhVar = rv1Var.d;
        hai haiVar = rv1Var.c;
        String str2 = rv1Var.b;
        l1i l1iVar = rv1Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l1iVar != null) {
            i13VarC.z(i9eVar, 0, j1i.a, l1iVar);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || haiVar != null) {
            i13VarC.z(i9eVar, 2, fai.a, haiVar);
        }
        if (i13VarC.f(i9eVar) || zwhVar != null) {
            i13VarC.z(i9eVar, 3, xwh.a, zwhVar);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
