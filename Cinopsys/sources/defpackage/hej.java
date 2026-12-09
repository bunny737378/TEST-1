package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hej extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ oej y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hej(oej oejVar, long j, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = oejVar;
        this.z = j;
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
        return ((hej) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new hej(this.y, this.z, ja3Var, (byte) 0);
            default:
                return new hej(this.y, this.z, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        long j = this.z;
        oej oejVar = this.y;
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
                vdj vdjVar = oejVar.q;
                this.x = true;
                bm2 bm2Var = vdjVar.a;
                Object objE = bm2Var.e(qo6.c, bjb.k(j, "comments/", "/like"), d60.t, new qcj(bm2Var, (byte) 16), this);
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
                vdj vdjVar2 = oejVar.q;
                this.x = true;
                bm2 bm2Var2 = vdjVar2.a;
                Object objE2 = bm2Var2.e(qo6.f, bjb.k(j, "comments/", "/like"), d60.t, new qcj(bm2Var2, (byte) 20), this);
                return objE2 == jc3Var ? jc3Var : objE2;
        }
    }
}
