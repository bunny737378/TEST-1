package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qse extends ojg implements gt5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ Integer B;
    public final /* synthetic */ Boolean C;
    public final /* synthetic */ String D;
    public boolean w;
    public final /* synthetic */ ate x;
    public final /* synthetic */ String y;
    public final /* synthetic */ Integer z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qse(ate ateVar, String str, Integer num, String str2, Integer num2, Boolean bool, String str3, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = ateVar;
        this.y = str;
        this.z = num;
        this.A = str2;
        this.B = num2;
        this.C = bool;
        this.D = str3;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((qse) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new qse(this.x, this.y, this.z, this.A, this.B, this.C, this.D, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            this.w = true;
            Object objH = ate.h(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this);
            jc3 jc3Var = jc3.q;
            if (objH == jc3Var) {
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
