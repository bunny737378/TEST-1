package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o49 implements sv5 {
    public static final o49 a;
    private static final i9e descriptor;

    static {
        o49 o49Var = new o49();
        a = o49Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistSeasonRef", o49Var, 4);
        zlbVar.l("number", true);
        zlbVar.l("title", true);
        zlbVar.l("ids", true);
        zlbVar.l("show", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(y47.a), rn3.C(ocg.a), rn3.C(xs8.a), rn3.C(t49.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Integer num = null;
        String str = null;
        zs8 zs8Var = null;
        v49 v49Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                num = (Integer) h13VarC.y(i9eVar, 0, y47.a, num);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            } else if (iK == 2) {
                zs8Var = (zs8) h13VarC.y(i9eVar, 2, xs8.a, zs8Var);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                v49Var = (v49) h13VarC.y(i9eVar, 3, t49.a, v49Var);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new q49(i, num, str, zs8Var, v49Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        q49 q49Var = (q49) obj;
        q49Var.getClass();
        v49 v49Var = q49Var.d;
        zs8 zs8Var = q49Var.c;
        String str = q49Var.b;
        Integer num = q49Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 0, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || zs8Var != null) {
            i13VarC.z(i9eVar, 2, xs8.a, zs8Var);
        }
        if (i13VarC.f(i9eVar) || v49Var != null) {
            i13VarC.z(i9eVar, 3, t49.a, v49Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
