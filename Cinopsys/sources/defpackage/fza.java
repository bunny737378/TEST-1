package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fza implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qza t;

    public /* synthetic */ fza(qza qzaVar, byte b) {
        this.q = b;
        this.t = qzaVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final Object a(mv0 mv0Var, ja3 ja3Var) {
        eza ezaVar;
        Object value;
        pxa pxaVar;
        mv0 mv0Var2 = mv0Var;
        qza qzaVar = this.t;
        n5g n5gVar = qzaVar.L;
        if (ja3Var instanceof eza) {
            ezaVar = (eza) ja3Var;
            int i = ezaVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                ezaVar.y = i - Integer.MIN_VALUE;
            } else {
                ezaVar = new eza(this, ja3Var);
            }
        } else {
            ezaVar = new eza(this, ja3Var);
        }
        Object objA = ezaVar.w;
        int i2 = ezaVar.y;
        if (i2 == 0) {
            d26.N(objA);
            if (!((pxa) n5gVar.getValue()).C0.containsKey(mv0Var2.a)) {
                j6h j6hVar = qzaVar.B;
                ezaVar.v = mv0Var2;
                ezaVar.y = 1;
                objA = gub.a(j6hVar, mv0Var2, ezaVar);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
            }
            return woi.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mv0Var2 = ezaVar.v;
        d26.N(objA);
        String str = (String) objA;
        do {
            value = n5gVar.getValue();
            pxaVar = (pxa) value;
        } while (!n5gVar.i(value, pxa.a(pxaVar, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, pxaVar.C0.i(mv0Var2.a, str), false, false, null, null, false, -1, -1, 33292287)));
        return woi.a;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        Object value;
        switch (this.q) {
            case 0:
                return a((mv0) obj, ja3Var);
            default:
                v30 v30Var = (v30) obj;
                n5g n5gVar = this.t.L;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, pxa.a((pxa) value, v30Var, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -2, -1, 33554431)));
                return woi.a;
        }
    }
}
