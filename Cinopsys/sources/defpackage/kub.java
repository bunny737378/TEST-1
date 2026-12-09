package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kub implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;
    public final /* synthetic */ pub u;
    public final /* synthetic */ wv0 v;

    public /* synthetic */ kub(rg5 rg5Var, pub pubVar, wv0 wv0Var, byte b) {
        this.q = b;
        this.t = rg5Var;
        this.u = pubVar;
        this.v = wv0Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        iub iubVar;
        lub lubVar;
        byte b = this.q;
        woi woiVar = woi.a;
        wv0 wv0Var = this.v;
        pub pubVar = this.u;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof iub) {
                    iubVar = (iub) ja3Var;
                    int i = iubVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        iubVar.w = i - Integer.MIN_VALUE;
                    } else {
                        iubVar = new iub(this, ja3Var);
                    }
                } else {
                    iubVar = new iub(this, ja3Var);
                }
                Object obj = iubVar.v;
                int i2 = iubVar.w;
                if (i2 == 0) {
                    d26.N(obj);
                    d87 d87Var = new d87(sg5Var, pubVar, wv0Var, (byte) 4);
                    iubVar.w = 1;
                    return rg5Var.a(d87Var, iubVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof lub) {
                    lubVar = (lub) ja3Var;
                    int i3 = lubVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        lubVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        lubVar = new lub(this, ja3Var);
                    }
                } else {
                    lubVar = new lub(this, ja3Var);
                }
                Object obj2 = lubVar.v;
                int i4 = lubVar.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    d87 d87Var2 = new d87(sg5Var, pubVar, wv0Var, (byte) 5);
                    lubVar.w = 1;
                    return rg5Var.a(d87Var2, lubVar) == jc3Var ? jc3Var : woiVar;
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
