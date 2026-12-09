package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pec extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ yec y;
    public final /* synthetic */ i1g z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pec(yec yecVar, i1g i1gVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = yecVar;
        this.z = i1gVar;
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
        }
        return ((pec) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        i1g i1gVar = this.z;
        yec yecVar = this.y;
        switch (b) {
            case 0:
                return new pec(yecVar, i1gVar, ja3Var, (byte) 0);
            case 1:
                return new pec(yecVar, i1gVar, ja3Var, (byte) 1);
            default:
                return new pec(yecVar, i1gVar, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        i1g i1gVar = this.z;
        yec yecVar = this.y;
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
                q6c q6cVar = yecVar.h;
                String strName = ((lcc) yecVar.R.getValue()).R0.a.name();
                this.x = true;
                return q6cVar.G(strName, i1gVar, this) == jc3Var ? jc3Var : woiVar;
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
                q6c q6cVar2 = yecVar.h;
                String strName2 = ((lcc) yecVar.R.getValue()).Z.a.name();
                this.x = true;
                return q6cVar2.S(strName2, i1gVar, this) == jc3Var ? jc3Var : woiVar;
            default:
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
                q6c q6cVar3 = yecVar.h;
                String strName3 = ((lcc) yecVar.R.getValue()).T.a.name();
                this.x = true;
                return q6cVar3.w(strName3, i1gVar, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
