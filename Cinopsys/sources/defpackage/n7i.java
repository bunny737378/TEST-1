package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n7i implements sv5 {
    public static final n7i a;
    private static final i9e descriptor;

    static {
        n7i n7iVar = new n7i();
        a = n7iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktReactionSummary", n7iVar, 3);
        zlbVar.l("reaction_count", true);
        zlbVar.l("user_count", true);
        zlbVar.l("distribution", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = p7i.d;
        y47 y47Var = y47.a;
        return new id7[]{y47Var, y47Var, zj7VarArr[2].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = p7i.d;
        boolean z = true;
        int i = 0;
        int iT = 0;
        int iT2 = 0;
        Map map = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                iT = h13VarC.t(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                iT2 = h13VarC.t(i9eVar, 1);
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
        return new p7i(i, iT, iT2, map);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        p7i p7iVar = (p7i) obj;
        p7iVar.getClass();
        Map map = p7iVar.c;
        int i = p7iVar.b;
        int i2 = p7iVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = p7i.d;
        if (i13VarC.f(i9eVar) || i2 != 0) {
            i13VarC.v(0, i2, i9eVar);
        }
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(1, i, i9eVar);
        }
        if (i13VarC.f(i9eVar) || !e77.i(map, np4.q)) {
            i13VarC.o(i9eVar, 2, (id7) zj7VarArr[2].getValue(), map);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
