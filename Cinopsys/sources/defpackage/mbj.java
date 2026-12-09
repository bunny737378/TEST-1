package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mbj extends yc1 {
    public final abj A;
    public final abj B;
    public final qpb p;
    public final qpb q;
    public final qpb r;
    public final qpb s;
    public final qpb t;
    public final qpb u;
    public final qpb v;
    public final abj w;
    public final abj x;
    public final ba0 y;
    public final rg5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mbj(eo3 eo3Var) {
        super(eo3Var, "wetrakr");
        eo3Var.getClass();
        this.p = new qpb("wetrakr_refresh_token");
        this.q = new qpb("wetrakr_token_expires_at");
        this.r = new qpb("wetrakr_plan");
        this.s = new qpb("wetrakr_username");
        this.t = new qpb("wetrakr_limit_lists");
        this.u = new qpb("wetrakr_limit_list_items");
        this.v = new qpb("wetrakr_limit_total_list_items");
        abj abjVar = new abj(eo3Var.b(), this, (byte) 0);
        this.w = abjVar;
        this.x = new abj(eo3Var.b(), this, (byte) 1);
        this.y = new ba0(abjVar, (byte) 13);
        this.z = leg.a0(new abj(eo3Var.b(), this, (byte) 2));
        this.A = new abj(eo3Var.b(), this, (byte) 3);
        this.B = new abj(eo3Var.b(), this, (byte) 4);
    }

    @Override // defpackage.yc1
    public final void b(t3a t3aVar) {
        t3aVar.getClass();
        t3aVar.d(this.r);
        t3aVar.d(this.t);
        t3aVar.d(this.u);
        t3aVar.d(this.v);
        t3aVar.d(this.s);
        t3aVar.d(this.p);
        t3aVar.d(this.q);
    }

    @Override // defpackage.yc1
    public final rg5 c() {
        return this.z;
    }

    @Override // defpackage.yc1
    public final rg5 d() {
        return this.y;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(vnj vnjVar, la3 la3Var) {
        saj sajVar;
        if (la3Var instanceof saj) {
            sajVar = (saj) la3Var;
            int i = sajVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                sajVar.x = i - Integer.MIN_VALUE;
            } else {
                sajVar = new saj(this, la3Var);
            }
        } else {
            sajVar = new saj(this, la3Var);
        }
        Object obj = sajVar.v;
        int i2 = sajVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            ryd rydVar = new ryd((byte) 17, ja3Var, this, vnjVar);
            sajVar.x = 1;
            Object objE = jn4.E(this.a, rydVar, sajVar);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(String str, la3 la3Var) {
        taj tajVar;
        if (la3Var instanceof taj) {
            tajVar = (taj) la3Var;
            int i = tajVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                tajVar.x = i - Integer.MIN_VALUE;
            } else {
                tajVar = new taj(this, la3Var);
            }
        } else {
            tajVar = new taj(this, la3Var);
        }
        Object obj = tajVar.v;
        int i2 = tajVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            uaj uajVar = new uaj(str, this, ja3Var, (byte) 0);
            tajVar.x = 1;
            Object objE = jn4.E(this.a, uajVar, tajVar);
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

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object j(String str, String str2, long j, ja3 ja3Var) {
        vaj vajVar;
        if (ja3Var instanceof vaj) {
            vajVar = (vaj) ja3Var;
            int i = vajVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                vajVar.x = i - Integer.MIN_VALUE;
            } else {
                vajVar = new vaj(this, (la3) ja3Var);
            }
        } else {
            vajVar = new vaj(this, (la3) ja3Var);
        }
        vaj vajVar2 = vajVar;
        Object obj = vajVar2.v;
        int i2 = vajVar2.x;
        if (i2 == 0) {
            d26.N(obj);
            cm8 cm8Var = new cm8(this, str, str2, j, null, (byte) 6);
            vajVar2.x = 1;
            Object objE = jn4.E(this.a, cm8Var, vajVar2);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(String str, la3 la3Var) {
        waj wajVar;
        if (la3Var instanceof waj) {
            wajVar = (waj) la3Var;
            int i = wajVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                wajVar.x = i - Integer.MIN_VALUE;
            } else {
                wajVar = new waj(this, la3Var);
            }
        } else {
            wajVar = new waj(this, la3Var);
        }
        Object obj = wajVar.v;
        int i2 = wajVar.x;
        ja3 ja3Var = null;
        byte b = 1;
        if (i2 == 0) {
            d26.N(obj);
            uaj uajVar = new uaj(str, this, ja3Var, b);
            wajVar.x = 1;
            Object objE = jn4.E(this.a, uajVar, wajVar);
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
