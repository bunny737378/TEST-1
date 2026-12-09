package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class h8d extends qf7 implements gt5 {
    public final /* synthetic */ hc3 t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ l8d v;
    public final /* synthetic */ e4a w;
    public final /* synthetic */ e4a x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h8d(hc3 hc3Var, gt5 gt5Var, l8d l8dVar, e4a e4aVar, e4a e4aVar2) {
        super(1);
        this.t = hc3Var;
        this.u = gt5Var;
        this.v = l8dVar;
        this.w = e4aVar;
        this.x = e4aVar2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        rma rmaVar = (rma) obj;
        long j = rmaVar.a;
        i53.A(this.t, null, null, new oza(this.v, this.w, this.x, null, (byte) 21), 3);
        this.u.j(rmaVar);
        return woi.a;
    }
}
