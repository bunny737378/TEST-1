package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g54 extends ojg implements gt5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ o54 y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g54(o54 o54Var, int i, String str, boolean z, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = o54Var;
        this.z = i;
        this.A = str;
        this.B = z;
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
        return ((g54) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new g54(this.y, this.z, this.A, this.B, ja3Var, (byte) 0);
            default:
                return new g54(this.y, this.z, this.A, this.B, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        o54 o54Var = this.y;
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
                p8g p8gVar = o54Var.d;
                this.x = true;
                Object objT = i53.T(p8gVar.e, new n8g(k8g.q, p8gVar, this.z, this.A, this.B, null), this);
                return objT == jc3Var ? jc3Var : objT;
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
                p8g p8gVar2 = o54Var.d;
                this.x = true;
                Object objT2 = i53.T(p8gVar2.e, new n8g(k8g.t, p8gVar2, this.z, this.A, this.B, null), this);
                return objT2 == jc3Var ? jc3Var : objT2;
        }
    }
}
