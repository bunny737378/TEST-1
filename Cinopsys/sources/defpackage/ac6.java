package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ac6 implements sv5 {
    public static final ac6 a;
    private static final i9e descriptor;

    static {
        ac6 ac6Var = new ac6();
        a = ac6Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.HiddenCounts", ac6Var, 3);
        zlbVar.l("movies", true);
        zlbVar.l("shows", true);
        zlbVar.l("seasons", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        return new id7[]{y47Var, y47Var, y47Var};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        int iT2 = 0;
        int iT3 = 0;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                iT = h13VarC.t(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                iT2 = h13VarC.t(i9eVar, 1);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                iT3 = h13VarC.t(i9eVar, 2);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new cc6(i, iT, iT2, iT3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        cc6 cc6Var = (cc6) obj;
        cc6Var.getClass();
        int i = cc6Var.c;
        int i2 = cc6Var.b;
        int i3 = cc6Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || i3 != 0) {
            i13VarC.v(0, i3, i9eVar);
        }
        if (i13VarC.f(i9eVar) || i2 != 0) {
            i13VarC.v(1, i2, i9eVar);
        }
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(2, i, i9eVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
