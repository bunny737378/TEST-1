package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oud extends ojg implements gt5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ Integer B;
    public boolean w;
    public final /* synthetic */ rud x;
    public final /* synthetic */ String y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oud(rud rudVar, String str, int i, String str2, Integer num, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = rudVar;
        this.y = str;
        this.z = i;
        this.A = str2;
        this.B = num;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((oud) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new oud(this.x, this.y, this.z, this.A, this.B, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            this.w = true;
            Object objG = rud.g(this.x, this.y, this.z, this.A, this.B, this);
            jc3 jc3Var = jc3.q;
            if (objG == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
