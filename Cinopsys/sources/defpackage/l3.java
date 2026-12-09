package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l3 extends ojg implements ut5 {
    public boolean w;
    public final /* synthetic */ xqd x;
    public final /* synthetic */ float y;
    public final /* synthetic */ float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(xqd xqdVar, float f, float f2, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = xqdVar;
        this.y = f;
        this.z = f2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((l3) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new l3(this.x, this.y, this.z, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(this.y)) << 32) | (((long) Float.floatToRawIntBits(this.z)) & 4294967295L);
            this.w = true;
            Object objL = bv3.L(this.x.j0, jFloatToRawIntBits, this);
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
