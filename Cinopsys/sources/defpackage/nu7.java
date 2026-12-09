package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nu7 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ mu7 t;
    public final /* synthetic */ omb u;
    public final /* synthetic */ e4a v;
    public final /* synthetic */ e4a w;

    public /* synthetic */ nu7(mu7 mu7Var, omb ombVar, e4a e4aVar, e4a e4aVar2, byte b) {
        this.q = b;
        this.t = mu7Var;
        this.u = ombVar;
        this.v = e4aVar;
        this.w = e4aVar2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        gt5 gt5Var;
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.w;
        e4a e4aVar2 = this.v;
        omb ombVar = this.u;
        mu7 mu7Var = this.t;
        switch (b) {
            case 0:
                int iIntValue = ((Number) mu7Var.p(Float.valueOf(Float.intBitsToFloat((int) (((rma) obj).a >> 32))), Integer.valueOf((int) (((vjg) ombVar).Q >> 32)))).intValue();
                gt5 gt5Var2 = (gt5) e4aVar2.getValue();
                if (gt5Var2 != null) {
                    Integer num = (Integer) e4aVar.getValue();
                    gt5Var2.j((num == null || iIntValue != num.intValue()) ? Integer.valueOf(iIntValue) : null);
                }
                break;
            default:
                Float f = (Float) obj;
                f.getClass();
                int iIntValue2 = ((Number) mu7Var.p(f, Integer.valueOf((int) (((vjg) ombVar).Q >> 32)))).intValue();
                Integer num2 = (Integer) e4aVar2.getValue();
                if ((num2 == null || iIntValue2 != num2.intValue()) && (gt5Var = (gt5) e4aVar.getValue()) != null) {
                    gt5Var.j(Integer.valueOf(iIntValue2));
                }
                break;
        }
        return woiVar;
    }
}
