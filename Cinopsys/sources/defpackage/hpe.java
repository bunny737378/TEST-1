package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hpe extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ ipe y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hpe(ipe ipeVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = ipeVar;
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
        }
        return ((hpe) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new hpe(this.y, ja3Var, (byte) 0);
            case 1:
                return new hpe(this.y, ja3Var, (byte) 1);
            case 2:
                return new hpe(this.y, ja3Var, (byte) 2);
            default:
                return new hpe(this.y, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        ipe ipeVar = this.y;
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
                yz yzVar = (yz) ipeVar.u.getValue();
                Float f = new Float(ipeVar.q);
                this.x = true;
                return yz.a(yzVar, f, null, null, null, this, 14) == jc3Var ? jc3Var : woiVar;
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
                yz yzVar2 = (yz) ipeVar.v.getValue();
                Float f2 = new Float(ipeVar.r);
                this.x = true;
                return yz.a(yzVar2, f2, null, null, null, this, 14) == jc3Var ? jc3Var : woiVar;
            case 2:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yz yzVar3 = (yz) ipeVar.x.getValue();
                wl2 wl2Var = new wl2(ipeVar.s);
                this.x = true;
                return yz.a(yzVar3, wl2Var, null, null, null, this, 14) == jc3Var ? jc3Var : woiVar;
            default:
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
                yz yzVar4 = (yz) ipeVar.y.getValue();
                yfi yfiVar = new yfi(ipeVar.t);
                this.x = true;
                return yz.a(yzVar4, yfiVar, null, null, null, this, 14) == jc3Var ? jc3Var : woiVar;
        }
    }
}
