package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class na extends ojg implements ut5 {
    public final /* synthetic */ float A;
    public boolean w;
    public final /* synthetic */ w81 x;
    public final /* synthetic */ int y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na(float f, int i, w81 w81Var, ja3 ja3Var, boolean z) {
        super(2, ja3Var);
        this.x = w81Var;
        this.y = i;
        this.z = z;
        this.A = f;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((na) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new na(this.A, this.y, this.x, ja3Var, this.z);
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
        s81 s81Var = t81.a;
        this.w = true;
        Object objB = t81.b(this.x, this.y, this.z, this.A, this);
        jc3 jc3Var = jc3.q;
        return objB == jc3Var ? jc3Var : objB;
    }
}
