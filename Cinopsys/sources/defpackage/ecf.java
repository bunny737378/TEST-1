package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ecf implements sv5 {
    public static final ecf a;
    private static final i9e descriptor;

    static {
        ecf ecfVar = new ecf();
        a = ecfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.SimklListItemWrite", ecfVar, 2);
        zlbVar.l("ids", false);
        zlbVar.l("user_position", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{irf.a, rn3.C(y47.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        krf krfVar = null;
        Integer num = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                krfVar = (krf) h13VarC.s(i9eVar, 0, irf.a, krfVar);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new gcf(i, krfVar, num);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        gcf gcfVar = (gcf) obj;
        gcfVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        irf irfVar = irf.a;
        krf krfVar = gcfVar.a;
        Integer num = gcfVar.b;
        i13VarC.o(i9eVar, 0, irfVar, krfVar);
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 1, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
