package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class udc implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ yec t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ rg5 v;

    public /* synthetic */ udc(rg5 rg5Var, yec yecVar, boolean z, byte b) {
        this.q = b;
        this.v = rg5Var;
        this.t = yecVar;
        this.u = z;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0061  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        sdc sdcVar;
        aec aecVar;
        byte b = this.q;
        woi woiVar = woi.a;
        boolean z = this.u;
        yec yecVar = this.t;
        rg5 rg5Var = this.v;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof sdc) {
                    sdcVar = (sdc) ja3Var;
                    int i = sdcVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        sdcVar.w = i - Integer.MIN_VALUE;
                    } else {
                        sdcVar = new sdc(this, ja3Var);
                    }
                } else {
                    sdcVar = new sdc(this, ja3Var);
                }
                Object obj = sdcVar.v;
                int i2 = sdcVar.w;
                if (i2 == 0) {
                    d26.N(obj);
                    bxb bxbVar = new bxb(sg5Var, yecVar, z);
                    sdcVar.w = 1;
                    return ((f42) rg5Var).a(bxbVar, sdcVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof aec) {
                    aecVar = (aec) ja3Var;
                    int i3 = aecVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        aecVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        aecVar = new aec(this, ja3Var);
                    }
                } else {
                    aecVar = new aec(this, ja3Var);
                }
                Object obj2 = aecVar.v;
                int i4 = aecVar.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    ndc ndcVar = new ndc(sg5Var, yecVar, z);
                    aecVar.w = 1;
                    return ((c83) rg5Var).a(ndcVar, aecVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
