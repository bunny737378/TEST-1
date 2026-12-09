package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e87 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;
    public final /* synthetic */ wv0 u;

    public /* synthetic */ e87(rg5 rg5Var, wv0 wv0Var, byte b) {
        this.q = b;
        this.t = rg5Var;
        this.u = wv0Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        b87 b87Var;
        oya oyaVar;
        byte b = this.q;
        woi woiVar = woi.a;
        wv0 wv0Var = this.u;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof b87) {
                    b87Var = (b87) ja3Var;
                    int i = b87Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        b87Var.w = i - Integer.MIN_VALUE;
                    } else {
                        b87Var = new b87(this, ja3Var);
                    }
                } else {
                    b87Var = new b87(this, ja3Var);
                }
                Object obj = b87Var.v;
                int i2 = b87Var.w;
                if (i2 == 0) {
                    d26.N(obj);
                    d87 d87Var = new d87(sg5Var, wv0Var, (byte) 0);
                    b87Var.w = 1;
                    return rg5Var.a(d87Var, b87Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof oya) {
                    oyaVar = (oya) ja3Var;
                    int i3 = oyaVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        oyaVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        oyaVar = new oya(this, ja3Var);
                    }
                } else {
                    oyaVar = new oya(this, ja3Var);
                }
                Object obj2 = oyaVar.v;
                int i4 = oyaVar.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    d87 d87Var2 = new d87(sg5Var, wv0Var, (byte) 3);
                    oyaVar.w = 1;
                    return rg5Var.a(d87Var2, oyaVar) == jc3Var ? jc3Var : woiVar;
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
