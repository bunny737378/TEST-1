package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o45 implements sv5 {
    public static final o45 a;
    private static final i9e descriptor;

    static {
        o45 o45Var = new o45();
        a = o45Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.FavouriteListMeta", o45Var, 2);
        zlbVar.l("updated_at", true);
        zlbVar.l("item_count", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(ocg.a), rn3.C(y47.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        Integer num = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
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
        return new q45(i, str, num);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        q45 q45Var = (q45) obj;
        q45Var.getClass();
        Integer num = q45Var.b;
        String str = q45Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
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
