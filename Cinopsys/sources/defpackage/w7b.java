package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w7b implements sv5 {
    public static final w7b a;
    private static final i9e descriptor;

    static {
        w7b w7bVar = new w7b();
        a = w7bVar;
        zlb zlbVar = new zlb("animation", w7bVar, 3);
        zlbVar.l("type", false);
        zlbVar.l("ms_delay", false);
        zlbVar.l("ms_duration", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        return new id7[]{e30.e, y47Var, y47Var};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        int iT2 = 0;
        y7b y7bVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                y7bVar = (y7b) h13VarC.s(i9eVar, 0, e30.e, y7bVar);
                i |= 1;
            } else if (iK == 1) {
                iT = h13VarC.t(i9eVar, 1);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                iT2 = h13VarC.t(i9eVar, 2);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new a8b(i, y7bVar, iT, iT2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        a8b a8bVar = (a8b) obj;
        a8bVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, e30.e, a8bVar.a);
        i13VarC.v(1, a8bVar.b, i9eVar);
        i13VarC.v(2, a8bVar.c, i9eVar);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
