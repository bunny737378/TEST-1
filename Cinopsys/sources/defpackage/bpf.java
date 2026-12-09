package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bpf extends ojg implements gt5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ ih0 B;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ lpf y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bpf(lpf lpfVar, String str, String str2, ih0 ih0Var, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = lpfVar;
        this.z = str;
        this.A = str2;
        this.B = ih0Var;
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
        return ((bpf) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new bpf(this.y, this.z, this.A, this.B, ja3Var, (byte) 0);
            default:
                return new bpf(this.y, this.z, this.A, this.B, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ih0 ih0Var = this.B;
        String str = this.A;
        String str2 = this.z;
        lpf lpfVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.x = true;
                    int i = lpf.i;
                    return lpfVar.f(str2, str, ih0Var, this) == jc3Var ? jc3Var : woiVar;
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
                    this.x = true;
                    int i2 = lpf.i;
                    return lpfVar.g(str2, str, ih0Var, this) == jc3Var ? jc3Var : woiVar;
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
