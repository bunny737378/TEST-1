package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g12 implements sv5 {
    public static final g12 a;
    private static final i9e descriptor;

    static {
        g12 g12Var = new g12();
        a = g12Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.ui.navigation.CastCrewKey", g12Var, 3);
        zlbVar.l("title", true);
        zlbVar.l("tmdbId", true);
        zlbVar.l("mediaType", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ocg.a, rn3.C(y47.a), rn3.C((id7) i12.d[2].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = i12.d;
        boolean z = true;
        int i = 0;
        String strO = null;
        Integer num = null;
        wh9 wh9Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                wh9Var = (wh9) h13VarC.y(i9eVar, 2, (id7) zj7VarArr[2].getValue(), wh9Var);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new i12(i, strO, num, wh9Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        i12 i12Var = (i12) obj;
        i12Var.getClass();
        wh9 wh9Var = i12Var.c;
        Integer num = i12Var.b;
        String str = i12Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = i12.d;
        if (i13VarC.f(i9eVar) || !e77.i(str, "")) {
            i13VarC.w(i9eVar, 0, str);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 1, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || wh9Var != null) {
            i13VarC.z(i9eVar, 2, (id7) zj7VarArr[2].getValue(), wh9Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
