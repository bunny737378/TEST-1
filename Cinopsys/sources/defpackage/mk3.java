package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mk3 extends ojg implements gt5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ String B;
    public final /* synthetic */ String C;
    public final /* synthetic */ long D;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ qk3 y;
    public final /* synthetic */ wh9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mk3(byte b, int i, long j, ja3 ja3Var, qk3 qk3Var, wh9 wh9Var, String str, String str2) {
        super(1, ja3Var);
        this.w = b;
        this.y = qk3Var;
        this.z = wh9Var;
        this.A = i;
        this.B = str;
        this.C = str2;
        this.D = j;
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
        return ((mk3) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new mk3((byte) 0, this.A, this.D, ja3Var, this.y, this.z, this.B, this.C);
            default:
                return new mk3((byte) 1, this.A, this.D, ja3Var, this.y, this.z, this.B, this.C);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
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
                this.x = true;
                qk3 qk3Var = this.y;
                qk3Var.getClass();
                Object objA = jk3.a(qk3Var, this.z, this.A, this.B, this.C, this.D, this);
                return objA == jc3Var ? jc3Var : objA;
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
                this.x = true;
                qk3 qk3Var2 = this.y;
                qk3Var2.getClass();
                Object objB = jk3.b(qk3Var2, this.z, this.A, this.B, this.C, this.D, this);
                return objB == jc3Var ? jc3Var : objB;
        }
    }
}
