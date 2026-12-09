package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class dh4 extends qf7 implements gt5 {
    public final /* synthetic */ byte t = 0;
    public final /* synthetic */ e4a u;
    public final /* synthetic */ hc3 v;
    public final /* synthetic */ e4a w;
    public final /* synthetic */ qt5 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dh4(et5 et5Var, e4a e4aVar, e4a e4aVar2, hc3 hc3Var) {
        super(1);
        this.x = et5Var;
        this.u = e4aVar;
        this.w = e4aVar2;
        this.v = hc3Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.t;
        qt5 qt5Var = this.x;
        hc3 hc3Var = this.v;
        e4a e4aVar = this.w;
        e4a e4aVar2 = this.u;
        switch (b) {
            case 0:
                ((kd4) obj).getClass();
                return new ch4((et5) qt5Var, e4aVar2, e4aVar, hc3Var);
            default:
                rma rmaVar = (rma) obj;
                long j = rmaVar.a;
                e4aVar2.setValue(Boolean.TRUE);
                sg4 sg4Var = new sg4();
                i53.A(hc3Var, null, null, new bh4(sg4Var, null, (byte) 1), 3);
                e4aVar.setValue(sg4Var);
                ((gt5) qt5Var).j(rmaVar);
                return woi.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dh4(gt5 gt5Var, e4a e4aVar, hc3 hc3Var, e4a e4aVar2) {
        super(1);
        this.x = gt5Var;
        this.u = e4aVar;
        this.v = hc3Var;
        this.w = e4aVar2;
    }
}
