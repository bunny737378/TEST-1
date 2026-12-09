package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class ulh {
    public final v4a a = new v4a();
    public final je0 b = new je0(30);

    /* JADX WARN: Code duplicated, block: B:47:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object a(la3 la3Var) {
        slh slhVar;
        n1d n1dVar;
        t4a t4aVar;
        n1d n1dVar2;
        n1d n1dVar3;
        long j;
        je0 je0Var = this.b;
        if (la3Var instanceof slh) {
            slhVar = (slh) la3Var;
            int i = slhVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                slhVar.A = i - Integer.MIN_VALUE;
            } else {
                slhVar = new slh(this, la3Var);
            }
        } else {
            slhVar = new slh(this, la3Var);
        }
        Object obj = slhVar.y;
        int i2 = slhVar.A;
        Object obj2 = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(obj);
                n1dVar = new n1d();
                n1d n1dVar4 = new n1d();
                slhVar.v = n1dVar;
                slhVar.w = n1dVar4;
                t4aVar = this.a;
                slhVar.x = t4aVar;
                slhVar.A = 1;
                if (t4aVar.c(slhVar) != obj2) {
                    n1dVar2 = n1dVar4;
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    CancellationException cancellationException = (CancellationException) slhVar.x;
                    d26.N(obj);
                    throw cancellationException;
                }
                n1dVar3 = slhVar.w;
                try {
                    d26.N(obj);
                    n1dVar2 = n1dVar3;
                    return new Long(n1dVar2.q);
                } catch (CancellationException e) {
                    e = e;
                    j = n1dVar3.q;
                    slhVar.v = null;
                    slhVar.w = null;
                    slhVar.x = e;
                    slhVar.A = 3;
                    if (b(j, slhVar) != obj2) {
                        throw e;
                    }
                    return obj2;
                }
            }
            t4aVar = (t4a) slhVar.x;
            n1dVar2 = slhVar.w;
            n1dVar = slhVar.v;
            d26.N(obj);
            gu3 gu3Var = gu3.a;
            long jA = gu3.A();
            while (!je0Var.isEmpty() && jA - ((Number) je0Var.first()).longValue() > 1000) {
                je0Var.removeFirst();
            }
            if (je0Var.u < 30) {
                n1dVar2.q = jA;
                n1dVar.q = 0L;
            } else {
                long jLongValue = ((Number) ql2.m1(je0Var).get(je0Var.u - 30)).longValue() + 1000;
                n1dVar2.q = jLongValue;
                n1dVar.q = jLongValue - jA;
            }
            je0Var.addLast(new Long(n1dVar2.q));
            t4aVar.g(null);
            long j2 = n1dVar.q;
            if (j2 > 0) {
                try {
                    slhVar.v = null;
                    slhVar.w = n1dVar2;
                    slhVar.x = null;
                    slhVar.A = 2;
                    if (bf3.p(j2, slhVar) != obj2) {
                        n1dVar3 = n1dVar2;
                        n1dVar2 = n1dVar3;
                    }
                } catch (CancellationException e2) {
                    e = e2;
                    n1dVar3 = n1dVar2;
                    j = n1dVar3.q;
                    slhVar.v = null;
                    slhVar.w = null;
                    slhVar.x = e;
                    slhVar.A = 3;
                    if (b(j, slhVar) != obj2) {
                        throw e;
                    }
                }
                return obj2;
            }
            return new Long(n1dVar2.q);
        } catch (Throwable th) {
            t4aVar.g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, la3 la3Var) {
        tlh tlhVar;
        v4a v4aVar;
        if (la3Var instanceof tlh) {
            tlhVar = (tlh) la3Var;
            int i = tlhVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                tlhVar.z = i - Integer.MIN_VALUE;
            } else {
                tlhVar = new tlh(this, la3Var);
            }
        } else {
            tlhVar = new tlh(this, la3Var);
        }
        Object obj = tlhVar.x;
        int i2 = tlhVar.z;
        if (i2 == 0) {
            d26.N(obj);
            v4a v4aVar2 = this.a;
            tlhVar.w = v4aVar2;
            tlhVar.v = j;
            tlhVar.z = 1;
            Object objC = v4aVar2.c(tlhVar);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
            v4aVar = v4aVar2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = tlhVar.v;
            v4aVar = tlhVar.w;
            d26.N(obj);
        }
        try {
            this.b.remove(new Long(j));
            return woi.a;
        } finally {
            v4aVar.g(null);
        }
    }
}
