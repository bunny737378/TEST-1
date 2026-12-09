package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i3k implements sv5 {
    public static final i3k a;
    private static final i9e descriptor;

    static {
        i3k i3kVar = new i3k();
        a = i3kVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrTrackingCounts", i3kVar, 5);
        zlbVar.l("watching", true);
        zlbVar.l("planning", true);
        zlbVar.l("watched", true);
        zlbVar.l("dropped", true);
        zlbVar.l("paused", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        return new id7[]{rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Integer num = null;
        Integer num2 = null;
        Integer num3 = null;
        Integer num4 = null;
        Integer num5 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                num = (Integer) h13VarC.y(i9eVar, 0, y47.a, num);
                i |= 1;
            } else if (iK == 1) {
                num2 = (Integer) h13VarC.y(i9eVar, 1, y47.a, num2);
                i |= 2;
            } else if (iK == 2) {
                num3 = (Integer) h13VarC.y(i9eVar, 2, y47.a, num3);
                i |= 4;
            } else if (iK == 3) {
                num4 = (Integer) h13VarC.y(i9eVar, 3, y47.a, num4);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                num5 = (Integer) h13VarC.y(i9eVar, 4, y47.a, num5);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new k3k(i, num, num2, num3, num4, num5);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        k3k k3kVar = (k3k) obj;
        k3kVar.getClass();
        Integer num = k3kVar.e;
        Integer num2 = k3kVar.d;
        Integer num3 = k3kVar.c;
        Integer num4 = k3kVar.b;
        Integer num5 = k3kVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || num5 != null) {
            i13VarC.z(i9eVar, 0, y47.a, num5);
        }
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 1, y47.a, num4);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 2, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 3, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 4, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
