package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lf0 implements sv5 {
    public static final lf0 a;
    private static final i9e descriptor;

    static {
        lf0 lf0Var = new lf0();
        a = lf0Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.ui.navigation.ArtworkPickerKey", lf0Var, 4);
        zlbVar.l("tmdbId", false);
        zlbVar.l("mediaType", false);
        zlbVar.l("initialType", true);
        zlbVar.l("entityBackendId", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = nf0.e;
        return new id7[]{y47.a, zj7VarArr[1].getValue(), zj7VarArr[2].getValue(), rn3.C(ocg.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = nf0.e;
        boolean z = true;
        int i = 0;
        int iT = 0;
        wh9 wh9Var = null;
        dw6 dw6Var = null;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                iT = h13VarC.t(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                wh9Var = (wh9) h13VarC.s(i9eVar, 1, (id7) zj7VarArr[1].getValue(), wh9Var);
                i |= 2;
            } else if (iK == 2) {
                dw6Var = (dw6) h13VarC.s(i9eVar, 2, (id7) zj7VarArr[2].getValue(), dw6Var);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                str = (String) h13VarC.y(i9eVar, 3, ocg.a, str);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new nf0(i, iT, wh9Var, dw6Var, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        nf0 nf0Var = (nf0) obj;
        nf0Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = nf0.e;
        int i = nf0Var.a;
        String str = nf0Var.d;
        dw6 dw6Var = nf0Var.c;
        i13VarC.v(0, i, i9eVar);
        i13VarC.o(i9eVar, 1, (id7) zj7VarArr[1].getValue(), nf0Var.b);
        if (i13VarC.f(i9eVar) || dw6Var != dw6.t) {
            i13VarC.o(i9eVar, 2, (id7) zj7VarArr[2].getValue(), dw6Var);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
