package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f4f implements sv5 {
    public static final f4f a;
    private static final i9e descriptor;

    static {
        f4f f4fVar = new f4f();
        a = f4fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.SimklApiError", f4fVar, 3);
        zlbVar.l("error", true);
        zlbVar.l("code", true);
        zlbVar.l("message", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(y47.a), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        Integer num = null;
        String str2 = null;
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
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new h4f(i, num, str, str2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        h4f h4fVar = (h4f) obj;
        h4fVar.getClass();
        String str = h4fVar.c;
        Integer num = h4fVar.b;
        String str2 = h4fVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 1, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
