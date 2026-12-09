package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pu6 extends ojg implements ut5 {
    public boolean w;
    public final /* synthetic */ yz x;
    public final /* synthetic */ long y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu6(yz yzVar, long j, long j2, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = yzVar;
        this.y = j;
        this.z = j2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((pu6) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new pu6(this.x, this.y, this.z, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            rma rmaVar = new rma(this.y);
            x3g x3gVarE0 = ayc.e0(0.8f, 400.0f, null, 4);
            rma rmaVar2 = new rma(this.z);
            this.w = true;
            Object objA = yz.a(this.x, rmaVar, x3gVarE0, rmaVar2, null, this, 8);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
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
