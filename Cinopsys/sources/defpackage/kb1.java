package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kb1 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ nb1 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kb1(nb1 nb1Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = nb1Var;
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
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((kb1) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        nb1 nb1Var = this.y;
        switch (b) {
            case 0:
                return new kb1(nb1Var, ja3Var, (byte) 0);
            case 1:
                return new kb1(nb1Var, ja3Var, (byte) 1);
            case 2:
                return new kb1(nb1Var, ja3Var, (byte) 2);
            case 3:
                return new kb1(nb1Var, ja3Var, (byte) 3);
            case 4:
                return new kb1(nb1Var, ja3Var, (byte) 4);
            default:
                return new kb1(nb1Var, ja3Var, (byte) 5);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        nb1 nb1Var = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yz yzVar = nb1Var.h;
                Float f = new Float(260.0f);
                tji tjiVarO0 = ayc.o0(260, 0, ol4.d, 2);
                this.x = true;
                return yz.a(yzVar, f, tjiVarO0, null, null, this, 12) == jc3Var ? jc3Var : woiVar;
            case 1:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yz yzVar2 = nb1Var.d.e;
                rma rmaVar = new rma(0L);
                x3g x3gVar = new x3g(1.0f, 380.0f, new rma(4575657222473777152L));
                this.x = true;
                return yz.a(yzVar2, rmaVar, x3gVar, null, null, this, 12) == jc3Var ? jc3Var : woiVar;
            case 2:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ba0 ba0VarW = e77.W(new ia1(nb1Var, (byte) 7));
                z61 z61Var = new z61(2, null, (byte) 1);
                this.x = true;
                Object objW = bf3.w(ba0VarW, z61Var, this);
                return objW == jc3Var ? jc3Var : objW;
            case 3:
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yz yzVar3 = nb1Var.g;
                Float f2 = new Float(620.0f);
                tji tjiVarO1 = ayc.o0(620, 0, ol4.d, 2);
                this.x = true;
                return yz.a(yzVar3, f2, tjiVarO1, null, null, this, 12) == jc3Var ? jc3Var : woiVar;
            case 4:
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    this.x = true;
                    if (bf3.p(380L, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z5) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                kb9 kb9Var = nb1Var.k;
                if (kb9Var == null) {
                    return woiVar;
                }
                kb9Var.d();
                return woiVar;
            default:
                boolean z6 = this.x;
                if (z6) {
                    if (z6) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yz yzVar4 = nb1Var.d.e;
                rma rmaVar2 = new rma(0L);
                x3g x3gVar2 = new x3g(1.0f, 380.0f, new rma(4575657222473777152L));
                this.x = true;
                return yz.a(yzVar4, rmaVar2, x3gVar2, null, null, this, 12) == jc3Var ? jc3Var : woiVar;
        }
    }
}
