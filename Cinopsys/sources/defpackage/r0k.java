package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r0k implements sv5 {
    public static final r0k a;
    private static final i9e descriptor;

    static {
        r0k r0kVar = new r0k();
        a = r0kVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrStats", r0kVar, 3);
        zlbVar.l("tracking_list", true);
        zlbVar.l("comments", true);
        zlbVar.l("lists", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(i3k.a);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, rn3.C(y47Var), rn3.C(y47Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        k3k k3kVar = null;
        Integer num = null;
        Integer num2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                k3kVar = (k3k) h13VarC.y(i9eVar, 0, i3k.a, k3kVar);
                i |= 1;
            } else if (iK == 1) {
                num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                num2 = (Integer) h13VarC.y(i9eVar, 2, y47.a, num2);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new t0k(i, k3kVar, num, num2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        t0k t0kVar = (t0k) obj;
        t0kVar.getClass();
        Integer num = t0kVar.c;
        Integer num2 = t0kVar.b;
        k3k k3kVar = t0kVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || k3kVar != null) {
            i13VarC.z(i9eVar, 0, i3k.a, k3kVar);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 1, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 2, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
