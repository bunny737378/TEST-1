package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class k01 {
    public final n5g a;
    public final n5g b;
    public final roe c;
    public final roe d;

    public k01() {
        n5g n5gVarA = o5g.a(null);
        this.a = n5gVarA;
        this.b = n5gVarA;
        roe roeVarA = soe.a(1, 5, null);
        this.c = roeVarA;
        this.d = roeVarA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(boolean z, la3 la3Var) {
        j01 j01Var;
        if (la3Var instanceof j01) {
            j01Var = (j01) la3Var;
            int i = j01Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                j01Var.x = i - Integer.MIN_VALUE;
            } else {
                j01Var = new j01(this, la3Var);
            }
        } else {
            j01Var = new j01(this, la3Var);
        }
        Object obj = j01Var.v;
        int i2 = j01Var.x;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        bkg bkgVar = new bkg(z);
        if (this.c.l(bkgVar)) {
            k6 k6Var = new k6((Object) bkgVar, ja3Var, (byte) 7);
            j01Var.x = 1;
            Object objW = bv3.W(1000L, k6Var, j01Var);
            jc3 jc3Var = jc3.q;
            if (objW == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }
}
