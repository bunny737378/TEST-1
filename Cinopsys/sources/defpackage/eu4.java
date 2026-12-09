package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eu4 extends ojg implements gt5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ String B;
    public final /* synthetic */ Integer C;
    public final /* synthetic */ String D;
    public final /* synthetic */ String E;
    public final /* synthetic */ String F;
    public final /* synthetic */ Integer G;
    public final /* synthetic */ Double H;
    public final /* synthetic */ String I;
    public boolean w;
    public final /* synthetic */ wu4 x;
    public final /* synthetic */ String y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eu4(wu4 wu4Var, String str, int i, int i2, String str2, Integer num, String str3, String str4, String str5, Integer num2, Double d, String str6, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = wu4Var;
        this.y = str;
        this.z = i;
        this.A = i2;
        this.B = str2;
        this.C = num;
        this.D = str3;
        this.E = str4;
        this.F = str5;
        this.G = num2;
        this.H = d;
        this.I = str6;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((eu4) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new eu4(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            this.w = true;
            Object objG = wu4.g(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this);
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
