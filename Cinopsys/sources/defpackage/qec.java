package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qec extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ yec y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qec(byte b, ja3 ja3Var, yec yecVar) {
        super(2, ja3Var);
        this.w = b;
        this.y = yecVar;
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
        return ((qec) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        yec yecVar = this.y;
        switch (b) {
            case 0:
                return new qec((byte) 0, ja3Var, yecVar);
            default:
                return new qec((byte) 1, ja3Var, yecVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        byte b = this.w;
        woi woiVar = woi.a;
        yec yecVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    g38 g38Var = yecVar.t;
                    this.x = true;
                    return g38Var.n(1800000L, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    if (bf3.p(800L, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                n5g n5gVar = yecVar.R;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, lcc.b((lcc) value, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -67108865, -1, -1, 7)));
                return woiVar;
        }
    }
}
