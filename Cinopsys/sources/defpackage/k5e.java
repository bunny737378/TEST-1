package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k5e extends ojg implements gt5 {
    public final /* synthetic */ qgi A;
    public final /* synthetic */ float B;
    public boolean w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ o5e z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5e(Object obj, Object obj2, o5e o5eVar, qgi qgiVar, float f, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = obj;
        this.y = obj2;
        this.z = o5eVar;
        this.A = qgiVar;
        this.B = f;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((k5e) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new k5e(this.x, this.y, this.z, this.A, this.B, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            jxa jxaVar = new jxa(this.x, this.y, this.z, this.A, this.B, null);
            this.w = true;
            Object objQ = bv3.q(this, jxaVar);
            jc3 jc3Var = jc3.q;
            if (objQ == jc3Var) {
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
