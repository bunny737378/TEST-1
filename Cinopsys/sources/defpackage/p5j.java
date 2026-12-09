package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p5j extends ojg implements wt5 {
    public /* synthetic */ ut4 w;
    public /* synthetic */ int x;
    public /* synthetic */ int y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5j(int i, ja3 ja3Var) {
        super(4, ja3Var);
        this.z = i;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        p5j p5jVar = new p5j(this.z, (ja3) obj4);
        p5jVar.w = (ut4) obj;
        p5jVar.x = iIntValue;
        p5jVar.y = iIntValue2;
        return p5jVar.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int i;
        ut4 ut4Var = this.w;
        int i2 = this.x;
        int i3 = this.y;
        d26.N(obj);
        int i4 = i2 > 0 ? i2 : i3;
        if (i2 != 0 || (i = ut4Var.a) <= 0) {
            i = ut4Var.b;
        }
        return new h0e(this.z, i, i4, (Integer) null, (Double) null, false, (Integer) null, 0, 504);
    }
}
