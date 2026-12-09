package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class usf implements sv5 {
    public static final usf a;
    private static final i9e descriptor;

    static {
        usf usfVar = new usf();
        a = usfVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.properties.Size", usfVar, 2);
        zlbVar.l("width", false);
        zlbVar.l("height", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        rtf rtfVar = rtf.f;
        return new id7[]{rtfVar, rtfVar};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        qtf qtfVar = null;
        qtf qtfVar2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                qtfVar = (qtf) h13VarC.s(i9eVar, 0, rtf.f, qtfVar);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                qtfVar2 = (qtf) h13VarC.s(i9eVar, 1, rtf.f, qtfVar2);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new xsf(i, qtfVar, qtfVar2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        xsf xsfVar = (xsf) obj;
        xsfVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        rtf rtfVar = rtf.f;
        i13VarC.o(i9eVar, 0, rtfVar, xsfVar.a);
        i13VarC.o(i9eVar, 1, rtfVar, xsfVar.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
