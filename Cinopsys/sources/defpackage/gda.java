package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gda implements sv5 {
    public static final gda a;
    private static final i9e descriptor;

    static {
        gda gdaVar = new gda();
        a = gdaVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.NoteAttachedTo", gdaVar, 2);
        zlbVar.l("type", false);
        zlbVar.l("id", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ocg.a, rn3.C(hg8.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        Long l = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                l = (Long) h13VarC.y(i9eVar, 1, hg8.a, l);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new ida(i, l, strO);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ida idaVar = (ida) obj;
        idaVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = idaVar.a;
        Long l = idaVar.b;
        i13VarC.w(i9eVar, 0, str);
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 1, hg8.a, l);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
