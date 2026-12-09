package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o9d implements sv5 {
    public static final o9d a;
    private static final i9e descriptor;

    static {
        o9d o9dVar = new o9d();
        a = o9dVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.ReplyCommentRequest", o9dVar, 3);
        zlbVar.l("comment", false);
        zlbVar.l("spoiler", true);
        zlbVar.l("gif", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ocg.a, al1.a, rn3.C(cuh.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        String strO = null;
        euh euhVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                z2 = h13VarC.z(i9eVar, 1);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                euhVar = (euh) h13VarC.y(i9eVar, 2, cuh.a, euhVar);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new q9d(i, strO, z2, euhVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        q9d q9dVar = (q9d) obj;
        q9dVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = q9dVar.a;
        euh euhVar = q9dVar.c;
        boolean z = q9dVar.b;
        i13VarC.w(i9eVar, 0, str);
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 1, z);
        }
        if (i13VarC.f(i9eVar) || euhVar != null) {
            i13VarC.z(i9eVar, 2, cuh.a, euhVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
