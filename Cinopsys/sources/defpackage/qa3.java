package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qa3 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ io1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qa3(boolean z, io1 io1Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = z;
        this.z = io1Var;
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
        return ((qa3) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new qa3(this.y, this.z, ja3Var, (byte) 0);
            default:
                return new qa3(this.y, this.z, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        io1 io1Var = this.z;
        boolean z = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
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
                if (!z) {
                    return woiVar;
                }
                this.x = true;
                return io1Var.a(null, this) == jc3Var ? jc3Var : woiVar;
            default:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                if (!z) {
                    return woiVar;
                }
                this.x = true;
                return io1Var.a(null, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
