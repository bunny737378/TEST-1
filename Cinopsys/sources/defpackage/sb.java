package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sb extends ojg implements ut5 {
    public final /* synthetic */ long A;
    public boolean w;
    public final /* synthetic */ cqc x;
    public final /* synthetic */ float y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb(cqc cqcVar, float f, boolean z, long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = cqcVar;
        this.y = f;
        this.z = z;
        this.A = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((sb) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new sb(this.x, this.y, this.z, this.A, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            long j = this.A;
            float f = this.y;
            int i = z6.c;
            int iF = z6.f(u6e.X(((int) (j >> 32)) / f, ((int) (j & 4294967295L)) / f, 0.0f, 0.0f, false).c + 0.0f, f);
            this.w = true;
            Object objL = z6.l(this.x, f, this.z, iF, this);
            jc3 jc3Var = jc3.q;
            if (objL == jc3Var) {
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
