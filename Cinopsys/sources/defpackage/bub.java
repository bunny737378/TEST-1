package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bub extends ojg implements ut5 {
    public final /* synthetic */ float A;
    public boolean w;
    public final /* synthetic */ n1d x;
    public final /* synthetic */ long y;
    public final /* synthetic */ eu0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bub(n1d n1dVar, long j, eu0 eu0Var, float f, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = n1dVar;
        this.y = j;
        this.z = eu0Var;
        this.A = f;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((bub) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new bub(this.x, this.y, this.z, this.A, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            long j = this.x.q;
            eu0 eu0Var = this.z;
            if (hz1.x0(j, this.y, eu0Var.f, this.A)) {
                eu0Var.e(false);
            } else {
                yz yzVar = eu0Var.e;
                rma rmaVar = new rma(0L);
                x3g x3gVarE0 = ayc.e0(0.8f, 400.0f, null, 4);
                rma rmaVar2 = new rma(this.y);
                this.w = true;
                Object objA = yz.a(yzVar, rmaVar, x3gVarE0, rmaVar2, null, this, 8);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
