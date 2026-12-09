package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fxb extends ojg implements vt5 {
    public final /* synthetic */ ixb A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fxb(ja3 ja3Var, ixb ixbVar, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = ixbVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        ixb ixbVar = this.A;
        sg5 sg5Var = (sg5) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                fxb fxbVar = new fxb(ja3Var, ixbVar, (byte) 0);
                fxbVar.y = sg5Var;
                fxbVar.z = obj2;
                return fxbVar.x(woiVar);
            case 1:
                fxb fxbVar2 = new fxb(ja3Var, ixbVar, (byte) 1);
                fxbVar2.y = sg5Var;
                fxbVar2.z = obj2;
                return fxbVar2.x(woiVar);
            default:
                fxb fxbVar3 = new fxb(ja3Var, ixbVar, (byte) 2);
                fxbVar3.y = sg5Var;
                fxbVar3.z = obj2;
                return fxbVar3.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        rg5 ba0Var;
        rg5 ba0Var2;
        byte b = this.w;
        woi woiVar = woi.a;
        ixb ixbVar = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                sg5 sg5Var = this.y;
                Object obj2 = this.z;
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
                cc8 cc8VarC = ixbVar.e.c((wv0) obj2);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var, cc8VarC, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                sg5 sg5Var2 = this.y;
                Object obj3 = this.z;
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
                xyb xybVar = (xyb) ixbVar.l.get((wv0) obj3);
                if (xybVar == null || (ba0Var = xybVar.s()) == null) {
                    ba0Var = new ba0(null, (byte) 7);
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var2, ba0Var, this) == jc3Var ? jc3Var : woiVar;
            default:
                sg5 sg5Var3 = this.y;
                Object obj4 = this.z;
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
                xyb xybVar2 = (xyb) ixbVar.l.get((wv0) obj4);
                if (xybVar2 == null || (ba0Var2 = xybVar2.e()) == null) {
                    ba0Var2 = new ba0(null, (byte) 7);
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var3, ba0Var2, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
