package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qk2 implements sv5 {
    public static final qk2 a;
    private static final i9e descriptor;

    static {
        qk2 qk2Var = new qk2();
        a = qk2Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.CollectedMovieItem", qk2Var, 4);
        zlbVar.l("collected_at", true);
        zlbVar.l("updated_at", true);
        zlbVar.l("movie", false);
        zlbVar.l("metadata", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar), j1i.a, rn3.C(bl2.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        l1i l1iVar = null;
        dl2 dl2Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else if (iK == 1) {
                str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                i |= 2;
            } else if (iK == 2) {
                l1iVar = (l1i) h13VarC.s(i9eVar, 2, j1i.a, l1iVar);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                dl2Var = (dl2) h13VarC.y(i9eVar, 3, bl2.a, dl2Var);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new sk2(i, str, str2, l1iVar, dl2Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        sk2 sk2Var = (sk2) obj;
        sk2Var.getClass();
        String str = sk2Var.b;
        String str2 = sk2Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        j1i j1iVar = j1i.a;
        l1i l1iVar = sk2Var.c;
        dl2 dl2Var = sk2Var.d;
        i13VarC.o(i9eVar, 2, j1iVar, l1iVar);
        if (i13VarC.f(i9eVar) || dl2Var != null) {
            i13VarC.z(i9eVar, 3, bl2.a, dl2Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
