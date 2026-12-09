package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class byc implements sv5 {
    public static final byc a;
    private static final i9e descriptor;

    static {
        byc bycVar = new byc();
        a = bycVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.ReactedCommentItem", bycVar, 3);
        zlbVar.l("reacted_at", false);
        zlbVar.l("reaction", true);
        zlbVar.l("comment", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ocg.a, rn3.C(k7i.a), rn3.C(wth.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        m7i m7iVar = null;
        yth ythVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                m7iVar = (m7i) h13VarC.y(i9eVar, 1, k7i.a, m7iVar);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                ythVar = (yth) h13VarC.y(i9eVar, 2, wth.a, ythVar);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new dyc(i, strO, m7iVar, ythVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        dyc dycVar = (dyc) obj;
        dycVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = dycVar.a;
        yth ythVar = dycVar.c;
        m7i m7iVar = dycVar.b;
        i13VarC.w(i9eVar, 0, str);
        if (i13VarC.f(i9eVar) || m7iVar != null) {
            i13VarC.z(i9eVar, 1, k7i.a, m7iVar);
        }
        if (i13VarC.f(i9eVar) || ythVar != null) {
            i13VarC.z(i9eVar, 2, wth.a, ythVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
