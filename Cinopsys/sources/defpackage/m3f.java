package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m3f implements sv5 {
    public static final m3f a;
    private static final i9e descriptor;

    static {
        m3f m3fVar = new m3f();
        a = m3fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklAddToListResponse", m3fVar, 2);
        zlbVar.l("added", true);
        zlbVar.l("not_found", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(g3f.a), rn3.C(lrf.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        i3f i3fVar = null;
        nrf nrfVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                i3fVar = (i3f) h13VarC.y(i9eVar, 0, g3f.a, i3fVar);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                nrfVar = (nrf) h13VarC.y(i9eVar, 1, lrf.a, nrfVar);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new o3f(i, i3fVar, nrfVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        o3f o3fVar = (o3f) obj;
        o3fVar.getClass();
        nrf nrfVar = o3fVar.b;
        i3f i3fVar = o3fVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || i3fVar != null) {
            i13VarC.z(i9eVar, 0, g3f.a, i3fVar);
        }
        if (i13VarC.f(i9eVar) || nrfVar != null) {
            i13VarC.z(i9eVar, 1, lrf.a, nrfVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
