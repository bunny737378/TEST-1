package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pxj {
    public final mrb a;
    public final mrb b;
    public final bla c;
    public final bla d;
    public final pe8 e;

    public pxj(hc3 hc3Var) {
        hc3Var.getClass();
        xw2 xw2Var = uk4.t;
        yk4 yk4Var = yk4.SECONDS;
        this.a = new mrb(190, bki.d0(60, yk4Var), hc3Var, 30);
        this.b = new mrb(55, bki.d0(60, yk4Var), hc3Var, 10);
        this.c = new bla();
        this.d = new bla();
        this.e = new pe8((byte) 17);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0088 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(k60 k60Var, boolean z, la3 la3Var) {
        oxj oxjVar;
        if (la3Var instanceof oxj) {
            oxjVar = (oxj) la3Var;
            int i = oxjVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                oxjVar.z = i - Integer.MIN_VALUE;
            } else {
                oxjVar = new oxj(this, la3Var);
            }
        } else {
            oxjVar = new oxj(this, la3Var);
        }
        Object obj = oxjVar.x;
        int i2 = oxjVar.z;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            if (z) {
                oxjVar.v = k60Var;
                oxjVar.w = z;
                oxjVar.z = 1;
                if (this.c.b(oxjVar) != jc3Var) {
                    oxjVar.v = null;
                    oxjVar.w = z;
                    oxjVar.z = 2;
                    if (this.a.a(k60Var, oxjVar) == jc3Var) {
                        return woiVar;
                    }
                }
            } else {
                oxjVar.v = k60Var;
                oxjVar.w = z;
                oxjVar.z = 3;
                if (this.d.b(oxjVar) != jc3Var) {
                    oxjVar.v = null;
                    oxjVar.w = z;
                    oxjVar.z = 4;
                    if (this.b.a(k60Var, oxjVar) == jc3Var) {
                        return woiVar;
                    }
                }
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        z = oxjVar.w;
                        k60Var = oxjVar.v;
                        d26.N(obj);
                        oxjVar.v = null;
                        oxjVar.w = z;
                        oxjVar.z = 4;
                        if (this.b.a(k60Var, oxjVar) == jc3Var) {
                            return woiVar;
                        }
                    } else if (i2 != 4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }
                d26.N(obj);
                return woiVar;
            }
            z = oxjVar.w;
            k60Var = oxjVar.v;
            d26.N(obj);
            oxjVar.v = null;
            oxjVar.w = z;
            oxjVar.z = 2;
            if (this.a.a(k60Var, oxjVar) == jc3Var) {
                return woiVar;
            }
        }
        return jc3Var;
    }
}
