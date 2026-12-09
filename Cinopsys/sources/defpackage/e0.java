package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e0 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ c3a y;
    public final /* synthetic */ oqb z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(oqb oqbVar, c3a c3aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.z = oqbVar;
        this.y = c3aVar;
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
            case 5:
                break;
            case 6:
                break;
        }
        return ((e0) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        oqb oqbVar = this.z;
        c3a c3aVar = this.y;
        switch (b) {
            case 0:
                return new e0(oqbVar, c3aVar, ja3Var);
            case 1:
                return new e0(c3aVar, oqbVar, ja3Var, (byte) 1);
            case 2:
                return new e0(c3aVar, oqbVar, ja3Var, (byte) 2);
            case 3:
                return new e0(c3aVar, oqbVar, ja3Var, (byte) 3);
            case 4:
                return new e0(c3aVar, oqbVar, ja3Var, (byte) 4);
            case 5:
                return new e0(c3aVar, oqbVar, ja3Var, (byte) 5);
            case 6:
                return new e0(c3aVar, oqbVar, ja3Var, (byte) 6);
            default:
                return new e0(c3aVar, oqbVar, ja3Var, (byte) 7);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        oqb oqbVar = this.z;
        c3a c3aVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    pqb pqbVar = new pqb(oqbVar);
                    this.x = true;
                    return c3aVar.b(pqbVar, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    return c3aVar.b(oqbVar, this) == jc3Var ? jc3Var : woiVar;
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
                    this.x = true;
                    return c3aVar.b(oqbVar, this) == jc3Var ? jc3Var : woiVar;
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
                    this.x = true;
                    return c3aVar.b(oqbVar, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z4) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    nqb nqbVar = new nqb(oqbVar);
                    this.x = true;
                    return c3aVar.b(nqbVar, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z5) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    pqb pqbVar2 = new pqb(oqbVar);
                    this.x = true;
                    return c3aVar.b(pqbVar2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z6) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    nqb nqbVar2 = new nqb(oqbVar);
                    this.x = true;
                    return c3aVar.b(nqbVar2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z7) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z8 = this.x;
                if (!z8) {
                    d26.N(obj);
                    nqb nqbVar3 = new nqb(oqbVar);
                    this.x = true;
                    return c3aVar.b(nqbVar3, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z8) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(c3a c3aVar, oqb oqbVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = c3aVar;
        this.z = oqbVar;
    }
}
