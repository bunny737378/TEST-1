package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qoj implements sv5 {
    public static final qoj a;
    private static final i9e descriptor;

    static {
        qoj qojVar = new qoj();
        a = qojVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrListOwner", qojVar, 3);
        zlbVar.l("id", true);
        zlbVar.l("info", true);
        zlbVar.l("images", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(hg8.a), rn3.C(woj.a), rn3.C(toj.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Long l = null;
        yoj yojVar = null;
        voj vojVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                l = (Long) h13VarC.y(i9eVar, 0, hg8.a, l);
                i |= 1;
            } else if (iK == 1) {
                yojVar = (yoj) h13VarC.y(i9eVar, 1, woj.a, yojVar);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                vojVar = (voj) h13VarC.y(i9eVar, 2, toj.a, vojVar);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new soj(i, l, yojVar, vojVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        soj sojVar = (soj) obj;
        sojVar.getClass();
        voj vojVar = sojVar.c;
        yoj yojVar = sojVar.b;
        Long l = sojVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || yojVar != null) {
            i13VarC.z(i9eVar, 1, woj.a, yojVar);
        }
        if (i13VarC.f(i9eVar) || vojVar != null) {
            i13VarC.z(i9eVar, 2, toj.a, vojVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
