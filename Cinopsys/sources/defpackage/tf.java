package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tf implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ et5 u;

    public /* synthetic */ tf(et5 et5Var, et5 et5Var2, byte b) {
        this.q = b;
        this.t = et5Var;
        this.u = et5Var2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        et5 et5Var = this.u;
        et5 et5Var2 = this.t;
        xcd xcdVar = (xcd) obj;
        switch (b) {
            case 0:
                xcdVar.getClass();
                xcdVar.c(((Number) et5Var2.b()).floatValue());
                float fFloatValue = 1.0f - (((Number) et5Var.b()).floatValue() * 0.18f);
                xcdVar.o(fFloatValue);
                xcdVar.p(fFloatValue);
                break;
            case 1:
                xcdVar.getClass();
                float fFloatValue2 = ((Number) et5Var.b()).floatValue() * (1.0f - (((Number) et5Var2.b()).floatValue() * 0.08f));
                xcdVar.o(fFloatValue2);
                xcdVar.p(fFloatValue2);
                xcdVar.c(1.0f - (((Number) et5Var2.b()).floatValue() * 0.5f));
                break;
            default:
                xcdVar.getClass();
                xcdVar.c(((Number) et5Var2.b()).floatValue());
                xcdVar.o((((Number) et5Var.b()).floatValue() * 0.05f) + 1.0f);
                xcdVar.p(xcdVar.t);
                break;
        }
        return woiVar;
    }
}
