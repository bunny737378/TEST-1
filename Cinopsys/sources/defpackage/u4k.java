package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u4k implements sv5 {
    public static final u4k a;
    private static final i9e descriptor;

    static {
        u4k u4kVar = new u4k();
        a = u4kVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrUserRef", u4kVar, 4);
        zlbVar.l("id", true);
        zlbVar.l("info", true);
        zlbVar.l("images", true);
        zlbVar.l("plan", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(hg8.a), rn3.C(l4k.a), rn3.C(i4k.a), rn3.C(ocg.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Long l = null;
        n4k n4kVar = null;
        k4k k4kVar = null;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                l = (Long) h13VarC.y(i9eVar, 0, hg8.a, l);
                i |= 1;
            } else if (iK == 1) {
                n4kVar = (n4k) h13VarC.y(i9eVar, 1, l4k.a, n4kVar);
                i |= 2;
            } else if (iK == 2) {
                k4kVar = (k4k) h13VarC.y(i9eVar, 2, i4k.a, k4kVar);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                str = (String) h13VarC.y(i9eVar, 3, ocg.a, str);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new w4k(i, l, n4kVar, k4kVar, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        w4k w4kVar = (w4k) obj;
        w4kVar.getClass();
        String str = w4kVar.d;
        k4k k4kVar = w4kVar.c;
        n4k n4kVar = w4kVar.b;
        Long l = w4kVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || n4kVar != null) {
            i13VarC.z(i9eVar, 1, l4k.a, n4kVar);
        }
        if (i13VarC.f(i9eVar) || k4kVar != null) {
            i13VarC.z(i9eVar, 2, i4k.a, k4kVar);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
