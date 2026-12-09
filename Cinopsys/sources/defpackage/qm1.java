package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qm1 implements bg5 {
    public final /* synthetic */ fzi a;
    public final /* synthetic */ xqe b;
    public final /* synthetic */ w04 c;
    public final /* synthetic */ nyf d;
    public final /* synthetic */ et5 e;

    public qm1(fzi fziVar, xqe xqeVar, w04 w04Var, nyf nyfVar, et5 et5Var) {
        this.a = fziVar;
        this.b = xqeVar;
        this.c = w04Var;
        this.d = nyfVar;
        this.e = et5Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // defpackage.bg5
    public final Object a(hqd hqdVar, float f, ja3 ja3Var) {
        pm1 pm1Var;
        xqe xqeVar = this.b;
        jr jrVar = xqeVar.e;
        if (ja3Var instanceof pm1) {
            pm1Var = (pm1) ja3Var;
            int i = pm1Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                pm1Var.x = i - Integer.MIN_VALUE;
            } else {
                pm1Var = new pm1(this, (la3) ja3Var);
            }
        } else {
            pm1Var = new pm1(this, (la3) ja3Var);
        }
        Object objA = pm1Var.v;
        int i2 = pm1Var.x;
        et5 et5Var = this.e;
        try {
            if (i2 == 0) {
                d26.N(objA);
                float f2 = this.a.f();
                float fT = zsk.t(f, -f2, f2);
                if (fT > 0.0f) {
                    qw3 qw3VarC = jrVar.c();
                    yqe yqeVar = yqe.q;
                    if (qw3VarC.c(yqeVar)) {
                        float fMax = Math.max(0.0f, jrVar.c().f(yqeVar) - jrVar.f());
                        w04 w04Var = this.c;
                        float fY0 = w04Var.y0(125.0f);
                        if (fMax < fY0) {
                            float f3 = fMax / fY0;
                            fT *= f3 * f3;
                            float fY1 = w04Var.y0(125.0f);
                            if (f >= fY1) {
                                fT = Math.max(fT, fY1);
                            }
                        }
                    }
                }
                nyf nyfVar = this.d;
                pm1Var.x = 1;
                objA = nyfVar.a(hqdVar, fT, pm1Var);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objA);
            }
            float fFloatValue = ((Number) objA).floatValue();
            if (!xqeVar.g()) {
                et5Var.b();
            }
            return new Float(fFloatValue);
        } catch (Throwable th) {
            if (!xqeVar.g()) {
                et5Var.b();
            }
            throw th;
        }
    }
}
