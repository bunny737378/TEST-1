package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mg0 extends pzi {
    public final iih b;
    public final bl3 c;
    public final int d;
    public final wh9 e;
    public final String f;
    public final n5g g;
    public final oyc h;
    public final rp1 i;
    public final t32 j;

    public mg0(nf0 nf0Var, iih iihVar, bl3 bl3Var) {
        this.b = iihVar;
        this.c = bl3Var;
        this.d = nf0Var.a;
        this.e = nf0Var.b;
        this.f = nf0Var.d;
        dw6 dw6Var = nf0Var.c;
        dvf dvfVar = dvf.t;
        n5g n5gVarA = o5g.a(new cg0(dw6Var, dvfVar, dvfVar, true, false));
        this.g = n5gVarA;
        this.h = rn3.s(n5gVarA);
        rp1 rp1VarD = rn3.d(-2, 6, null);
        this.i = rp1VarD;
        this.j = nal.F(rp1VarD);
        i53.A(e9e.r(this), null, null, new k6((Object) this, (ja3) null, (byte) 5), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(dw6 dw6Var, la3 la3Var) {
        jg0 jg0Var;
        if (la3Var instanceof jg0) {
            jg0Var = (jg0) la3Var;
            int i = jg0Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                jg0Var.y = i - Integer.MIN_VALUE;
            } else {
                jg0Var = new jg0(this, la3Var);
            }
        } else {
            jg0Var = new jg0(this, la3Var);
        }
        Object objV = jg0Var.w;
        int i2 = jg0Var.y;
        if (i2 == 0) {
            d26.N(objV);
            bl3 bl3Var = this.c;
            bl3Var.getClass();
            wh9 wh9Var = this.e;
            wh9Var.getClass();
            jk3 jk3Var = bl3Var.b;
            String strX = ul8.x(bl3Var.a, this.f);
            qk3 qk3Var = (qk3) jk3Var;
            qk3Var.getClass();
            c83 c83VarD = jn4.D(qk3Var.a, new String[]{"custom_media_images"}, new lk3(qk3Var, wh9Var, this.d, strX, null, (byte) 5));
            jg0Var.v = dw6Var;
            jg0Var.y = 1;
            objV = bf3.v(c83VarD, jg0Var);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dw6Var = jg0Var.v;
            d26.N(objV);
        }
        rk3 rk3Var = (rk3) objV;
        int iOrdinal = dw6Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                qp3.c();
                return null;
            }
            if (rk3Var != null) {
                return rk3Var.f;
            }
        } else if (rk3Var != null) {
            return rk3Var.e;
        }
        return null;
    }

    public final void f(dw6 dw6Var, String str) {
        dw6Var.getClass();
        if (((cg0) this.g.getValue()).e) {
            return;
        }
        i53.A(e9e.r(this), null, null, new lg0(this, dw6Var, str, (ja3) null), 3);
    }

    public final Object g(dw6 dw6Var, String str, ojg ojgVar) {
        int iOrdinal = dw6Var.ordinal();
        jc3 jc3Var = jc3.q;
        String str2 = this.f;
        int i = this.d;
        wh9 wh9Var = this.e;
        if (iOrdinal == 0) {
            bl3 bl3Var = this.c;
            if (str == null) {
                Object objC = bl3Var.c(wh9Var, i, str2, ojgVar);
                if (objC == jc3Var) {
                    return objC;
                }
            } else {
                Object objI = bl3Var.i(this.e, this.d, this.f, str, ojgVar);
                if (objI == jc3Var) {
                    return objI;
                }
            }
        } else {
            if (iOrdinal != 1) {
                qp3.c();
                return null;
            }
            bl3 bl3Var2 = this.c;
            if (str == null) {
                Object objA = bl3Var2.a(wh9Var, i, str2, ojgVar);
                if (objA == jc3Var) {
                    return objA;
                }
            } else {
                Object objH = bl3Var2.h(this.e, this.d, this.f, str, ojgVar);
                if (objH == jc3Var) {
                    return objH;
                }
            }
        }
        return woi.a;
    }
}
