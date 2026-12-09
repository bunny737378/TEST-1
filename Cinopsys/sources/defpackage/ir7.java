package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ir7 {
    public final zsg a;
    public final ur7 b;

    public ir7(zsg zsgVar, ur7 ur7Var) {
        zsgVar.getClass();
        ur7Var.getClass();
        this.a = zsgVar;
        this.b = ur7Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(wv0 wv0Var, la3 la3Var) {
        gr7 gr7Var;
        if (la3Var instanceof gr7) {
            gr7Var = (gr7) la3Var;
            int i = gr7Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                gr7Var.y = i - Integer.MIN_VALUE;
            } else {
                gr7Var = new gr7(this, la3Var);
            }
        } else {
            gr7Var = new gr7(this, la3Var);
        }
        Object obj = gr7Var.w;
        int i2 = gr7Var.y;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            gr7Var.v = wv0Var;
            gr7Var.y = 1;
            if (this.b.a(wv0Var, gr7Var) != jc3Var) {
            }
        }
        if (i2 == 1) {
            wv0Var = gr7Var.v;
            d26.N(obj);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        gr7Var.v = null;
        gr7Var.y = 2;
        Object objH0 = this.a.h0(wv0Var, false, gr7Var);
        if (objH0 != jc3Var) {
            objH0 = woiVar;
        }
        return objH0 == jc3Var ? jc3Var : woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(wv0 wv0Var, la3 la3Var) {
        hr7 hr7Var;
        if (la3Var instanceof hr7) {
            hr7Var = (hr7) la3Var;
            int i = hr7Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                hr7Var.y = i - Integer.MIN_VALUE;
            } else {
                hr7Var = new hr7(this, la3Var);
            }
        } else {
            hr7Var = new hr7(this, la3Var);
        }
        Object obj = hr7Var.w;
        int i2 = hr7Var.y;
        woi woiVar = woi.a;
        zsg zsgVar = this.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            hr7Var.v = wv0Var;
            hr7Var.y = 1;
            if (zsgVar.k0(wv0Var, hr7Var) != jc3Var) {
            }
        }
        if (i2 == 1) {
            wv0Var = hr7Var.v;
            d26.N(obj);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        hr7Var.v = null;
        hr7Var.y = 2;
        Object objH0 = zsgVar.h0(wv0Var, false, hr7Var);
        if (objH0 != jc3Var) {
            objH0 = woiVar;
        }
        return objH0 == jc3Var ? jc3Var : woiVar;
    }
}
