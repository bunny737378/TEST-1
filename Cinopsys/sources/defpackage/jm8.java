package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jm8 extends yc1 {
    public final qpb p;
    public final qpb q;
    public final gm8 r;
    public final gm8 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm8(eo3 eo3Var) {
        super(eo3Var, "mdblist");
        eo3Var.getClass();
        this.p = new qpb("mdblist_refresh_token");
        this.q = new qpb("mdblist_token_expires_at");
        this.r = new gm8(eo3Var.b(), this, (byte) 0);
        this.s = new gm8(eo3Var.b(), this, (byte) 1);
    }

    @Override // defpackage.yc1
    public final void b(t3a t3aVar) {
        t3aVar.getClass();
        t3aVar.d(this.p);
        t3aVar.d(this.q);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object h(String str, String str2, long j, ja3 ja3Var) {
        bm8 bm8Var;
        if (ja3Var instanceof bm8) {
            bm8Var = (bm8) ja3Var;
            int i = bm8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                bm8Var.x = i - Integer.MIN_VALUE;
            } else {
                bm8Var = new bm8(this, (la3) ja3Var);
            }
        } else {
            bm8Var = new bm8(this, (la3) ja3Var);
        }
        bm8 bm8Var2 = bm8Var;
        Object obj = bm8Var2.v;
        int i2 = bm8Var2.x;
        if (i2 == 0) {
            d26.N(obj);
            cm8 cm8Var = new cm8(this, str, str2, j, null, (byte) 0);
            bm8Var2.x = 1;
            Object objE = jn4.E(this.a, cm8Var, bm8Var2);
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
