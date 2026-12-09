package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vcc extends ojg implements ut5 {
    public final /* synthetic */ kv1 A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ yec y;
    public final /* synthetic */ lv1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vcc(yec yecVar, lv1 lv1Var, kv1 kv1Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = yecVar;
        this.z = lv1Var;
        this.A = kv1Var;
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
        return ((vcc) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new vcc(this.y, this.z, this.A, ja3Var, (byte) 0);
            default:
                return new vcc(this.y, this.z, this.A, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        kv1 kv1Var = this.A;
        lv1 lv1Var = this.z;
        yec yecVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    q6c q6cVar = yecVar.h;
                    this.x = true;
                    return q6cVar.h(lv1Var, kv1Var, this) == jc3Var ? jc3Var : woiVar;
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
                    q6c q6cVar2 = yecVar.h;
                    this.x = true;
                    return q6cVar2.H(lv1Var, kv1Var, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
