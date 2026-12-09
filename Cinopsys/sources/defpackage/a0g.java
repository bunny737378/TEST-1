package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a0g implements sv5 {
    public static final a0g a;
    private static final i9e descriptor;

    static {
        a0g a0gVar = new a0g();
        a = a0gVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.ui.navigation.SocialListKey", a0gVar, 2);
        zlbVar.l("userSlug", false);
        zlbVar.l("listType", false);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ocg.a, c0g.c[1].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = c0g.c;
        boolean z = true;
        int i = 0;
        String strO = null;
        i0g i0gVar = null;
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
                i0gVar = (i0g) h13VarC.s(i9eVar, 1, (id7) zj7VarArr[1].getValue(), i0gVar);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new c0g(i, strO, i0gVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        c0g c0gVar = (c0g) obj;
        c0gVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = c0g.c;
        i13VarC.w(i9eVar, 0, c0gVar.a);
        i13VarC.o(i9eVar, 1, (id7) zj7VarArr[1].getValue(), c0gVar.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
