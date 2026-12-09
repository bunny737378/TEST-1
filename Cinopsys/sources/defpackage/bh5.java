package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bh5 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ rg5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bh5(rg5 rg5Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = rg5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        vsb vsbVar = (vsb) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((bh5) v(ja3Var, vsbVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        rg5 rg5Var = this.z;
        switch (b) {
            case 0:
                bh5 bh5Var = new bh5(rg5Var, ja3Var, (byte) 0);
                bh5Var.y = obj;
                return bh5Var;
            default:
                bh5 bh5Var2 = new bh5(rg5Var, ja3Var, (byte) 1);
                bh5Var2.y = obj;
                return bh5Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        rg5 rg5Var = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                vsb vsbVar = (vsb) this.y;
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
                ah5 ah5Var = new ah5(vsbVar, (byte) 0);
                this.y = null;
                this.x = true;
                return rg5Var.a(ah5Var, this) == jc3Var ? jc3Var : woiVar;
            default:
                vsb vsbVar2 = (vsb) this.y;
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
                ah5 ah5Var2 = new ah5(vsbVar2, (byte) 1);
                this.y = null;
                this.x = true;
                return rg5Var.a(ah5Var2, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
