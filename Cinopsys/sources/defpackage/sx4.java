package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sx4 extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ iqh y;
    public final /* synthetic */ tx4 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sx4(iqh iqhVar, tx4 tx4Var, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = iqhVar;
        this.z = tx4Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((sx4) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        tx4 tx4Var = this.z;
        iqh iqhVar = this.y;
        switch (b) {
            case 0:
                return new sx4(iqhVar, tx4Var, ja3Var, (byte) 0);
            default:
                return new sx4(iqhVar, tx4Var, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        tx4 tx4Var = this.z;
        iqh iqhVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    ut5 ut5Var = (ut5) iqhVar.d;
                    this.x = true;
                    return ut5Var.p(tx4Var, this) == jc3Var ? jc3Var : woiVar;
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
                    ut5 ut5Var2 = (ut5) iqhVar.f;
                    this.x = true;
                    return ut5Var2.p(tx4Var, this) == jc3Var ? jc3Var : woiVar;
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
