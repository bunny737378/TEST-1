package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kh5 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;
    public final /* synthetic */ ut5 u;

    public kh5(ut5 ut5Var, rg5 rg5Var) {
        this.q = (byte) 0;
        this.u = ut5Var;
        this.t = rg5Var;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) throws Throwable {
        jh5 jh5Var;
        ljd ljdVar;
        Throwable th;
        sg5 sg5Var2;
        byte b = this.q;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        ut5 ut5Var = this.u;
        rg5 rg5Var = this.t;
        switch (b) {
            case 0:
                if (ja3Var instanceof jh5) {
                    jh5Var = (jh5) ja3Var;
                    int i = jh5Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        jh5Var.w = i - Integer.MIN_VALUE;
                    } else {
                        jh5Var = new jh5(this, ja3Var);
                    }
                } else {
                    jh5Var = new jh5(this, ja3Var);
                }
                Object obj = jh5Var.v;
                int i2 = jh5Var.w;
                if (i2 == 0) {
                    d26.N(obj);
                    yb3 yb3Var = jh5Var.t;
                    yb3Var.getClass();
                    ljd ljdVar2 = new ljd(sg5Var, yb3Var);
                    try {
                        jh5Var.y = sg5Var;
                        jh5Var.z = ljdVar2;
                        jh5Var.w = 1;
                        if (ut5Var.p(ljdVar2, jh5Var) != jc3Var) {
                            sg5Var2 = sg5Var;
                            ljdVar = ljdVar2;
                            ljdVar.y();
                            jh5Var.y = null;
                            jh5Var.z = null;
                            jh5Var.w = 2;
                            if (rg5Var.a(sg5Var2, jh5Var) != jc3Var) {
                                return woiVar;
                            }
                        }
                    } catch (Throwable th2) {
                        ljdVar = ljdVar2;
                        th = th2;
                        ljdVar.y();
                        throw th;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            d26.N(obj);
                            return woiVar;
                        }
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ljdVar = jh5Var.z;
                    sg5Var2 = jh5Var.y;
                    try {
                        d26.N(obj);
                        ljdVar.y();
                        jh5Var.y = null;
                        jh5Var.z = null;
                        jh5Var.w = 2;
                        if (rg5Var.a(sg5Var2, jh5Var) != jc3Var) {
                            return woiVar;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        ljdVar.y();
                        throw th;
                    }
                }
                return jc3Var;
            case 1:
                Object objA = rg5Var.a(new f83(new j1d(), sg5Var, ut5Var), ja3Var);
                return objA == jc3Var ? objA : woiVar;
            default:
                Object objA2 = rg5Var.a(new b83((Object) sg5Var, (Object) ut5Var, (byte) 5), ja3Var);
                return objA2 == jc3Var ? objA2 : woiVar;
        }
    }

    public /* synthetic */ kh5(rg5 rg5Var, ut5 ut5Var, byte b) {
        this.q = b;
        this.t = rg5Var;
        this.u = ut5Var;
    }
}
