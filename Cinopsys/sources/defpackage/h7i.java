package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h7i implements sv5 {
    public static final h7i a;
    private static final i9e descriptor;

    static {
        h7i h7iVar = new h7i();
        a = h7iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktRatingDistribution", h7iVar, 3);
        zlbVar.l("rating", false);
        zlbVar.l("votes", false);
        zlbVar.l("distribution", false);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{te4.a, y47.a, j7i.d[2].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = j7i.d;
        int i = 0;
        int iT = 0;
        double dB = 0.0d;
        Map map = null;
        boolean z = true;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                dB = h13VarC.B(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                iT = h13VarC.t(i9eVar, 1);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                map = (Map) h13VarC.s(i9eVar, 2, (id7) zj7VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new j7i(i, dB, iT, map);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        j7i j7iVar = (j7i) obj;
        j7iVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = j7i.d;
        i13VarC.q(i9eVar, 0, j7iVar.a);
        i13VarC.v(1, j7iVar.b, i9eVar);
        i13VarC.o(i9eVar, 2, (id7) zj7VarArr[2].getValue(), j7iVar.c);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
