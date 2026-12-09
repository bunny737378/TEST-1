package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m01 implements gt5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ et5 u;

    public /* synthetic */ m01(et5 et5Var, gt5 gt5Var) {
        this.u = et5Var;
        this.t = gt5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        et5 et5Var = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                float fFloatValue = ((Number) et5Var.b()).floatValue();
                int i = r01.i(fFloatValue);
                xcdVar.w(tl8.w(xcdVar.K.b() * ((cf4) gt5Var.j(Integer.valueOf(i))).q, xcdVar.K.b() * ((cf4) gt5Var.j(Integer.valueOf((i + 1) % r01.a.size()))).q, r01.j(fFloatValue)) - ((xcdVar.K.b() * 8.0f) / 2.0f));
                break;
            default:
                gt5Var.j(new qwd(((Double) obj).doubleValue()));
                et5Var.b();
                break;
        }
        return woiVar;
    }

    public /* synthetic */ m01(gt5 gt5Var, et5 et5Var) {
        this.t = gt5Var;
        this.u = et5Var;
    }
}
