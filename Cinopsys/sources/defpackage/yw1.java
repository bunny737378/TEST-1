package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yw1 implements sv5 {
    public static final yw1 a;
    private static final i9e descriptor;

    static {
        yw1 yw1Var = new yw1();
        a = yw1Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.CalendarShowItem", yw1Var, 3);
        zlbVar.l("first_aired", false);
        zlbVar.l("episode", false);
        zlbVar.l("show", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ocg.a, xwh.a, fai.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        zwh zwhVar = null;
        hai haiVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                zwhVar = (zwh) h13VarC.s(i9eVar, 1, xwh.a, zwhVar);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                haiVar = (hai) h13VarC.s(i9eVar, 2, fai.a, haiVar);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new ax1(i, strO, zwhVar, haiVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ax1 ax1Var = (ax1) obj;
        ax1Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.w(i9eVar, 0, ax1Var.a);
        i13VarC.o(i9eVar, 1, xwh.a, ax1Var.b);
        i13VarC.o(i9eVar, 2, fai.a, ax1Var.c);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
