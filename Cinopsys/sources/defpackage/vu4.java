package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vu4 extends ojg implements gt5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ int B;
    public final /* synthetic */ String C;
    public final /* synthetic */ String D;
    public final /* synthetic */ Integer E;
    public final /* synthetic */ String F;
    public final /* synthetic */ boolean G;
    public final /* synthetic */ Double H;
    public boolean w;
    public final /* synthetic */ wu4 x;
    public final /* synthetic */ String y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu4(wu4 wu4Var, String str, int i, int i2, int i3, String str2, String str3, Integer num, String str4, boolean z, Double d, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = wu4Var;
        this.y = str;
        this.z = i;
        this.A = i2;
        this.B = i3;
        this.C = str2;
        this.D = str3;
        this.E = num;
        this.F = str4;
        this.G = z;
        this.H = d;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((vu4) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new vu4(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            this.w = true;
            Object objN = wu4.N(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this);
            jc3 jc3Var = jc3.q;
            if (objN == jc3Var) {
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
