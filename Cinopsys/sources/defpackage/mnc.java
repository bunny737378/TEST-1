package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mnc extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ qnc y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mnc(qnc qncVar, String str, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = qncVar;
        this.z = str;
        this.A = i;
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
        return ((mnc) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new mnc(this.y, this.z, this.A, ja3Var, (byte) 0);
            case 1:
                return new mnc(this.y, this.z, this.A, ja3Var, (byte) 1);
            default:
                return new mnc(this.y, this.z, this.A, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        Object obj2 = woi.a;
        int i = this.A;
        String str = this.z;
        jc3 jc3Var = jc3.q;
        qnc qncVar = this.y;
        switch (b) {
            case 0:
                boolean z = this.x;
                try {
                    if (!z) {
                        d26.N(obj);
                        lxc lxcVar = qncVar.f;
                        this.x = true;
                        if (lxcVar.B(str, i, true, this) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (Exception unused) {
                    qncVar.A(pni.a);
                    return obj2;
                }
            case 1:
                boolean z2 = this.x;
                try {
                    if (!z2) {
                        d26.N(obj);
                        vd6 vd6Var = qncVar.k;
                        this.x = true;
                        if (vd6Var.t(i, this, str) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (Exception unused2) {
                    qncVar.A(sni.a);
                    return obj2;
                }
            default:
                boolean z3 = this.x;
                try {
                    if (!z3) {
                        d26.N(obj);
                        w6j w6jVar = qncVar.g;
                        this.x = true;
                        if (w6jVar.U(str, i, true, this) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z3) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (Exception unused3) {
                    qncVar.A(oni.a);
                    return obj2;
                }
        }
    }
}
