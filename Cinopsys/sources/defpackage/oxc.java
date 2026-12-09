package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class oxc implements sv5 {
    public static final oxc a;
    private static final i9e descriptor;

    static {
        oxc oxcVar = new oxc();
        a = oxcVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.RatingsStats", oxcVar, 2);
        zlbVar.l("total", true);
        zlbVar.l("distribution", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{y47.a, rn3.C((id7) qxc.c[1].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = qxc.c;
        boolean z = true;
        int i = 0;
        int iT = 0;
        Map map = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                iT = h13VarC.t(i9eVar, 0);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                map = (Map) h13VarC.y(i9eVar, 1, (id7) zj7VarArr[1].getValue(), map);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new qxc(i, iT, map);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        qxc qxcVar = (qxc) obj;
        qxcVar.getClass();
        Map map = qxcVar.b;
        int i = qxcVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = qxc.c;
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(0, i, i9eVar);
        }
        if (i13VarC.f(i9eVar) || map != null) {
            i13VarC.z(i9eVar, 1, (id7) zj7VarArr[1].getValue(), map);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
