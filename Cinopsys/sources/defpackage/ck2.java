package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ck2 implements sv5 {
    public static final ck2 a;
    private static final i9e descriptor;

    static {
        ck2 ck2Var = new ck2();
        a = ck2Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.CollectedEpisodeData", ck2Var, 3);
        zlbVar.l("number", false);
        zlbVar.l("collected_at", true);
        zlbVar.l("metadata", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{y47.a, rn3.C(ocg.a), rn3.C(bl2.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        String str = null;
        dl2 dl2Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                iT = h13VarC.t(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                dl2Var = (dl2) h13VarC.y(i9eVar, 2, bl2.a, dl2Var);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new ek2(i, iT, str, dl2Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ek2 ek2Var = (ek2) obj;
        ek2Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        int i = ek2Var.a;
        dl2 dl2Var = ek2Var.c;
        String str = ek2Var.b;
        i13VarC.v(0, i, i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || dl2Var != null) {
            i13VarC.z(i9eVar, 2, bl2.a, dl2Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
