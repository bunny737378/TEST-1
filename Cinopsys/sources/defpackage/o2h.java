package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o2h extends ojg implements vt5 {
    public final /* synthetic */ e4a A;
    public final /* synthetic */ c3a B;
    public boolean w;
    public /* synthetic */ mqb x;
    public /* synthetic */ long y;
    public final /* synthetic */ hc3 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2h(hc3 hc3Var, e4a e4aVar, c3a c3aVar, ja3 ja3Var) {
        super(3, ja3Var);
        this.z = hc3Var;
        this.A = e4aVar;
        this.B = c3aVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        long j = ((rma) obj2).a;
        e4a e4aVar = this.A;
        c3a c3aVar = this.B;
        o2h o2hVar = new o2h(this.z, e4aVar, c3aVar, (ja3) obj3);
        o2hVar.x = (mqb) obj;
        o2hVar.y = j;
        return o2hVar.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objE;
        mqb mqbVar = this.x;
        long j = this.y;
        boolean z = this.w;
        hc3 hc3Var = this.z;
        if (!z) {
            d26.N(obj);
            i53.A(hc3Var, null, null, new d0(this.A, j, this.B, (ja3) null, (byte) 5), 3);
            this.x = null;
            this.y = j;
            this.w = true;
            objE = mqbVar.e(this);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            objE = obj;
        }
        i53.A(hc3Var, null, null, new s6c(this.A, ((Boolean) objE).booleanValue(), this.B, (ja3) null, (byte) 4), 3);
        return woi.a;
    }
}
