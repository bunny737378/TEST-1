package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class da9 implements sv5 {
    public static final da9 a;
    private static final i9e descriptor;

    static {
        da9 da9Var = new da9();
        a = da9Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistWriteMovie", da9Var, 4);
        zlbVar.l("ids", false);
        zlbVar.l("watched_at", true);
        zlbVar.l("rating", true);
        zlbVar.l("rated_at", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{aa9.a, rn3.C(ocgVar), rn3.C(j39.a), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        ca9 ca9Var = null;
        String str = null;
        Double d = null;
        String str2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                ca9Var = (ca9) h13VarC.s(i9eVar, 0, aa9.a, ca9Var);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            } else if (iK == 2) {
                d = (Double) h13VarC.y(i9eVar, 2, j39.a, d);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                str2 = (String) h13VarC.y(i9eVar, 3, ocg.a, str2);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new fa9(i, ca9Var, str, d, str2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        fa9 fa9Var = (fa9) obj;
        fa9Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        aa9 aa9Var = aa9.a;
        ca9 ca9Var = fa9Var.a;
        String str = fa9Var.d;
        Double d = fa9Var.c;
        String str2 = fa9Var.b;
        i13VarC.o(i9eVar, 0, aa9Var, ca9Var);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 2, j39.a, d);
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
