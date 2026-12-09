package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p82 implements sv5 {
    public static final p82 a;
    private static final i9e descriptor;

    static {
        p82 p82Var = new p82();
        a = p82Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.CheckInSharing", p82Var, 3);
        zlbVar.l("twitter", true);
        zlbVar.l("mastodon", true);
        zlbVar.l("tumblr", true);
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
        return new r82(i, z2, z3, z4);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        r82 r82Var = (r82) obj;
        r82Var.getClass();
        boolean z = r82Var.c;
        boolean z2 = r82Var.b;
        boolean z3 = r82Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || z3) {
            i13VarC.n(i9eVar, 0, z3);
        }
        if (i13VarC.f(i9eVar) || z2) {
            i13VarC.n(i9eVar, 1, z2);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 2, z);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
