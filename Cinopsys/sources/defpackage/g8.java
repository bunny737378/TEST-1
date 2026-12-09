package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g8 extends ojg implements gt5 {
    public final /* synthetic */ z8 A;
    public final /* synthetic */ t8 B;
    public final /* synthetic */ String C;
    public final /* synthetic */ int D;
    public t8 w;
    public boolean x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ ww4 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g8(boolean z, ww4 ww4Var, z8 z8Var, t8 t8Var, String str, int i, ja3 ja3Var) {
        super(1, ja3Var);
        this.y = z;
        this.z = ww4Var;
        this.A = z8Var;
        this.B = t8Var;
        this.C = str;
        this.D = i;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((g8) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new g8(this.y, this.z, this.A, this.B, this.C, this.D, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        t8 t8Var;
        t8 t8Var2;
        boolean z = this.x;
        int i = 0;
        if (!z) {
            d26.N(obj);
            boolean z2 = this.y;
            z8 z8Var = this.A;
            boolean z3 = z2 && this.z.b && ((w8) z8Var).b > 0;
            t8Var = this.B;
            if (z3) {
                k7 k7Var = t8Var.e;
                w8 w8Var = (w8) z8Var;
                String str = w8Var.a;
                int i2 = w8Var.b;
                this.w = t8Var;
                this.x = true;
                obj = leg.M0(this, new i7(this.C, this.D, str, i2, (ja3) null), k7Var.a, true, false);
                jc3 jc3Var = jc3.q;
                if (obj == jc3Var) {
                    return jc3Var;
                }
                t8Var2 = t8Var;
            } else {
                t8Var2 = t8Var;
            }
            x7 x7Var = t8.h;
            t8Var2.getClass();
            return new Integer(i);
        }
        if (!z) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        t8Var2 = this.w;
        d26.N(obj);
        if (((Boolean) obj).booleanValue()) {
            i = 1;
        } else {
            t8Var = t8Var2;
            t8Var2 = t8Var;
        }
        x7 x7Var2 = t8.h;
        t8Var2.getClass();
        return new Integer(i);
    }
}
