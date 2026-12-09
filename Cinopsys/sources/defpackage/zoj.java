package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zoj implements sv5 {
    public static final zoj a;
    private static final i9e descriptor;

    static {
        zoj zojVar = new zoj();
        a = zojVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrListPermissions", zojVar, 2);
        zlbVar.l("is_owner", true);
        zlbVar.l("is_collaborator", true);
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
        return new bpj(i, bool, bool2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        bpj bpjVar = (bpj) obj;
        bpjVar.getClass();
        Boolean bool = bpjVar.b;
        Boolean bool2 = bpjVar.a;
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
