package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b7d implements sv5 {
    public static final b7d a;
    private static final i9e descriptor;

    static {
        b7d b7dVar = new b7d();
        a = b7dVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.database.entity.ReorderListPayload", b7dVar, 1);
        zlbVar.l("listLocalId", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ocg.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                strO = h13VarC.o(i9eVar, 0);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new d7d(i, strO);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        d7d d7dVar = (d7d) obj;
        d7dVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.w(i9eVar, 0, d7dVar.a);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
