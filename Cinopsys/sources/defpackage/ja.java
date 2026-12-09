package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ja extends ojg implements ut5 {
    public final /* synthetic */ b35 A;
    public final /* synthetic */ w81 B;
    public final /* synthetic */ boolean C;
    public final /* synthetic */ int D;
    public final /* synthetic */ float E;
    public x9 w;
    public b35 x;
    public byte y;
    public final /* synthetic */ x9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja(x9 x9Var, b35 b35Var, w81 w81Var, boolean z, int i, float f, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = x9Var;
        this.A = b35Var;
        this.B = w81Var;
        this.C = z;
        this.D = i;
        this.E = f;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((ja) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new ja(this.z, this.A, this.B, this.C, this.D, this.E, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        x9 x9Var;
        b35 b35Var;
        byte b = this.y;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            this.y = (byte) 1;
            if (bf3.p(100L, this) != jc3Var) {
            }
            return jc3Var;
        }
        if (b == 1) {
            d26.N(obj);
        } else {
            if (b != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b35Var = this.x;
            x9Var = this.w;
            d26.N(obj);
        }
        x9Var.p(b35Var, obj);
        return woi.a;
        ac3 ac3Var = pa.a;
        w81 w81Var = this.B;
        boolean z = this.C;
        b35 b35Var2 = this.A;
        ia iaVar = new ia(w81Var, z, b35Var2, this.D, this.E, null, (byte) 1);
        x9 x9Var2 = this.z;
        this.w = x9Var2;
        this.x = b35Var2;
        this.y = (byte) 2;
        obj = i53.T(ac3Var, iaVar, this);
        if (obj != jc3Var) {
            x9Var = x9Var2;
            b35Var = b35Var2;
            x9Var.p(b35Var, obj);
            return woi.a;
        }
        return jc3Var;
    }
}
