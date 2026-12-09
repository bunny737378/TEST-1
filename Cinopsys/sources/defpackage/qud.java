package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qud extends ojg implements gt5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ String B;
    public final /* synthetic */ String C;
    public final /* synthetic */ Integer D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ Double F;
    public boolean w;
    public final /* synthetic */ rud x;
    public final /* synthetic */ String y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qud(rud rudVar, String str, int i, int i2, String str2, String str3, Integer num, boolean z, Double d, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = rudVar;
        this.y = str;
        this.z = i;
        this.A = i2;
        this.B = str2;
        this.C = str3;
        this.D = num;
        this.E = z;
        this.F = d;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((qud) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new qud(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            this.w = true;
            Object objY = rud.y(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this);
            jc3 jc3Var = jc3.q;
            if (objY == jc3Var) {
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
