package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z2e extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ z3e y;
    public final /* synthetic */ p2e z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z2e(z3e z3eVar, p2e p2eVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = z3eVar;
        this.z = p2eVar;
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
        }
        return ((z2e) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        p2e p2eVar = this.z;
        z3e z3eVar = this.y;
        switch (b) {
            case 0:
                return new z2e(z3eVar, p2eVar, ja3Var, (byte) 0);
            default:
                return new z2e(z3eVar, p2eVar, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        z3e z3eVar = this.y;
        jc3 jc3Var = jc3.q;
        p2e p2eVar = this.z;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    int i = p2eVar.F + 1;
                    this.x = true;
                    return z3eVar.l(i, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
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
                jwb jwbVar = z3eVar.s;
                String strK = dbb.K(z3eVar.u);
                String strM = cg5.m(p2eVar.o.name(), ":", p2eVar.p.name());
                this.x = true;
                return jwbVar.g(strK, strM, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
