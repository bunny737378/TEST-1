package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class y2b implements bg5 {
    public final nyf a;
    public final u2b b;

    public y2b(nyf nyfVar, u2b u2bVar) {
        this.a = nyfVar;
        this.b = u2bVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.bg5
    public final Object a(hqd hqdVar, float f, ja3 ja3Var) {
        x2b x2bVar;
        if (ja3Var instanceof x2b) {
            x2bVar = (x2b) ja3Var;
            int i = x2bVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                x2bVar.x = i - Integer.MIN_VALUE;
            } else {
                x2bVar = new x2b(this, (la3) ja3Var);
            }
        } else {
            x2bVar = new x2b(this, (la3) ja3Var);
        }
        Object objC = x2bVar.v;
        int i2 = x2bVar.x;
        ja3 ja3Var2 = null;
        if (i2 == 0) {
            d26.N(objC);
            o69 o69Var = new o69(this, hqdVar);
            x2bVar.x = 1;
            objC = this.a.c(hqdVar, f, o69Var, x2bVar);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objC);
        }
        float fFloatValue = ((Number) objC).floatValue();
        u2b u2bVar = this.b;
        m2b m2bVar = u2bVar.e;
        m2b m2bVar2 = u2bVar.e;
        if (((b4b) m2bVar.v).h() == 0.0f || Math.abs(((b4b) m2bVar2.v).h()) >= 0.001d) {
            new Float(((b4b) m2bVar2.v).h());
        } else {
            int iH = ((c4b) m2bVar2.u).h();
            if (u2bVar.l.a()) {
                i53.A(((k2b) u2bVar.n.getValue()).s, null, null, new f2b(u2bVar, ja3Var2, (byte) 2), 3);
            }
            u2bVar.v(0.0f, iH, false);
        }
        return new Float(fFloatValue);
    }
}
