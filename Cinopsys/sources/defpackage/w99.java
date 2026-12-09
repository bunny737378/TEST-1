package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w99 implements sv5 {
    public static final w99 a;
    private static final i9e descriptor;

    static {
        w99 w99Var = new w99();
        a = w99Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistWriteError", w99Var, 3);
        zlbVar.l("type", true);
        zlbVar.l("ids", true);
        zlbVar.l("error", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ab7.a), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        wa7 wa7Var = null;
        String str2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else if (iK == 1) {
                wa7Var = (wa7) h13VarC.y(i9eVar, 1, ab7.a, wa7Var);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new y99(i, str, wa7Var, str2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        y99 y99Var = (y99) obj;
        y99Var.getClass();
        String str = y99Var.c;
        wa7 wa7Var = y99Var.b;
        String str2 = y99Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || wa7Var != null) {
            i13VarC.z(i9eVar, 1, ab7.a, wa7Var);
        }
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
