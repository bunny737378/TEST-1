package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tya implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ueg t;

    public /* synthetic */ tya(ueg uegVar, byte b) {
        this.q = b;
        this.t = uegVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        rya ryaVar;
        x4g x4gVar;
        byte b = this.q;
        ueg uegVar = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof rya) {
                    ryaVar = (rya) ja3Var;
                    int i = ryaVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        ryaVar.w = i - Integer.MIN_VALUE;
                    } else {
                        ryaVar = new rya(this, ja3Var);
                    }
                } else {
                    ryaVar = new rya(this, ja3Var);
                }
                Object obj = ryaVar.v;
                int i2 = ryaVar.w;
                if (i2 != 0) {
                    if (i2 == 1) {
                        d26.N(obj);
                        return woi.a;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yq9 yq9Var = new yq9(sg5Var, (byte) 15);
                ryaVar.w = 1;
                uegVar.a(yq9Var, ryaVar);
                return jc3Var;
            default:
                if (ja3Var instanceof x4g) {
                    x4gVar = (x4g) ja3Var;
                    int i3 = x4gVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        x4gVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        x4gVar = new x4g(this, ja3Var);
                    }
                } else {
                    x4gVar = new x4g(this, ja3Var);
                }
                Object obj2 = x4gVar.v;
                int i4 = x4gVar.w;
                if (i4 != 0) {
                    if (i4 == 1) {
                        throw lra.f(obj2);
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj2);
                eld eldVar = new eld(new j1d(), sg5Var);
                x4gVar.w = 1;
                uegVar.a(eldVar, x4gVar);
                return jc3Var;
        }
    }
}
