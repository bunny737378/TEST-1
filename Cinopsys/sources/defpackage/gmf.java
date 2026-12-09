package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gmf implements sv5 {
    public static final gmf a;
    private static final i9e descriptor;

    static {
        gmf gmfVar = new gmf();
        a = gmfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklScrobbleStopRequest", gmfVar, 4);
        zlbVar.l("movie", true);
        zlbVar.l("show", true);
        zlbVar.l("episode", true);
        zlbVar.l("progress", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        b6f b6fVar = b6f.a;
        return new id7[]{rn3.C(b6fVar), rn3.C(b6fVar), rn3.C(v5f.a), te4.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        int i = 0;
        d6f d6fVar = null;
        d6f d6fVar2 = null;
        x5f x5fVar = null;
        double dB = 0.0d;
        boolean z = true;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                d6fVar = (d6f) h13VarC.y(i9eVar, 0, b6f.a, d6fVar);
                i |= 1;
            } else if (iK == 1) {
                d6fVar2 = (d6f) h13VarC.y(i9eVar, 1, b6f.a, d6fVar2);
                i |= 2;
            } else if (iK == 2) {
                x5fVar = (x5f) h13VarC.y(i9eVar, 2, v5f.a, x5fVar);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                dB = h13VarC.B(i9eVar, 3);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new imf(i, d6fVar, d6fVar2, x5fVar, dB);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        imf imfVar = (imf) obj;
        imfVar.getClass();
        double d = imfVar.d;
        x5f x5fVar = imfVar.c;
        d6f d6fVar = imfVar.b;
        d6f d6fVar2 = imfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || d6fVar2 != null) {
            i13VarC.z(i9eVar, 0, b6f.a, d6fVar2);
        }
        if (i13VarC.f(i9eVar) || d6fVar != null) {
            i13VarC.z(i9eVar, 1, b6f.a, d6fVar);
        }
        if (i13VarC.f(i9eVar) || x5fVar != null) {
            i13VarC.z(i9eVar, 2, v5f.a, x5fVar);
        }
        if (i13VarC.f(i9eVar) || Double.compare(d, 0.0d) != 0) {
            i13VarC.q(i9eVar, 3, d);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
