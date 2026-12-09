package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class oc7 extends ybd implements vt5 {
    public qc7 u;
    public boolean v;
    public /* synthetic */ sv3 w;
    public final /* synthetic */ qc7 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc7(qc7 qc7Var, ja3 ja3Var) {
        super(3, ja3Var);
        this.x = qc7Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        oc7 oc7Var = new oc7(this.x, (ja3) obj3);
        oc7Var.w = (sv3) obj;
        return oc7Var.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        qc7 qc7Var = this.x;
        short s = qc7Var.b;
        b2 b2Var = qc7Var.a;
        sv3 sv3Var = this.w;
        boolean z = this.v;
        if (!z) {
            d26.N(obj);
            byte bY = b2Var.y();
            if (bY == 1) {
                return qc7Var.d(true);
            }
            if (bY == 0) {
                return qc7Var.d(false);
            }
            if (bY != 6) {
                if (bY != 8) {
                    b2.t(b2Var, "Can't begin reading element, unexpected token", 0, null, 6);
                    throw null;
                }
                int i = qc7Var.c + 1;
                qc7Var.c = i;
                if (i >= s) {
                    gq4.e0(s);
                    throw null;
                }
                ja7 ja7VarB = qc7Var.b();
                qc7Var.c--;
                return ja7VarB;
            }
            int i2 = qc7Var.c + 1;
            qc7Var.c = i2;
            if (i2 >= s) {
                gq4.e0(s);
                throw null;
            }
            this.w = null;
            this.u = qc7Var;
            this.v = true;
            obj = qc7Var.c(sv3Var, this);
            jc3 jc3Var = jc3.q;
            if (obj == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qc7Var = this.u;
            d26.N(obj);
        }
        wa7 wa7Var = (wa7) obj;
        qc7Var.c--;
        return wa7Var;
    }
}
