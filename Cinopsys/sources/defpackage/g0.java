package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g0 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ i0 y;
    public final /* synthetic */ oqb z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g0(i0 i0Var, oqb oqbVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = i0Var;
        this.z = oqbVar;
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
        return ((g0) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        oqb oqbVar = this.z;
        i0 i0Var = this.y;
        switch (b) {
            case 0:
                return new g0(i0Var, oqbVar, ja3Var, (byte) 0);
            case 1:
                return new g0(i0Var, oqbVar, ja3Var, (byte) 1);
            case 2:
                return new g0(i0Var, oqbVar, ja3Var, (byte) 2);
            default:
                return new g0(i0Var, oqbVar, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        oqb oqbVar = this.z;
        i0 i0Var = this.y;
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
                c3a c3aVar = i0Var.I;
                if (c3aVar == null) {
                    return woiVar;
                }
                nqb nqbVar = new nqb(oqbVar);
                this.x = true;
                return c3aVar.b(nqbVar, this) == jc3Var ? jc3Var : woiVar;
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
                c3a c3aVar2 = i0Var.I;
                if (c3aVar2 == null) {
                    return woiVar;
                }
                nqb nqbVar2 = new nqb(oqbVar);
                this.x = true;
                return c3aVar2.b(nqbVar2, this) == jc3Var ? jc3Var : woiVar;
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
                c3a c3aVar3 = i0Var.I;
                if (c3aVar3 == null) {
                    return woiVar;
                }
                this.x = true;
                return c3aVar3.b(oqbVar, this) == jc3Var ? jc3Var : woiVar;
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
                c3a c3aVar4 = i0Var.I;
                if (c3aVar4 == null) {
                    return woiVar;
                }
                pqb pqbVar = new pqb(oqbVar);
                this.x = true;
                return c3aVar4.b(pqbVar, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
