package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uf1 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ lqh y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uf1(lqh lqhVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = lqhVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((uf1) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                uf1 uf1Var = new uf1(this.y, (ja3) obj2, (byte) 1);
                uf1Var.x = zBooleanValue;
                uf1Var.x(woiVar);
                return woiVar;
            case 2:
                return ((uf1) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((uf1) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        lqh lqhVar = this.y;
        switch (b) {
            case 0:
                return new uf1(lqhVar, ja3Var, (byte) 0);
            case 1:
                uf1 uf1Var = new uf1(lqhVar, ja3Var, (byte) 1);
                uf1Var.x = ((Boolean) obj).booleanValue();
                return uf1Var;
            case 2:
                return new uf1(lqhVar, ja3Var, (byte) 2);
            default:
                return new uf1(lqhVar, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        k4a k4aVar = k4a.q;
        woi woiVar = woi.a;
        lqh lqhVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.x = true;
                    if (lqhVar.c(k4aVar, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 1:
                boolean z2 = this.x;
                d26.N(obj);
                if (!z2) {
                    lqhVar.a();
                }
                return woiVar;
            case 2:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    if (lqhVar.c(k4a.t, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            default:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    this.x = true;
                    if (lqhVar.c(k4aVar, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
        }
    }
}
