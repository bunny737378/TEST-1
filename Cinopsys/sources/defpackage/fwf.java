package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fwf extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ hwf y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fwf(hwf hwfVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = hwfVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                return ((fwf) v(ja3Var, hc3Var)).x(woiVar);
            case 1:
                ((fwf) v(ja3Var, hc3Var)).x(woiVar);
                return jc3.q;
            default:
                return ((fwf) v(ja3Var, hc3Var)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        hwf hwfVar = this.y;
        switch (b) {
            case 0:
                return new fwf(hwfVar, ja3Var, (byte) 0);
            case 1:
                return new fwf(hwfVar, ja3Var, (byte) 1);
            default:
                return new fwf(hwfVar, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        hwf hwfVar = this.y;
        jc3 jc3Var = jc3.q;
        byte b2 = 1;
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
                rg5 rg5VarA0 = leg.a0(new my0(jn4.D(hwfVar.c.a.a, new String[]{"smart_lists"}, new pse(null, (byte) 18)), hwfVar, (byte) 25));
                cwf cwfVar = new cwf(hwfVar, (byte) 0);
                this.x = true;
                return rg5VarA0.a(cwfVar, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        throw lra.f(obj);
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                oyc oycVar = hwfVar.d.b;
                cwf cwfVar2 = new cwf(hwfVar, b2);
                this.x = true;
                oycVar.q.a(cwfVar2, this);
                return jc3Var;
            default:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    qwf qwfVar = hwfVar.d;
                    this.x = true;
                    return jn4.E(qwfVar.a, new pse(2, null, (byte) 19), this) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
