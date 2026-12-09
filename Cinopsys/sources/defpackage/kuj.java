package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kuj implements sv5 {
    public static final kuj a;
    private static final i9e descriptor;

    static {
        kuj kujVar = new kuj();
        a = kujVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.api.service.WetrakrPlaying", kujVar, 6);
        zlbVar.l("status", true);
        zlbVar.l("target", true);
        zlbVar.l("progress_percent", true);
        zlbVar.l("runtime_seconds", true);
        zlbVar.l("media", true);
        zlbVar.l("episode", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(te4.a), rn3.C(hg8.a), rn3.C(quj.a), rn3.C(nuj.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        Double d = null;
        Long l = null;
        suj sujVar = null;
        puj pujVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                    i |= 1;
                    break;
                case 1:
                    str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                    i |= 2;
                    break;
                case 2:
                    d = (Double) h13VarC.y(i9eVar, 2, te4.a, d);
                    i |= 4;
                    break;
                case 3:
                    l = (Long) h13VarC.y(i9eVar, 3, hg8.a, l);
                    i |= 8;
                    break;
                case 4:
                    sujVar = (suj) h13VarC.y(i9eVar, 4, quj.a, sujVar);
                    i |= 16;
                    break;
                case 5:
                    pujVar = (puj) h13VarC.y(i9eVar, 5, nuj.a, pujVar);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new muj(i, str, str2, d, l, sujVar, pujVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        muj mujVar = (muj) obj;
        mujVar.getClass();
        puj pujVar = mujVar.f;
        suj sujVar = mujVar.e;
        Long l = mujVar.d;
        Double d = mujVar.c;
        String str = mujVar.b;
        String str2 = mujVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 2, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 3, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || sujVar != null) {
            i13VarC.z(i9eVar, 4, quj.a, sujVar);
        }
        if (i13VarC.f(i9eVar) || pujVar != null) {
            i13VarC.z(i9eVar, 5, nuj.a, pujVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
