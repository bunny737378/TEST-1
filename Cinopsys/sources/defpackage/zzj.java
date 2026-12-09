package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zzj extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ k0k y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zzj(k0k k0kVar, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = k0kVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((zzj) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        k0k k0kVar = this.y;
        switch (b) {
            case 0:
                return new zzj(k0kVar, ja3Var, (byte) 0);
            default:
                return new zzj(k0kVar, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        k0k k0kVar = this.y;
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
                tzj tzjVar = k0kVar.a;
                this.x = true;
                bm2 bm2Var = tzjVar.a;
                Object objE = bm2Var.e(qo6.b, "account/followers/requests", tw.v, new drj(bm2Var, (byte) 14), this);
                return objE == jc3Var ? jc3Var : objE;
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
                tzj tzjVar2 = k0kVar.a;
                this.x = true;
                bm2 bm2Var2 = tzjVar2.a;
                Object objE2 = bm2Var2.e(qo6.b, "account/following/requests", tw.v, new drj(bm2Var2, (byte) 15), this);
                return objE2 == jc3Var ? jc3Var : objE2;
        }
    }
}
