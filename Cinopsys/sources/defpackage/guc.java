package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class guc implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;
    public final /* synthetic */ nuc u;

    public /* synthetic */ guc(rg5 rg5Var, nuc nucVar, byte b) {
        this.q = b;
        this.t = rg5Var;
        this.u = nucVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        euc eucVar;
        huc hucVar;
        byte b = this.q;
        woi woiVar = woi.a;
        nuc nucVar = this.u;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof euc) {
                    eucVar = (euc) ja3Var;
                    int i = eucVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        eucVar.w = i - Integer.MIN_VALUE;
                    } else {
                        eucVar = new euc(this, ja3Var);
                    }
                } else {
                    eucVar = new euc(this, ja3Var);
                }
                Object obj = eucVar.v;
                int i2 = eucVar.w;
                if (i2 == 0) {
                    d26.N(obj);
                    kh9 kh9Var = new kh9(sg5Var, nucVar, (byte) 15);
                    eucVar.w = 1;
                    return rg5Var.a(kh9Var, eucVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof huc) {
                    hucVar = (huc) ja3Var;
                    int i3 = hucVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        hucVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        hucVar = new huc(this, ja3Var);
                    }
                } else {
                    hucVar = new huc(this, ja3Var);
                }
                Object obj2 = hucVar.v;
                int i4 = hucVar.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    kh9 kh9Var2 = new kh9(sg5Var, nucVar, (byte) 16);
                    hucVar.w = 1;
                    return rg5Var.a(kh9Var2, hucVar) == jc3Var ? jc3Var : woiVar;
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
