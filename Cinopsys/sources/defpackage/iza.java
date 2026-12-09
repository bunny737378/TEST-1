package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iza extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ qza y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iza(byte b, ja3 ja3Var, qza qzaVar) {
        super(2, ja3Var);
        this.w = b;
        this.y = qzaVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((iza) v(ja3Var, hc3Var)).x(woiVar);
                return jc3.q;
            case 1:
                return ((iza) v(ja3Var, hc3Var)).x(woiVar);
            case 2:
                return ((iza) v(ja3Var, hc3Var)).x(woiVar);
            case 3:
                return ((iza) v(ja3Var, hc3Var)).x(woiVar);
            default:
                return ((iza) v(ja3Var, hc3Var)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        qza qzaVar = this.y;
        switch (b) {
            case 0:
                return new iza((byte) 0, ja3Var, qzaVar);
            case 1:
                return new iza((byte) 1, ja3Var, qzaVar);
            case 2:
                return new iza((byte) 2, ja3Var, qzaVar);
            case 3:
                return new iza((byte) 3, ja3Var, qzaVar);
            default:
                return new iza((byte) 4, ja3Var, qzaVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        qza qzaVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        throw lra.f(obj);
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                oyc oycVar = qzaVar.u.j;
                fza fzaVar = new fza(qzaVar, (byte) 1);
                this.x = true;
                oycVar.q.a(fzaVar, this);
                return jc3Var;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    d98 d98Var = qzaVar.x;
                    this.x = true;
                    return d98Var.d(this) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    vxa vxaVar = new vxa(null, null);
                    this.x = true;
                    return qzaVar.m(vxaVar, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    bjg bjgVar = qzaVar.A;
                    this.x = true;
                    return bjgVar.d(this) == jc3Var ? jc3Var : woiVar;
                }
                if (z4) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    m62 m62Var = qzaVar.l;
                    this.x = true;
                    return m62Var.c(this) == jc3Var ? jc3Var : woiVar;
                }
                if (z5) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
