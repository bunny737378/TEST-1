package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h8 extends ojg implements gt5 {
    public final /* synthetic */ z8 A;
    public final /* synthetic */ String B;
    public final /* synthetic */ boolean C;
    public t8 w;
    public boolean x;
    public final /* synthetic */ t8 y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h8(t8 t8Var, boolean z, z8 z8Var, String str, boolean z2, ja3 ja3Var) {
        super(1, ja3Var);
        this.y = t8Var;
        this.z = z;
        this.A = z8Var;
        this.B = str;
        this.C = z2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((h8) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new h8(this.y, this.z, this.A, this.B, this.C, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        t8 t8Var;
        t8 t8Var2;
        boolean z = this.x;
        int i = 0;
        if (!z) {
            d26.N(obj);
            boolean z2 = this.z;
            t8Var = this.y;
            if (z2) {
                k7 k7Var = t8Var.e;
                String str = ((w8) this.A).a;
                this.w = t8Var;
                this.x = true;
                obj = leg.M0(this, new j7(this.B, this.C, str, (ja3) null), k7Var.a, true, false);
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
