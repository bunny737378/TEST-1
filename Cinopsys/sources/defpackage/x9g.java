package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x9g implements sv5 {
    public static final x9g a;
    private static final i9e descriptor;

    static {
        x9g x9gVar = new x9g();
        a = x9gVar;
        zlb zlbVar = new zlb("sticky_footer", x9gVar, 1);
        zlbVar.l("stack", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{b4g.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        f4g f4gVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                f4gVar = (f4g) h13VarC.s(i9eVar, 0, b4g.a, f4gVar);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new z9g(i, f4gVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        z9g z9gVar = (z9g) obj;
        z9gVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, b4g.a, z9gVar.a);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
