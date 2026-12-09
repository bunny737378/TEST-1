package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class txj implements sv5 {
    public static final txj a;
    private static final i9e descriptor;

    static {
        txj txjVar = new txj();
        a = txjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrRating", txjVar, 3);
        zlbVar.l("rating", true);
        zlbVar.l("votes", true);
        zlbVar.l("distribution", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(te4.a), rn3.C(y47.a), rn3.C((id7) vxj.d[2].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = vxj.d;
        boolean z = true;
        int i = 0;
        Double d = null;
        Integer num = null;
        Map map = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                d = (Double) h13VarC.y(i9eVar, 0, te4.a, d);
                i |= 1;
            } else if (iK == 1) {
                num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                map = (Map) h13VarC.y(i9eVar, 2, (id7) zj7VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new vxj(i, d, num, map);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        vxj vxjVar = (vxj) obj;
        vxjVar.getClass();
        Map map = vxjVar.c;
        Integer num = vxjVar.b;
        Double d = vxjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = vxj.d;
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 0, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 1, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || map != null) {
            i13VarC.z(i9eVar, 2, (id7) zj7VarArr[2].getValue(), map);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
