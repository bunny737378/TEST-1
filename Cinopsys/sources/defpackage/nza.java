package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nza extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ qza y;
    public final /* synthetic */ pl2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nza(qza qzaVar, pl2 pl2Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = qzaVar;
        this.z = pl2Var;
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
        return ((nza) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        pl2 pl2Var = this.z;
        qza qzaVar = this.y;
        switch (b) {
            case 0:
                return new nza(qzaVar, pl2Var, ja3Var, (byte) 0);
            default:
                return new nza(qzaVar, pl2Var, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        pl2 pl2Var = this.z;
        qza qzaVar = this.y;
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
                jwb jwbVar = qzaVar.v;
                String strName = pl2Var.name();
                this.x = true;
                return jwbVar.d("watched", strName, this) == jc3Var ? jc3Var : woiVar;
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
                jwb jwbVar2 = qzaVar.v;
                String strName2 = pl2Var.name();
                this.x = true;
                return jwbVar2.d("watchlist", strName2, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
