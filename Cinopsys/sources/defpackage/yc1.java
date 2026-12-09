package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class yc1 {
    public final eo3 a;
    public final qpb b;
    public final qpb c;
    public final qpb d;
    public final qpb e;
    public final qpb f;
    public final qpb g;
    public final qpb h;
    public final rg5 i;
    public final rg5 j;
    public final rg5 k;
    public final rg5 l;
    public final rg5 m;
    public final rg5 n;
    public final rg5 o;

    public yc1(eo3 eo3Var, String str) {
        eo3Var.getClass();
        this.a = eo3Var;
        this.b = new qpb(str.concat("_access_token"));
        this.c = new qpb(str.concat("_user_slug"));
        this.d = new qpb(str.concat("_user_name"));
        this.e = new qpb(str.concat("_user_avatar"));
        this.f = new qpb(str.concat("_account_tier"));
        this.g = new qpb(str.concat("_joined_at"));
        this.h = new qpb(str.concat("_location"));
        this.i = leg.a0(new kc1(eo3Var.b(), this, (byte) 0));
        this.j = leg.a0(new kc1(eo3Var.b(), this, (byte) 1));
        this.k = leg.a0(new kc1(eo3Var.b(), this, (byte) 2));
        this.l = leg.a0(new kc1(eo3Var.b(), this, (byte) 3));
        this.m = leg.a0(new kc1(eo3Var.b(), this, (byte) 4));
        this.n = leg.a0(new kc1(eo3Var.b(), this, (byte) 5));
        this.o = leg.a0(new kc1(eo3Var.b(), this, (byte) 6));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ja3 ja3Var) {
        bc1 bc1Var;
        if (ja3Var instanceof bc1) {
            bc1Var = (bc1) ja3Var;
            int i = bc1Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                bc1Var.x = i - Integer.MIN_VALUE;
            } else {
                bc1Var = new bc1(this, ja3Var);
            }
        } else {
            bc1Var = new bc1(this, ja3Var);
        }
        Object obj = bc1Var.v;
        int i2 = bc1Var.x;
        ja3 ja3Var2 = null;
        if (i2 == 0) {
            d26.N(obj);
            p6 p6Var = new p6(this, ja3Var2, (byte) 6);
            bc1Var.x = 1;
            Object objE = jn4.E(this.a, p6Var, bc1Var);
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

    public abstract void b(t3a t3aVar);

    public rg5 c() {
        return this.l;
    }

    public rg5 d() {
        return this.o;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, la3 la3Var) {
        cc1 cc1Var;
        if (la3Var instanceof cc1) {
            cc1Var = (cc1) la3Var;
            int i = cc1Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                cc1Var.x = i - Integer.MIN_VALUE;
            } else {
                cc1Var = new cc1(this, la3Var);
            }
        } else {
            cc1Var = new cc1(this, la3Var);
        }
        Object obj = cc1Var.v;
        int i2 = cc1Var.x;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        if (str != null && !xcg.X0(str)) {
            dc1 dc1Var = new dc1((byte) 0, ja3Var, (Object) this, (Object) str);
            cc1Var.x = 1;
            Object objE = jn4.E(this.a, dc1Var, cc1Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(la3 la3Var, String str, String str2, boolean z) {
        ec1 ec1Var;
        if (la3Var instanceof ec1) {
            ec1Var = (ec1) la3Var;
            int i = ec1Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ec1Var.x = i - Integer.MIN_VALUE;
            } else {
                ec1Var = new ec1(this, la3Var);
            }
        } else {
            ec1Var = new ec1(this, la3Var);
        }
        Object obj = ec1Var.v;
        int i2 = ec1Var.x;
        if (i2 == 0) {
            d26.N(obj);
            kd kdVar = new kd(str, this, z, str2, (ja3) null);
            ec1Var.x = 1;
            Object objE = jn4.E(this.a, kdVar, ec1Var);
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
    public final Object g(String str, String str2, String str3, la3 la3Var) {
        fc1 fc1Var;
        if (la3Var instanceof fc1) {
            fc1Var = (fc1) la3Var;
            int i = fc1Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                fc1Var.x = i - Integer.MIN_VALUE;
            } else {
                fc1Var = new fc1(this, la3Var);
            }
        } else {
            fc1Var = new fc1(this, la3Var);
        }
        Object obj = fc1Var.v;
        int i2 = fc1Var.x;
        if (i2 == 0) {
            d26.N(obj);
            gc1 gc1Var = new gc1((Object) str, (Object) str2, (Object) str3, (Object) this, (ja3) null, (byte) 0);
            fc1Var.x = 1;
            Object objE = jn4.E(this.a, gc1Var, fc1Var);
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
