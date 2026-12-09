package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pl6 extends rr9 implements nmb, opi {
    public c3a G;
    public jl6 H;

    @Override // defpackage.nmb
    public final void M(bmb bmbVar, cmb cmbVar, long j) {
        if (cmbVar == cmb.t) {
            byte b = bmbVar.f;
            ja3 ja3Var = null;
            if (b == 4) {
                i53.A(h1(), null, null, new ol6(this, ja3Var, (byte) 0), 3);
            } else if (b == 5) {
                i53.A(h1(), null, null, new ol6(this, ja3Var, (byte) 1), 3);
            }
        }
    }

    @Override // defpackage.nmb
    public final void W() {
        v1();
    }

    @Override // defpackage.opi
    public final void e1() {
        v1();
    }

    @Override // defpackage.rr9
    public final void m1() {
        v1();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t1(la3 la3Var) throws Throwable {
        ml6 ml6Var;
        jl6 jl6Var;
        if (la3Var instanceof ml6) {
            ml6Var = (ml6) la3Var;
            int i = ml6Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                ml6Var.y = i - Integer.MIN_VALUE;
            } else {
                ml6Var = new ml6(this, la3Var);
            }
        } else {
            ml6Var = new ml6(this, la3Var);
        }
        Object obj = ml6Var.w;
        int i2 = ml6Var.y;
        if (i2 == 0) {
            d26.N(obj);
            if (this.H == null) {
                jl6 jl6Var2 = new jl6();
                c3a c3aVar = this.G;
                ml6Var.v = jl6Var2;
                ml6Var.y = 1;
                Object objB = c3aVar.b(jl6Var2, ml6Var);
                jc3 jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
                jl6Var = jl6Var2;
            }
            return woi.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jl6Var = ml6Var.v;
        d26.N(obj);
        this.H = jl6Var;
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u1(la3 la3Var) throws Throwable {
        nl6 nl6Var;
        if (la3Var instanceof nl6) {
            nl6Var = (nl6) la3Var;
            int i = nl6Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                nl6Var.x = i - Integer.MIN_VALUE;
            } else {
                nl6Var = new nl6(this, la3Var);
            }
        } else {
            nl6Var = new nl6(this, la3Var);
        }
        Object obj = nl6Var.v;
        int i2 = nl6Var.x;
        if (i2 == 0) {
            d26.N(obj);
            jl6 jl6Var = this.H;
            if (jl6Var != null) {
                kl6 kl6Var = new kl6(jl6Var);
                c3a c3aVar = this.G;
                nl6Var.x = 1;
                Object objB = c3aVar.b(kl6Var, nl6Var);
                jc3 jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
            }
            return woi.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        this.H = null;
        return woi.a;
    }

    public final void v1() {
        jl6 jl6Var = this.H;
        if (jl6Var != null) {
            this.G.c(new kl6(jl6Var));
            this.H = null;
        }
    }
}
