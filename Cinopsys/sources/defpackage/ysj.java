package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ysj extends ojg implements gt5 {
    public final /* synthetic */ long A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ etj y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ysj(etj etjVar, String str, long j, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = etjVar;
        this.z = str;
        this.A = j;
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
        return ((ysj) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new ysj(this.y, this.z, this.A, ja3Var, (byte) 0);
            default:
                return new ysj(this.y, this.z, this.A, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        long j = this.A;
        String str = this.z;
        etj etjVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    mv9 mv9Var = etjVar.i;
                    this.x = true;
                    return mv9Var.F(str, j, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    ate ateVar = etjVar.h;
                    this.x = true;
                    return ateVar.Q(j, this, str) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
