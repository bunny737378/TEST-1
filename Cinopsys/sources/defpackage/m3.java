package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class m3 extends ojg implements ut5 {
    public boolean w;
    public /* synthetic */ long x;
    public final /* synthetic */ xqd y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(xqd xqdVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = xqdVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        long j = ((rma) obj).a;
        m3 m3Var = new m3(this.y, (ja3) obj2);
        m3Var.x = j;
        return m3Var.x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        m3 m3Var = new m3(this.y, ja3Var);
        m3Var.x = ((rma) obj).a;
        return m3Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        long j = this.x;
        boolean z = this.w;
        if (z) {
            if (z) {
                d26.N(obj);
                return obj;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        this.x = j;
        this.w = true;
        Object objL = bv3.L(this.y.j0, j, this);
        jc3 jc3Var = jc3.q;
        return objL == jc3Var ? jc3Var : objL;
    }
}
