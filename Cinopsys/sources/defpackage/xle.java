package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xle extends ojg implements ut5 {
    public final /* synthetic */ kb0 A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ cme y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xle(cme cmeVar, String str, kb0 kb0Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = cmeVar;
        this.z = str;
        this.A = kb0Var;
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
        return ((xle) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new xle(this.y, this.z, this.A, ja3Var, (byte) 0);
            default:
                return new xle(this.y, this.z, this.A, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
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
                cme cmeVar = this.y;
                wle wleVar = new wle(cmeVar, this.z, this.A, null, (byte) 0);
                this.x = true;
                Object objS = cmeVar.s(wleVar, this);
                return objS == jc3Var ? jc3Var : objS;
            default:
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
                cme cmeVar2 = this.y;
                wle wleVar2 = new wle(cmeVar2, this.z, this.A, null, (byte) 1);
                this.x = true;
                Object objS2 = cmeVar2.s(wleVar2, this);
                return objS2 == jc3Var ? jc3Var : objS2;
        }
    }
}
