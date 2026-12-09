package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sd9 extends ojg implements ut5 {
    public final /* synthetic */ float A;
    public boolean w;
    public final /* synthetic */ et5 x;
    public final /* synthetic */ e4a y;
    public final /* synthetic */ float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd9(et5 et5Var, e4a e4aVar, float f, float f2, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = et5Var;
        this.y = e4aVar;
        this.z = f;
        this.A = f2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((sd9) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new sd9(this.x, this.y, this.z, this.A, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            ba0 ba0VarW = e77.W(this.x);
            rd9 rd9Var = new rd9(this.y, this.z, this.A);
            this.w = true;
            Object objA = ba0VarW.a(rd9Var, this);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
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
