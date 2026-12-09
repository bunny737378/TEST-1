package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wf1 extends ojg implements ut5 {
    public final /* synthetic */ lqh A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ omb z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wf1(omb ombVar, lqh lqhVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = ombVar;
        this.A = lqhVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((wf1) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                wf1 wf1Var = new wf1(this.z, this.A, ja3Var, (byte) 0);
                wf1Var.y = obj;
                return wf1Var;
            default:
                wf1 wf1Var2 = new wf1(this.z, this.A, ja3Var, (byte) 1);
                wf1Var2.y = obj;
                return wf1Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        lqh lqhVar = this.A;
        omb ombVar = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                hc3 hc3Var = (hc3) this.y;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                vf1 vf1Var = new vf1(hc3Var, lqhVar, null);
                this.y = null;
                this.x = true;
                return zr4.v(ombVar, vf1Var, this) == jc3Var ? jc3Var : woiVar;
            default:
                hc3 hc3Var2 = (hc3) this.y;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yf1 yf1Var = new yf1(hc3Var2, lqhVar, null);
                this.y = null;
                this.x = true;
                return ((vjg) ombVar).t1(this, yf1Var) == jc3Var ? jc3Var : woiVar;
        }
    }
}
