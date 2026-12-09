package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lo2 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ mo2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lo2(mo2 mo2Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = mo2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((lo2) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        mo2 mo2Var = this.y;
        switch (b) {
            case 0:
                return new lo2(mo2Var, ja3Var, (byte) 0);
            case 1:
                return new lo2(mo2Var, ja3Var, (byte) 1);
            default:
                return new lo2(mo2Var, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        mo2 mo2Var = this.y;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    long jC = ((fzi) bki.p(mo2Var, x13.p)).c();
                    this.x = true;
                    if (bf3.p(jC, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                et5 et5Var = mo2Var.d0;
                if (et5Var != null) {
                    et5Var.b();
                }
                if (mo2Var.e0) {
                    ((l76) bki.p(mo2Var, x13.h)).a(0);
                }
                mo2Var.l0 = true;
                p4g p4gVar = mo2Var.j0;
                if (p4gVar != null) {
                    p4gVar.l(null);
                }
                mo2Var.j0 = null;
                mo2Var.i0 = null;
                return woiVar;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    long jC2 = ((fzi) bki.p(mo2Var, x13.p)).c();
                    this.x = true;
                    if (bf3.p(jC2, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                et5 et5Var2 = mo2Var.d0;
                if (et5Var2 != null) {
                    et5Var2.b();
                }
                if (mo2Var.e0) {
                    ((l76) bki.p(mo2Var, x13.h)).a(0);
                }
                mo2Var.s0 = true;
                p4g p4gVar2 = mo2Var.q0;
                if (p4gVar2 != null) {
                    p4gVar2.l(null);
                }
                mo2Var.q0 = null;
                mo2Var.p0 = null;
                return woiVar;
            default:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    long jC3 = ((fzi) bki.p(mo2Var, x13.p)).c();
                    this.x = true;
                    if (bf3.p(jC3, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                et5 et5Var3 = mo2Var.d0;
                if (et5Var3 == null) {
                    return woiVar;
                }
                et5Var3.b();
                return woiVar;
        }
    }
}
