package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wa8 extends ojg implements ut5 {
    public final /* synthetic */ za8 A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ ya8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wa8(ya8 ya8Var, za8 za8Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = ya8Var;
        this.A = za8Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((wa8) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        za8 za8Var = this.A;
        ya8 ya8Var = this.z;
        switch (b) {
            case 0:
                wa8 wa8Var = new wa8(ya8Var, za8Var, ja3Var, (byte) 0);
                wa8Var.y = obj;
                return wa8Var;
            case 1:
                wa8 wa8Var2 = new wa8(ya8Var, za8Var, ja3Var, (byte) 1);
                wa8Var2.y = obj;
                return wa8Var2;
            default:
                wa8 wa8Var3 = new wa8(ya8Var, za8Var, ja3Var, (byte) 2);
                wa8Var3.y = obj;
                return wa8Var3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        za8 za8Var = this.A;
        ya8 ya8Var = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.y;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    ts0 ts0Var = ya8Var.b;
                    this.y = null;
                    this.x = true;
                    obj = ts0Var.W(bjdVar, za8Var, this);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return new Long(((Number) obj).longValue());
            case 1:
                bjd bjdVar2 = (bjd) this.y;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    ts0 ts0Var2 = ya8Var.c;
                    this.y = null;
                    this.x = true;
                    obj = ts0Var2.W(bjdVar2, za8Var, this);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return new Long(((Number) obj).longValue());
            default:
                bjd bjdVar3 = (bjd) this.y;
                boolean z3 = this.x;
                woi woiVar = woi.a;
                if (!z3) {
                    d26.N(obj);
                    jk2 jk2Var = ya8Var.d;
                    this.y = null;
                    this.x = true;
                    jk2Var.E(bjdVar3, za8Var);
                    if (woiVar == jc3Var) {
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
        }
    }
}
