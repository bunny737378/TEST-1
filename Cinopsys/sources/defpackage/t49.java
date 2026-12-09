package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t49 implements sv5 {
    public static final t49 a;
    private static final i9e descriptor;

    static {
        t49 t49Var = new t49();
        a = t49Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistShowRef", t49Var, 5);
        zlbVar.l("title", true);
        zlbVar.l("year", true);
        zlbVar.l("runtime", true);
        zlbVar.l("status", true);
        zlbVar.l("ids", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(xs8.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        Integer num = null;
        Integer num2 = null;
        String str2 = null;
        zs8 zs8Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else if (iK == 1) {
                num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num);
                i |= 2;
            } else if (iK == 2) {
                num2 = (Integer) h13VarC.y(i9eVar, 2, y47.a, num2);
                i |= 4;
            } else if (iK == 3) {
                str2 = (String) h13VarC.y(i9eVar, 3, ocg.a, str2);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                zs8Var = (zs8) h13VarC.y(i9eVar, 4, xs8.a, zs8Var);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new v49(i, str, num, num2, str2, zs8Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        v49 v49Var = (v49) obj;
        v49Var.getClass();
        zs8 zs8Var = v49Var.e;
        String str = v49Var.d;
        Integer num = v49Var.c;
        Integer num2 = v49Var.b;
        String str2 = v49Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 1, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 2, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || zs8Var != null) {
            i13VarC.z(i9eVar, 4, xs8.a, zs8Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
