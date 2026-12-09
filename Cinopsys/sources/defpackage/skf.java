package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class skf implements sv5 {
    public static final skf a;
    private static final i9e descriptor;

    static {
        skf skfVar = new skf();
        a = skfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.content.SimklRatingValue", skfVar, 2);
        zlbVar.l("rating", true);
        zlbVar.l("votes", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(te4.a), rn3.C(y47.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Double d = null;
        Integer num = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                d = (Double) h13VarC.y(i9eVar, 0, te4.a, d);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new wkf(i, d, num);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        wkf wkfVar = (wkf) obj;
        wkfVar.getClass();
        Integer num = wkfVar.b;
        Double d = wkfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 0, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 1, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
