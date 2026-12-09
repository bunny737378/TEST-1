package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pe7 implements sv5 {
    public static final pe7 a;
    private static final i9e descriptor;

    static {
        pe7 pe7Var = new pe7();
        a = pe7Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.klipy.KlipyGifFormats", pe7Var, 2);
        zlbVar.l("gif", true);
        zlbVar.l("webp", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        se7 se7Var = se7.a;
        return new id7[]{rn3.C(se7Var), rn3.C(se7Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        ue7 ue7Var = null;
        ue7 ue7Var2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                ue7Var = (ue7) h13VarC.y(i9eVar, 0, se7.a, ue7Var);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                ue7Var2 = (ue7) h13VarC.y(i9eVar, 1, se7.a, ue7Var2);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new re7(i, ue7Var, ue7Var2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        re7 re7Var = (re7) obj;
        re7Var.getClass();
        ue7 ue7Var = re7Var.b;
        ue7 ue7Var2 = re7Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || ue7Var2 != null) {
            i13VarC.z(i9eVar, 0, se7.a, ue7Var2);
        }
        if (i13VarC.f(i9eVar) || ue7Var != null) {
            i13VarC.z(i9eVar, 1, se7.a, ue7Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
