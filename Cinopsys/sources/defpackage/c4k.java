package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c4k implements sv5 {
    public static final c4k a;
    private static final i9e descriptor;

    static {
        c4k c4kVar = new c4k();
        a = c4kVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrUserActivity", c4kVar, 3);
        zlbVar.l("watch_time", true);
        zlbVar.l("level_name", true);
        zlbVar.l("level_percentage", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(g5k.a), rn3.C(ocg.a), rn3.C(y47.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        i5k i5kVar = null;
        String str = null;
        Integer num = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                i5kVar = (i5k) h13VarC.y(i9eVar, 0, g5k.a, i5kVar);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                num = (Integer) h13VarC.y(i9eVar, 2, y47.a, num);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new e4k(i, i5kVar, str, num);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        e4k e4kVar = (e4k) obj;
        e4kVar.getClass();
        Integer num = e4kVar.c;
        String str = e4kVar.b;
        i5k i5kVar = e4kVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || i5kVar != null) {
            i13VarC.z(i9eVar, 0, g5k.a, i5kVar);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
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
