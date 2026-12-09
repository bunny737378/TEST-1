package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wqe extends ojg implements vt5 {
    public final /* synthetic */ qm1 A;
    public final /* synthetic */ xqe B;
    public final /* synthetic */ float C;
    public l1d w;
    public boolean x;
    public /* synthetic */ ir y;
    public final /* synthetic */ l1d z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wqe(l1d l1dVar, qm1 qm1Var, xqe xqeVar, float f, ja3 ja3Var) {
        super(3, ja3Var);
        this.z = l1dVar;
        this.A = qm1Var;
        this.B = xqeVar;
        this.C = f;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        xqe xqeVar = this.B;
        float f = this.C;
        wqe wqeVar = new wqe(this.z, this.A, xqeVar, f, (ja3) obj3);
        wqeVar.y = (ir) obj;
        return wqeVar.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        l1d l1dVar;
        ir irVar = this.y;
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            ar arVar = new ar(this.B, irVar, (byte) 2);
            this.y = null;
            l1d l1dVar2 = this.z;
            this.w = l1dVar2;
            this.x = true;
            obj = this.A.a(arVar, this.C, this);
            jc3 jc3Var = jc3.q;
            if (obj == jc3Var) {
                return jc3Var;
            }
            l1dVar = l1dVar2;
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l1dVar = this.w;
            d26.N(obj);
        }
        l1dVar.q = ((Number) obj).floatValue();
        return woi.a;
    }
}
