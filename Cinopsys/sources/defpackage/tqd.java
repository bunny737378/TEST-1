package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tqd implements p8a {
    public final nrd q;
    public boolean t;

    public tqd(nrd nrdVar, boolean z) {
        this.q = nrdVar;
        this.t = z;
    }

    @Override // defpackage.p8a
    public final long K0(int i, long j, long j2) {
        if (!this.t) {
            return 0L;
        }
        nrd nrdVar = this.q;
        if (nrdVar.a.a()) {
            return 0L;
        }
        return nrdVar.i(nrdVar.e(nrdVar.a.e(nrdVar.e(nrdVar.h(j2)))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.p8a
    public final Object O(long j, long j2, ja3 ja3Var) throws Throwable {
        sqd sqdVar;
        long jF;
        if (ja3Var instanceof sqd) {
            sqdVar = (sqd) ja3Var;
            int i = sqdVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                sqdVar.y = i - Integer.MIN_VALUE;
            } else {
                sqdVar = new sqd(this, (la3) ja3Var);
            }
        } else {
            sqdVar = new sqd(this, (la3) ja3Var);
        }
        Object objA = sqdVar.w;
        int i2 = sqdVar.y;
        if (i2 == 0) {
            d26.N(objA);
            jF = 0;
            if (this.t) {
                nrd nrdVar = this.q;
                if (!nrdVar.i) {
                    sqdVar.v = j2;
                    sqdVar.y = 1;
                    objA = nrdVar.a(j2, sqdVar);
                    jc3 jc3Var = jc3.q;
                    if (objA == jc3Var) {
                        return jc3Var;
                    }
                }
                jF = qxi.f(j2, jF);
            }
            return qxi.a(jF);
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j2 = sqdVar.v;
        d26.N(objA);
        jF = ((qxi) objA).j();
        jF = qxi.f(j2, jF);
        return qxi.a(jF);
    }
}
