package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c3i implements sv5 {
    public static final c3i a;
    private static final i9e descriptor;

    static {
        c3i c3iVar = new c3i();
        a = c3iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktPermissions", c3iVar, 3);
        zlbVar.l("commenting", true);
        zlbVar.l("liking", true);
        zlbVar.l("following", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        al1 al1Var = al1.a;
        return new id7[]{al1Var, al1Var, al1Var};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                z2 = h13VarC.z(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                z3 = h13VarC.z(i9eVar, 1);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                z4 = h13VarC.z(i9eVar, 2);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new e3i(i, z2, z3, z4);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        e3i e3iVar = (e3i) obj;
        e3iVar.getClass();
        boolean z = e3iVar.c;
        boolean z2 = e3iVar.b;
        boolean z3 = e3iVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || !z3) {
            i13VarC.n(i9eVar, 0, z3);
        }
        if (i13VarC.f(i9eVar) || !z2) {
            i13VarC.n(i9eVar, 1, z2);
        }
        if (i13VarC.f(i9eVar) || !z) {
            i13VarC.n(i9eVar, 2, z);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
