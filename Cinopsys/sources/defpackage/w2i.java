package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w2i implements sv5 {
    public static final w2i a;
    private static final i9e descriptor;

    static {
        w2i w2iVar = new w2i();
        a = w2iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktNotesActivities", w2iVar, 1);
        zlbVar.l("updated_at", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(ocg.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new y2i(i, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        y2i y2iVar = (y2i) obj;
        y2iVar.getClass();
        String str = y2iVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
