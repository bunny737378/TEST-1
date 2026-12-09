package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yfj extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ wgj y;
    public final /* synthetic */ cte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yfj(wgj wgjVar, cte cteVar, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = wgjVar;
        this.z = cteVar;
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
        return ((yfj) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        cte cteVar = this.z;
        wgj wgjVar = this.y;
        switch (b) {
            case 0:
                return new yfj(wgjVar, cteVar, ja3Var, (byte) 0);
            default:
                return new yfj(wgjVar, cteVar, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        cte cteVar = this.z;
        wgj wgjVar = this.y;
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
                b4k b4kVar = wgjVar.e;
                String str = cteVar.a;
                this.x = true;
                Object objE = b4kVar.e(str, this);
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
                b4k b4kVar2 = wgjVar.e;
                String str2 = cteVar.a;
                this.x = true;
                Object objD = b4kVar2.d(str2, this);
                return objD == jc3Var ? jc3Var : objD;
        }
    }
}
