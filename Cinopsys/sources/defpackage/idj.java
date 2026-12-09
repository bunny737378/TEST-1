package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class idj implements sv5 {
    public static final idj a;
    private static final i9e descriptor;

    static {
        idj idjVar = new idj();
        a = idjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrCommentInteractions", idjVar, 2);
        zlbVar.l("counter", true);
        zlbVar.l("user", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(edj.a), rn3.C(yej.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        gdj gdjVar = null;
        afj afjVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                gdjVar = (gdj) h13VarC.y(i9eVar, 0, edj.a, gdjVar);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                afjVar = (afj) h13VarC.y(i9eVar, 1, yej.a, afjVar);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new kdj(i, gdjVar, afjVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        kdj kdjVar = (kdj) obj;
        kdjVar.getClass();
        afj afjVar = kdjVar.b;
        gdj gdjVar = kdjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || gdjVar != null) {
            i13VarC.z(i9eVar, 0, edj.a, gdjVar);
        }
        if (i13VarC.f(i9eVar) || afjVar != null) {
            i13VarC.z(i9eVar, 1, yej.a, afjVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
