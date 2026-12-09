package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hp8 {
    public final m29 a;
    public final hc3 b;
    public final n5g c;
    public final oyc d;
    public volatile boolean e;

    public hp8(m29 m29Var, hc3 hc3Var) {
        m29Var.getClass();
        hc3Var.getClass();
        this.a = m29Var;
        this.b = hc3Var;
        gu3 gu3Var = gu3.a;
        n5g n5gVarA = o5g.a(new n29(1000, 1000, gu3.x()));
        this.c = n5gVarA;
        this.d = rn3.s(n5gVarA);
        i53.A(hc3Var, null, null, new vt(this, null, (byte) 13), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(la3 la3Var) {
        gp8 gp8Var;
        Object acdVar;
        woi woiVar = woi.a;
        if (la3Var instanceof gp8) {
            gp8Var = (gp8) la3Var;
            int i = gp8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                gp8Var.x = i - Integer.MIN_VALUE;
            } else {
                gp8Var = new gp8(this, la3Var);
            }
        } else {
            gp8Var = new gp8(this, la3Var);
        }
        Object obj = gp8Var.v;
        jc3 jc3Var = jc3.q;
        int i2 = gp8Var.x;
        try {
            if (i2 == 0) {
                d26.N(obj);
                this.e = false;
                n5g n5gVar = this.c;
                gu3 gu3Var = gu3.a;
                n29 n29Var = new n29(1000, 1000, gu3.x());
                n5gVar.getClass();
                n5gVar.n(null, n29Var);
                m29 m29Var = this.a;
                gp8Var.x = 1;
                if (m29Var.a(gp8Var) == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
            acdVar = woiVar;
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        Throwable thA = dcd.a(acdVar);
        if (thA != null) {
            leg.g0("MdblistDailyBudget", "Quota clear failed", thA);
        }
        return woiVar;
    }

    public final void b(gt5 gt5Var, boolean z) {
        Object value;
        n29 n29VarA;
        this.e = true;
        n5g n5gVar = this.c;
        do {
            value = n5gVar.getValue();
            n29VarA = (n29) value;
            long j = n29VarA.c;
            gu3 gu3Var = gu3.a;
            if (j <= q37.a.e().q) {
                n29VarA = n29.a(n29VarA, n29VarA.b, gu3.x(), 2);
            }
        } while (!n5gVar.i(value, (n29) gt5Var.j(n29VarA)));
        if (z) {
            i53.A(this.b, null, null, new it7((byte) 10, null, this, (n29) this.c.getValue()), 3);
        }
    }
}
