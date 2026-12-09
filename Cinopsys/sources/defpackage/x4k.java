package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x4k implements sv5 {
    public static final x4k a;
    private static final i9e descriptor;

    static {
        x4k x4kVar = new x4k();
        a = x4kVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrUserStats", x4kVar, 4);
        zlbVar.l("watching", true);
        zlbVar.l("following", true);
        zlbVar.l("followers", true);
        zlbVar.l("ratings", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        return new id7[]{rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var)};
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
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                num4 = (Integer) h13VarC.y(i9eVar, 3, y47.a, num4);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new z4k(i, num, num2, num3, num4);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        z4k z4kVar = (z4k) obj;
        z4kVar.getClass();
        Integer num = z4kVar.d;
        Integer num2 = z4kVar.c;
        Integer num3 = z4kVar.b;
        Integer num4 = z4kVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 0, y47.a, num4);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 1, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 2, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 3, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
