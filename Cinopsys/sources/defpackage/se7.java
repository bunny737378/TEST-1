package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class se7 implements sv5 {
    public static final se7 a;
    private static final i9e descriptor;

    static {
        se7 se7Var = new se7();
        a = se7Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.klipy.KlipyMedia", se7Var, 3);
        zlbVar.l("url", true);
        zlbVar.l("width", true);
        zlbVar.l("height", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(ocg.a);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, rn3.C(y47Var), rn3.C(y47Var)};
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
                num2 = (Integer) h13VarC.y(i9eVar, 2, y47.a, num2);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new ue7(i, num, num2, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ue7 ue7Var = (ue7) obj;
        ue7Var.getClass();
        Integer num = ue7Var.c;
        Integer num2 = ue7Var.b;
        String str = ue7Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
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
