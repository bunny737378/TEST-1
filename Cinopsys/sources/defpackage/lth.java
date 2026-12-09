package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lth extends yc1 {
    public final qpb p;
    public final qpb q;
    public final ph5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lth(eo3 eo3Var) {
        super(eo3Var, "trakt");
        eo3Var.getClass();
        this.p = new qpb("trakt_refresh_token");
        this.q = new qpb("trakt_token_expires_at");
        this.r = new ph5(eo3Var.b(), this, (byte) 9);
    }

    @Override // defpackage.yc1
    public final void b(t3a t3aVar) {
        t3aVar.getClass();
        t3aVar.d(this.p);
        t3aVar.d(this.q);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object h(String str, String str2, long j, ja3 ja3Var) {
        ith ithVar;
        if (ja3Var instanceof ith) {
            ithVar = (ith) ja3Var;
            int i = ithVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ithVar.x = i - Integer.MIN_VALUE;
            } else {
                ithVar = new ith(this, ja3Var);
            }
        } else {
            ithVar = new ith(this, ja3Var);
        }
        ith ithVar2 = ithVar;
        Object obj = ithVar2.v;
        int i2 = ithVar2.x;
        if (i2 == 0) {
            d26.N(obj);
            cm8 cm8Var = new cm8(this, str, str2, j, null, (byte) 4);
            ithVar2.x = 1;
            Object objE = jn4.E(this.a, cm8Var, ithVar2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
