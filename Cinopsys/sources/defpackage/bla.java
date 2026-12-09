package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bla {
    public final n5g a;

    public bla() {
        this.a = o5g.a(0L);
    }

    public final void a(int i) {
        n5g n5gVar;
        Object value;
        gu3 gu3Var = gu3.a;
        long jC = (((long) i) * 1000000000) + gu3.C();
        do {
            n5gVar = this.a;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, Long.valueOf(Math.max(((Number) value).longValue(), jC))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(la3 la3Var) {
        vcd vcdVar;
        Object objP;
        jc3 jc3Var;
        if (la3Var instanceof vcd) {
            vcdVar = (vcd) la3Var;
            int i = vcdVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                vcdVar.x = i - Integer.MIN_VALUE;
            } else {
                vcdVar = new vcd(this, la3Var);
            }
        } else {
            vcdVar = new vcd(this, la3Var);
        }
        Object obj = vcdVar.v;
        int i2 = vcdVar.x;
        if (i2 != 0 && i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        do {
            long jLongValue = ((Number) this.a.getValue()).longValue();
            gu3 gu3Var = gu3.a;
            long jC = (jLongValue - gu3.C()) / 1000000;
            if (jC <= 0) {
                return woi.a;
            }
            vcdVar.x = 1;
            objP = bf3.p(jC, vcdVar);
            jc3Var = jc3.q;
        } while (objP != jc3Var);
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void c(e42 e42Var, la3 la3Var) {
        ala alaVar;
        if (la3Var instanceof ala) {
            alaVar = (ala) la3Var;
            int i = alaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                alaVar.x = i - Integer.MIN_VALUE;
            } else {
                alaVar = new ala(this, la3Var);
            }
        } else {
            alaVar = new ala(this, la3Var);
        }
        Object obj = alaVar.v;
        int i2 = alaVar.x;
        if (i2 != 0) {
            if (i2 == 1) {
                throw lra.f(obj);
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
        } else {
            d26.N(obj);
            alaVar.x = 1;
            this.a.a(e42Var, alaVar);
        }
    }

    public bla(int i) {
        this.a = o5g.a(new int[i]);
    }
}
