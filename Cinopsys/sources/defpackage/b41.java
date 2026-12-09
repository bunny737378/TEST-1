package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class b41 extends pzi {
    public static final z1d e = new z1d("cinopsys_backup_\\d{8}-\\d{6}.*");
    public final mi4 b;
    public final n5g c;
    public final oyc d;

    public b41(mi4 mi4Var) {
        this.b = mi4Var;
        n5g n5gVarA = o5g.a(new uj4());
        this.c = n5gVarA;
        this.d = rn3.s(n5gVarA);
        ual.Q(new kh5(((c46) mi4Var).j, new p6(this, null, (byte) 5), (byte) 2), e9e.r(this));
    }

    public final void e() {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.c;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, uj4.a((uj4) value, null, null, null, false, null, false, false, null, 227)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(la3 la3Var) {
        a41 a41Var;
        n5g n5gVar;
        Object value;
        uj4 uj4VarA;
        if (la3Var instanceof a41) {
            a41Var = (a41) la3Var;
            int i = a41Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                a41Var.x = i - Integer.MIN_VALUE;
            } else {
                a41Var = new a41(this, la3Var);
            }
        } else {
            a41Var = new a41(this, la3Var);
        }
        Object objO = a41Var.v;
        int i2 = a41Var.x;
        if (i2 == 0) {
            d26.N(objO);
            a41Var.x = 1;
            objO = ((c46) this.b).o(a41Var);
            jc3 jc3Var = jc3.q;
            if (objO == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objO);
        }
        rj4 rj4Var = (rj4) objO;
        do {
            n5gVar = this.c;
            value = n5gVar.getValue();
            uj4 uj4Var = (uj4) value;
            if (rj4Var instanceof qj4) {
                qj4 qj4Var = (qj4) rj4Var;
                uj4VarA = uj4.a(uj4Var, qj4Var.a().isEmpty() ? vj4.u : vj4.t, ayc.k0(qj4Var.a()), null, false, null, false, false, null, 252);
            } else if (e77.i(rj4Var, pj4.a)) {
                uj4VarA = uj4.a(uj4Var, vj4.v, dvf.t, null, false, null, false, false, null, 252);
            } else if (e77.i(rj4Var, oj4.a)) {
                uj4VarA = uj4.a(uj4Var, vj4.w, dvf.t, null, false, null, false, false, null, 252);
            } else {
                if (!e77.i(rj4Var, nj4.a)) {
                    qp3.c();
                    return null;
                }
                uj4VarA = uj4.a(uj4Var, vj4.x, null, null, false, null, false, false, null, 254);
            }
        } while (!n5gVar.i(value, uj4VarA));
        return woi.a;
    }

    public final void g() {
        i53.A(e9e.r(this), null, null, new k6((Object) this, (ja3) null, (byte) 8), 3);
    }
}
