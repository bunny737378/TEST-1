package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rse extends ojg implements gt5 {
    public final /* synthetic */ Integer A;
    public final /* synthetic */ Integer B;
    public final /* synthetic */ String C;
    public final /* synthetic */ Integer D;
    public final /* synthetic */ Double E;
    public final /* synthetic */ Boolean F;
    public final /* synthetic */ String G;
    public boolean w;
    public final /* synthetic */ ate x;
    public final /* synthetic */ String y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rse(ate ateVar, String str, String str2, Integer num, Integer num2, String str3, Integer num3, Double d, Boolean bool, String str4, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = ateVar;
        this.y = str;
        this.z = str2;
        this.A = num;
        this.B = num2;
        this.C = str3;
        this.D = num3;
        this.E = d;
        this.F = bool;
        this.G = str4;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((rse) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new rse(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            this.w = true;
            Object objJ = ate.j(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this);
            jc3 jc3Var = jc3.q;
            if (objJ == jc3Var) {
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
