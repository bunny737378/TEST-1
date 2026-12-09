package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y57 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ z57 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y57(z57 z57Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = z57Var;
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
        return ((y57) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new y57(this.y, ja3Var, (byte) 0);
            default:
                return new y57(this.y, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        ja3 ja3Var = null;
        switch (this.w) {
            case 0:
                jc3 jc3Var = jc3.q;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.y.a();
                    z57 z57Var = this.y;
                    this.x = true;
                    fy1 fy1Var = new fy1(1, ayc.J(this));
                    fy1Var.w();
                    synchronized (z57Var.v) {
                        z57Var.w = (byte) 20;
                        z57Var.y = fy1Var;
                    }
                    fy1Var.y(new uw(z57Var, (byte) 5));
                    if (fy1Var.t() == jc3Var) {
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
            default:
                jc3 jc3Var2 = jc3.q;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    z57 z57Var2 = this.y;
                    this.x = true;
                    z57Var2.getClass();
                    if (bv3.W(5000L, new y57(z57Var2, ja3Var, (byte) 0), this) == jc3Var2) {
                        return jc3Var2;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
        }
    }
}
