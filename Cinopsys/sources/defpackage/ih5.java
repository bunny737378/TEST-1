package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ih5 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;
    public final /* synthetic */ vt5 u;

    public /* synthetic */ ih5(rg5 rg5Var, vt5 vt5Var, byte b) {
        this.q = b;
        this.t = rg5Var;
        this.u = vt5Var;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) throws Throwable {
        hh5 hh5Var;
        ljd ljdVar;
        ljd ljdVar2;
        Throwable th;
        lh5 lh5Var;
        byte b = this.q;
        woi woiVar = woi.a;
        vt5 vt5Var = this.u;
        rg5 rg5Var = this.t;
        Object obj = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof hh5) {
                    hh5Var = (hh5) ja3Var;
                    int i = hh5Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        hh5Var.w = i - Integer.MIN_VALUE;
                    } else {
                        hh5Var = new hh5(this, ja3Var);
                    }
                } else {
                    hh5Var = new hh5(this, ja3Var);
                }
                Object obj2 = hh5Var.v;
                int i2 = hh5Var.w;
                try {
                    try {
                        if (i2 == 0) {
                            d26.N(obj2);
                            hh5Var.y = sg5Var;
                            hh5Var.w = 1;
                            if (rg5Var.a(sg5Var, hh5Var) != obj) {
                            }
                            return obj;
                        }
                        if (i2 != 1) {
                            if (i2 == 2) {
                                Throwable th2 = (Throwable) hh5Var.z;
                                d26.N(obj2);
                                throw th2;
                            }
                            if (i2 != 3) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ljdVar2 = (ljd) hh5Var.z;
                            try {
                                d26.N(obj2);
                                ljdVar2.y();
                                return woiVar;
                            } catch (Throwable th3) {
                                th = th3;
                                ljdVar2.y();
                                throw th;
                            }
                        }
                        sg5Var = hh5Var.y;
                        d26.N(obj2);
                        hh5Var.y = null;
                        hh5Var.z = ljdVar;
                        hh5Var.w = 3;
                        if (vt5Var.g(ljdVar, null, hh5Var) != obj) {
                            ljdVar2 = ljdVar;
                            ljdVar2.y();
                            return woiVar;
                        }
                        return obj;
                    } catch (Throwable th4) {
                        ljdVar2 = ljdVar;
                        th = th4;
                        ljdVar2.y();
                        throw th;
                    }
                    yb3 yb3Var = hh5Var.t;
                    yb3Var.getClass();
                    ljdVar = new ljd(sg5Var, yb3Var);
                } catch (Throwable th5) {
                    k8h k8hVar = new k8h(th5);
                    hh5Var.y = null;
                    hh5Var.z = th5;
                    hh5Var.w = 2;
                    if (s06.Y(k8hVar, vt5Var, th5, hh5Var) != obj) {
                        throw th5;
                    }
                }
                break;
            default:
                if (ja3Var instanceof lh5) {
                    lh5Var = (lh5) ja3Var;
                    int i3 = lh5Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        lh5Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        lh5Var = new lh5(this, ja3Var);
                    }
                } else {
                    lh5Var = new lh5(this, ja3Var);
                }
                Object objO = lh5Var.v;
                int i4 = lh5Var.w;
                if (i4 == 0) {
                    d26.N(objO);
                    lh5Var.y = sg5Var;
                    lh5Var.w = 1;
                    objO = bn1.o(rg5Var, sg5Var, lh5Var);
                    if (objO != obj) {
                    }
                    return obj;
                }
                if (i4 != 1) {
                    if (i4 == 2) {
                        d26.N(objO);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                sg5Var = lh5Var.y;
                d26.N(objO);
                Throwable th6 = (Throwable) objO;
                if (th6 == null) {
                    return woiVar;
                }
                lh5Var.y = null;
                lh5Var.w = 2;
                if (vt5Var.g(sg5Var, th6, lh5Var) != obj) {
                    return woiVar;
                }
                return obj;
        }
    }
}
