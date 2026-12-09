package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j8 extends ojg implements gt5 {
    public final /* synthetic */ t8 A;
    public final /* synthetic */ int B;
    public boolean w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ ww4 y;
    public final /* synthetic */ z8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8(boolean z, ww4 ww4Var, z8 z8Var, t8 t8Var, int i, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = z;
        this.y = ww4Var;
        this.z = z8Var;
        this.A = t8Var;
        this.B = i;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((j8) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new j8(this.x, this.y, this.z, this.A, this.B, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int iIntValue;
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            iIntValue = 0;
            if (this.x && this.y.d == 1) {
                w8 w8Var = (w8) this.z;
                if (w8Var.h) {
                    k7 k7Var = this.A.e;
                    String str = w8Var.a;
                    this.w = true;
                    obj = leg.M0(this, new b7(this.B, "show", str, (ja3) null, (byte) 0), k7Var.a, true, false);
                    jc3 jc3Var = jc3.q;
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                }
            }
            return new Integer(iIntValue);
        }
        if (!z) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        iIntValue = ((Number) obj).intValue();
        return new Integer(iIntValue);
    }
}
