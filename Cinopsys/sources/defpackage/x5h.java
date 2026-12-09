package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x5h extends ojg implements ut5 {
    public final /* synthetic */ float A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ boolean C;
    public boolean w;
    public final /* synthetic */ b1d x;
    public final /* synthetic */ yz y;
    public final /* synthetic */ lqd z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5h(b1d b1dVar, yz yzVar, lqd lqdVar, float f, boolean z, boolean z2, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = b1dVar;
        this.y = yzVar;
        this.z = lqdVar;
        this.A = f;
        this.B = z;
        this.C = z2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((x5h) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new x5h(this.x, this.y, this.z, this.A, this.B, this.C, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        woi woiVar = woi.a;
        if (z) {
            if (z) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        b1d b1dVar = this.x;
        if (b1dVar != null) {
            lqd lqdVar = this.C ? this.z : null;
            this.w = true;
            Object objQ = bv3.q(this, new y5h(this.y, lqdVar, b1dVar, this.A, this.B, null));
            jc3 jc3Var = jc3.q;
            if (objQ != jc3Var) {
                objQ = woiVar;
            }
            if (objQ == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }
}
