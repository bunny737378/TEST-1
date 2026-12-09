package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i82 implements sv5 {
    public static final i82 a;
    private static final i9e descriptor;

    static {
        i82 i82Var = new i82();
        a = i82Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.CheckInResponse", i82Var, 6);
        zlbVar.l("id", false);
        zlbVar.l("watched_at", false);
        zlbVar.l("sharing", true);
        zlbVar.l("movie", true);
        zlbVar.l("episode", true);
        zlbVar.l("show", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{hg8.a, ocg.a, rn3.C(p82.a), rn3.C(j1i.a), rn3.C(xwh.a), rn3.C(fai.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        int i = 0;
        long jE = 0;
        String strO = null;
        r82 r82Var = null;
        l1i l1iVar = null;
        zwh zwhVar = null;
        hai haiVar = null;
        boolean z = true;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    jE = h13VarC.E(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    strO = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    r82Var = (r82) h13VarC.y(i9eVar, 2, p82.a, r82Var);
                    i |= 4;
                    break;
                case 3:
                    l1iVar = (l1i) h13VarC.y(i9eVar, 3, j1i.a, l1iVar);
                    i |= 8;
                    break;
                case 4:
                    zwhVar = (zwh) h13VarC.y(i9eVar, 4, xwh.a, zwhVar);
                    i |= 16;
                    break;
                case 5:
                    haiVar = (hai) h13VarC.y(i9eVar, 5, fai.a, haiVar);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new k82(i, jE, strO, r82Var, l1iVar, zwhVar, haiVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        k82 k82Var = (k82) obj;
        k82Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        long j = k82Var.a;
        hai haiVar = k82Var.f;
        zwh zwhVar = k82Var.e;
        l1i l1iVar = k82Var.d;
        r82 r82Var = k82Var.c;
        i13VarC.j(i9eVar, 0, j);
        i13VarC.w(i9eVar, 1, k82Var.b);
        if (i13VarC.f(i9eVar) || r82Var != null) {
            i13VarC.z(i9eVar, 2, p82.a, r82Var);
        }
        if (i13VarC.f(i9eVar) || l1iVar != null) {
            i13VarC.z(i9eVar, 3, j1i.a, l1iVar);
        }
        if (i13VarC.f(i9eVar) || zwhVar != null) {
            i13VarC.z(i9eVar, 4, xwh.a, zwhVar);
        }
        if (i13VarC.f(i9eVar) || haiVar != null) {
            i13VarC.z(i9eVar, 5, fai.a, haiVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
