package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tjj implements sv5 {
    public static final tjj a;
    private static final i9e descriptor;

    static {
        tjj tjjVar = new tjj();
        a = tjjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrFollowAnswer", tjjVar, 2);
        zlbVar.l("ok", true);
        zlbVar.l("following", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        al1 al1Var = al1.a;
        return new id7[]{rn3.C(al1Var), rn3.C(al1Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Boolean bool = null;
        Boolean bool2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                bool = (Boolean) h13VarC.y(i9eVar, 0, al1.a, bool);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                bool2 = (Boolean) h13VarC.y(i9eVar, 1, al1.a, bool2);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new vjj(i, bool, bool2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        vjj vjjVar = (vjj) obj;
        vjjVar.getClass();
        Boolean bool = vjjVar.b;
        Boolean bool2 = vjjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || bool2 != null) {
            i13VarC.z(i9eVar, 0, al1.a, bool2);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 1, al1.a, bool);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
