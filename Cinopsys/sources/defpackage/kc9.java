package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kc9 extends ojg implements gt5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ String B;
    public boolean w;
    public final /* synthetic */ cd9 x;
    public final /* synthetic */ int y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc9(cd9 cd9Var, int i, int i2, int i3, String str, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = cd9Var;
        this.y = i;
        this.z = i2;
        this.A = i3;
        this.B = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((kc9) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new kc9(this.x, this.y, this.z, this.A, this.B, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        if (z) {
            if (z) {
                d26.N(obj);
                return obj;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        zmh zmhVar = this.x.e;
        this.w = true;
        Object objB = zmhVar.b(this.y, this.z, this.A, this, this.B);
        jc3 jc3Var = jc3.q;
        return objB == jc3Var ? jc3Var : objB;
    }
}
