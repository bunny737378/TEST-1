package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gsj extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ etj z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gsj(etj etjVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = etjVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((gsj) v((ja3) obj2, (n0a) obj)).x(woiVar);
            default:
                return ((gsj) v((ja3) obj2, (cze) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        etj etjVar = this.z;
        switch (b) {
            case 0:
                gsj gsjVar = new gsj(etjVar, ja3Var, (byte) 0);
                gsjVar.y = obj;
                return gsjVar;
            default:
                gsj gsjVar2 = new gsj(etjVar, ja3Var, (byte) 1);
                gsjVar2.y = obj;
                return gsjVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws xvj {
        byte b = this.w;
        etj etjVar = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                n0a n0aVar = (n0a) this.y;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                Object objJ = etjVar.j(n0aVar, this);
                return objJ == jc3Var ? jc3Var : objJ;
            default:
                cze czeVar = (cze) this.y;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                Object objK = etjVar.k(czeVar, this);
                return objK == jc3Var ? jc3Var : objK;
        }
    }
}
