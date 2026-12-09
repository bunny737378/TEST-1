package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e8 extends ojg implements gt5 {
    public final /* synthetic */ t8 A;
    public final /* synthetic */ int B;
    public final /* synthetic */ dd3 C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte w;
    public int x;
    public t8 y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e8(t8 t8Var, int i, Object obj, dd3 dd3Var, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.A = t8Var;
        this.B = i;
        this.D = obj;
        this.C = dd3Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((e8) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new e8(this.A, this.B, (z8) this.D, this.C, ja3Var, (byte) 0);
            default:
                return new e8(this.A, this.B, (String) this.D, this.C, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int iB;
        int i;
        int iB2;
        byte b = this.w;
        Object obj2 = this.D;
        int i2 = this.B;
        t8 t8Var = this.A;
        dd3 dd3Var = this.C;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                boolean z = this.z;
                if (!z) {
                    d26.N(obj);
                    iB = m8.B(dd3Var, s6.I);
                    k7 k7Var = t8Var.e;
                    String str = ((x8) ((z8) obj2)).e;
                    this.y = t8Var;
                    this.x = iB;
                    this.z = true;
                    obj = leg.M0(this, new c7(i2, str, ja3Var, (byte) 6), k7Var.a, true, false);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    iB = this.x;
                    t8Var = this.y;
                    d26.N(obj);
                }
                i = obj == null ? 0 : 1;
                x7 x7Var = t8.h;
                t8Var.getClass();
                return new Integer(iB - i);
            default:
                boolean z2 = this.z;
                if (!z2) {
                    d26.N(obj);
                    iB2 = m8.B(dd3Var, s6.J);
                    k7 k7Var2 = t8Var.e;
                    this.y = t8Var;
                    this.x = iB2;
                    this.z = true;
                    obj = leg.M0(this, new c7(i2, (String) obj2, ja3Var, (byte) 2), k7Var2.a, true, false);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    iB2 = this.x;
                    t8Var = this.y;
                    d26.N(obj);
                }
                i = obj == null ? 0 : 1;
                x7 x7Var2 = t8.h;
                t8Var.getClass();
                return new Integer(iB2 - i);
        }
    }
}
