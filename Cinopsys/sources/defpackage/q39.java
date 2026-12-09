package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q39 implements sv5 {
    public static final q39 a;
    private static final i9e descriptor;

    static {
        q39 q39Var = new q39();
        a = q39Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistReactionCount", q39Var, 2);
        zlbVar.l("reaction", true);
        zlbVar.l("count", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(ocg.a), y47.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                iT = h13VarC.t(i9eVar, 1);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new s39(i, iT, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        s39 s39Var = (s39) obj;
        s39Var.getClass();
        int i = s39Var.b;
        String str = s39Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(1, i, i9eVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
