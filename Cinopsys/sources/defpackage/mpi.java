package defpackage;

import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class mpi {
    public final ce5 a;
    public final oyc b;
    public final n5g c;
    public final oyc d;
    public final AtomicReference e;
    public final n5g f;
    public final AtomicReference g;

    public mpi(zj zjVar, ce5 ce5Var, hc3 hc3Var) {
        zjVar.getClass();
        ce5Var.getClass();
        hc3Var.getClass();
        this.a = ce5Var;
        this.b = rn3.W(zjVar.f, hc3Var, nqe.a, Boolean.TRUE);
        n5g n5gVarA = o5g.a(null);
        this.c = n5gVarA;
        this.d = rn3.s(n5gVarA);
        this.e = new AtomicReference(mp4.q);
        this.f = o5g.a(0);
        this.g = new AtomicReference(null);
    }

    public final void a(int i, m9 m9Var, Map map) {
        n5g n5gVar;
        Object value;
        Object value2;
        m9 m9Var2;
        n5g n5gVar2 = this.c;
        if (map != null) {
            do {
                value2 = n5gVar2.getValue();
                m9Var2 = (m9) value2;
                if (m9Var2 != null) {
                    s6 s6Var = m9Var2.a;
                    Integer num = (Integer) map.get(s6Var);
                    if ((num != null ? num.intValue() : m9Var2.d) < ((Number) s6Var.q.get(m9Var2.c - 1)).intValue()) {
                        m9Var2 = null;
                    }
                }
            } while (!n5gVar2.i(value2, m9Var2));
        }
        if (m9Var != null) {
            Object obj = m9Var.i;
            AtomicReference atomicReference = this.e;
            if (((List) atomicReference.get()).contains(obj)) {
                n5gVar2.n(null, m9Var);
                if (!((List) atomicReference.get()).contains(obj)) {
                    n5gVar2.i(m9Var, null);
                }
            }
        }
        do {
            n5gVar = this.f;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, Integer.valueOf(((Number) value).intValue() - i)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ja3 ja3Var) {
        lpi lpiVar;
        if (ja3Var instanceof lpi) {
            lpiVar = (lpi) ja3Var;
            int i = lpiVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                lpiVar.x = i - Integer.MIN_VALUE;
            } else {
                lpiVar = new lpi(this, ja3Var);
            }
        } else {
            lpiVar = new lpi(this, ja3Var);
        }
        Object obj = lpiVar.v;
        int i2 = lpiVar.x;
        ja3 ja3Var2 = null;
        if (i2 == 0) {
            d26.N(obj);
            v2h v2hVar = new v2h(this, ja3Var2, (byte) 7);
            lpiVar.x = 1;
            Object objW = bv3.W(5000L, v2hVar, lpiVar);
            jc3 jc3Var = jc3.q;
            if (objW == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return Boolean.valueOf(this.c.getValue() != null);
    }
}
