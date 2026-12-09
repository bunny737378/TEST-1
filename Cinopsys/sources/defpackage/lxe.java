package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lxe extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ Integer B;
    public final /* synthetic */ e4a C;
    public e4a w;
    public boolean x;
    public final /* synthetic */ v2 y;
    public final /* synthetic */ tdb z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lxe(v2 v2Var, tdb tdbVar, boolean z, Integer num, e4a e4aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = v2Var;
        this.z = tdbVar;
        this.A = z;
        this.B = num;
        this.C = e4aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((lxe) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new lxe(this.y, this.z, this.A, this.B, this.C, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        e4a e4aVar;
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            ay3 ay3Var = xc4.a;
            rzd rzdVar = new rzd(this.y, this.z, this.A, this.B, (ja3) null);
            e4a e4aVar2 = this.C;
            this.w = e4aVar2;
            this.x = true;
            obj = i53.T(ay3Var, rzdVar, this);
            jc3 jc3Var = jc3.q;
            if (obj == jc3Var) {
                return jc3Var;
            }
            e4aVar = e4aVar2;
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            e4aVar = this.w;
            d26.N(obj);
        }
        e4aVar.setValue((Integer) obj);
        return woi.a;
    }
}
