package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fld extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ jld y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fld(jld jldVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = jldVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                return ((fld) v(ja3Var, hc3Var)).x(woiVar);
            case 1:
                ((fld) v(ja3Var, hc3Var)).x(woiVar);
                return jc3.q;
            default:
                return ((fld) v(ja3Var, hc3Var)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        jld jldVar = this.y;
        switch (b) {
            case 0:
                return new fld(jldVar, ja3Var, (byte) 0);
            case 1:
                return new fld(jldVar, ja3Var, (byte) 1);
            default:
                return new fld(jldVar, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        jld jldVar = this.y;
        jc3 jc3Var = jc3.q;
        byte b2 = 1;
        ja3 ja3Var = null;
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
                rg5 rg5VarA0 = leg.a0(new my0(jn4.D(jldVar.c.a.a, new String[]{"saved_filters"}, new fv9(ja3Var, (byte) 15)), jldVar, (byte) 21));
                bld bldVar = new bld(jldVar, (byte) 0);
                this.x = true;
                return rg5VarA0.a(bldVar, this) == jc3Var ? jc3Var : woiVar;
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
                oyc oycVar = jldVar.d.b;
                bld bldVar2 = new bld(jldVar, b2);
                this.x = true;
                oycVar.q.a(bldVar2, this);
                return jc3Var;
            default:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    qwf qwfVar = jldVar.d;
                    this.x = true;
                    return jn4.E(qwfVar.a, new pse(2, ja3Var, (byte) 19), this) == jc3Var ? jc3Var : woiVar;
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
