package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class w7k extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ x7k y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w7k(x7k x7kVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = x7kVar;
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
        return ((w7k) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new w7k(this.y, ja3Var, (byte) 0);
            default:
                return new w7k(this.y, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        x7k x7kVar = this.y;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    wb0 wb0Var = x7kVar.d;
                    this.x = true;
                    return wb0Var.d(this) == jc3Var ? jc3Var : woiVar;
                }
                if (z) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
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
                rg5 rg5VarP = qt.p(x7kVar.c.b, 500L);
                uo3 uo3Var = new uo3(x7kVar, (byte) 13);
                this.x = true;
                return rg5VarP.a(uo3Var, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
