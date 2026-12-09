package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class of2 implements vt5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ du7 t;
    public final /* synthetic */ d5g u;

    public /* synthetic */ of2(du7 du7Var, d5g d5gVar) {
        this.t = du7Var;
        this.u = d5gVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        np4 np4Var = np4.q;
        d5g d5gVar = this.u;
        du7 du7Var = this.t;
        ab9 ab9Var = (ab9) obj;
        sa9 sa9Var = (sa9) obj2;
        g63 g63Var = (g63) obj3;
        switch (b) {
            case 0:
                ab9Var.getClass();
                sa9Var.getClass();
                int iR = ul8.R((1.0f - ((Number) d5gVar.getValue()).floatValue()) * ab9Var.N0(8.0f));
                int iR2 = ul8.R((1.0f - ((Number) d5gVar.getValue()).floatValue()) * (ab9Var.N0(8.0f) + du7Var.c(ab9Var)));
                lib libVarI = sa9Var.I(h63.i(iR * (-2), -iR2, g63Var.a));
                return ab9Var.a0(libVarI.q + (iR << 1), libVarI.t + iR2, np4Var, new l5(libVarI, iR, (byte) 3));
            default:
                ab9Var.getClass();
                sa9Var.getClass();
                int iN0 = ab9Var.N0(8.0f) + du7Var.c(ab9Var);
                int iR3 = iN0 - ul8.R((1.0f - ((Number) d5gVar.getValue()).floatValue()) * iN0);
                int iN1 = ab9Var.N0(8.0f);
                int iR4 = iN1 - ul8.R((1.0f - ((Number) d5gVar.getValue()).floatValue()) * iN1);
                lib libVarI2 = sa9Var.I(h63.i(iR4 * (-2), -iR3, g63Var.a));
                return ab9Var.a0(libVarI2.q + (iR4 << 1), libVarI2.t + iR3, np4Var, new l5(libVarI2, iR4, (byte) 2));
        }
    }

    public /* synthetic */ of2(d5g d5gVar, du7 du7Var) {
        this.u = d5gVar;
        this.t = du7Var;
    }
}
