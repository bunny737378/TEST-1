package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mah extends ojg implements ut5 {
    public final /* synthetic */ e4a A;
    public final /* synthetic */ e4a B;
    public boolean w;
    public final /* synthetic */ go x;
    public final /* synthetic */ float y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mah(go goVar, float f, boolean z, e4a e4aVar, e4a e4aVar2, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = goVar;
        this.y = f;
        this.z = z;
        this.A = e4aVar;
        this.B = e4aVar2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((mah) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new mah(this.x, this.y, this.z, this.A, this.B, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            z2a z2aVar = oah.a;
            e4a e4aVar = this.A;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (((rma) e4aVar.getValue()).a >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (((rma) e4aVar.getValue()).a & 4294967295L));
            long j = ((r47) this.B.getValue()).a;
            ryf ryfVar = new ryf(0);
            this.w = true;
            Object objW = oah.w(this.x, fIntBitsToFloat, fIntBitsToFloat2, this.y, this.z, j, ryfVar, this);
            jc3 jc3Var = jc3.q;
            if (objW == jc3Var) {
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
