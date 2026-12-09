package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rm2 implements sv5 {
    public static final rm2 a;
    private static final i9e descriptor;

    static {
        rm2 rm2Var = new rm2();
        a = rm2Var;
        zlb zlbVar = new zlb("hex", rm2Var, 1);
        zlbVar.l("value", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{oed.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iIntValue = 0;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                iIntValue = ((Number) h13VarC.s(i9eVar, 0, oed.a, Integer.valueOf(iIntValue))).intValue();
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new tm2(i, iIntValue);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        tm2 tm2Var = (tm2) obj;
        tm2Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, oed.a, Integer.valueOf(tm2Var.a));
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
