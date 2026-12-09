package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d72 implements vt5 {
    public final /* synthetic */ float q;
    public final /* synthetic */ float t;

    public /* synthetic */ d72(float f, float f2) {
        this.q = f;
        this.t = f2;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        ab9 ab9Var = (ab9) obj;
        sa9 sa9Var = (sa9) obj2;
        g63 g63Var = (g63) obj3;
        ab9Var.getClass();
        sa9Var.getClass();
        int iN0 = ab9Var.N0(this.q);
        int i = iN0 < 0 ? 0 : iN0;
        int iN1 = ab9Var.N0(this.t);
        int i2 = iN1 >= 0 ? iN1 : 0;
        lib libVarI = sa9Var.I(g63.a(g63Var.a, i, i, 0, 0, 12));
        return ab9Var.a0(i2, libVarI.t, np4.q, new r20(libVarI, i2));
    }
}
