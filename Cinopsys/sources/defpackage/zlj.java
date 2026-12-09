package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zlj implements sv5 {
    public static final zlj a;
    private static final i9e descriptor;

    static {
        zlj zljVar = new zlj();
        a = zljVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrLikedList", zljVar, 2);
        zlbVar.l("list", true);
        zlbVar.l("like_added_at", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(imj.a), rn3.C(ocg.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        kmj kmjVar = null;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                kmjVar = (kmj) h13VarC.y(i9eVar, 0, imj.a, kmjVar);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new bmj(i, kmjVar, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        bmj bmjVar = (bmj) obj;
        bmjVar.getClass();
        String str = bmjVar.b;
        kmj kmjVar = bmjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || kmjVar != null) {
            i13VarC.z(i9eVar, 0, imj.a, kmjVar);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
