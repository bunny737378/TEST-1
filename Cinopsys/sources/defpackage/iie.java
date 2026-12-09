package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iie extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ kie y;
    public final /* synthetic */ wv0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iie(kie kieVar, wv0 wv0Var, boolean z, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = kieVar;
        this.z = wv0Var;
        this.A = z;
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
        return ((iie) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new iie(this.y, this.z, this.A, ja3Var, (byte) 0);
            default:
                return new iie(this.y, this.z, this.A, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        boolean z = this.A;
        wv0 wv0Var = this.z;
        kie kieVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    zsg zsgVar = kieVar.l;
                    this.x = true;
                    return zsgVar.f0(wv0Var, z, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    zsg zsgVar2 = kieVar.l;
                    this.x = true;
                    return zsgVar2.s0(wv0Var, z, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
