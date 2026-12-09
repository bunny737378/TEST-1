package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hi8 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ l7h y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hi8(l7h l7hVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = l7hVar;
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
        return ((hi8) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new hi8(this.y, ja3Var, (byte) 0);
            default:
                return new hi8(this.y, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        l7h l7hVar = this.y;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    oyc oycVar = l7hVar.b;
                    p90 p90Var = new p90(2, ja3Var, (byte) 16);
                    this.x = true;
                    obj = bf3.w(oycVar, p90Var, this);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return ((m7h) obj).a;
            default:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                hi8 hi8Var = new hi8(l7hVar, ja3Var, (byte) 0);
                this.x = true;
                Object objW = bv3.W(1000L, hi8Var, this);
                return objW == jc3Var ? jc3Var : objW;
        }
    }
}
