package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zc5 extends ojg implements ut5 {
    public final /* synthetic */ float A;
    public final /* synthetic */ gt5 B;
    public float w;
    public byte x;
    public final /* synthetic */ fc5 y;
    public final /* synthetic */ ad5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc5(fc5 fc5Var, ad5 ad5Var, float f, gt5 gt5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = fc5Var;
        this.z = ad5Var;
        this.A = f;
        this.B = gt5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((zc5) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new zc5(this.y, this.z, this.A, this.B, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        jc3 jc3Var;
        float f;
        Float f2;
        tji tjiVarO0;
        ad5 ad5Var = this.z;
        f4b f4bVar = ad5Var.e;
        yz yzVar = ad5Var.b;
        byte b = this.x;
        woi woiVar = woi.a;
        fc5 fc5Var = this.y;
        jc3 jc3Var2 = jc3.q;
        if (b != 0) {
            if (b == 1) {
                d26.N(obj);
                return woiVar;
            }
            if (b == 2) {
                f = this.w;
                d26.N(obj);
                jc3Var = jc3Var2;
            } else if (b == 3) {
                f = this.w;
                d26.N(obj);
                jc3Var = jc3Var2;
                f2 = new Float(0.0f);
                tjiVarO0 = ayc.o0(220, 0, ol4.a, 2);
                this.w = f;
                this.x = (byte) 4;
                if (yz.a(yzVar, f2, tjiVarO0, null, null, this, 12) == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (b != 4) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
            f4bVar.setValue(Boolean.FALSE);
            ad5Var.d = false;
            return woiVar;
        }
        d26.N(obj);
        if (fc5Var == null) {
            Float f3 = new Float(0.0f);
            x3g x3gVarE0 = ayc.e0(0.0f, 1500.0f, null, 5);
            this.x = (byte) 1;
            return yz.a(yzVar, f3, x3gVarE0, null, null, this, 12) == jc3Var2 ? jc3Var2 : woiVar;
        }
        ad5Var.d = true;
        float f4 = this.A;
        float f5 = ad5Var.c;
        if (f4 < 0.0f) {
            f5 = -f5;
        }
        float f6 = f5;
        Float f7 = new Float(f6);
        tji tjiVarO1 = ayc.o0(140, 0, null, 6);
        this.w = f6;
        this.x = (byte) 2;
        jc3Var = jc3Var2;
        if (yz.a(yzVar, f7, tjiVarO1, null, null, this, 12) == jc3Var) {
            return jc3Var;
        }
        f = f6;
        f4bVar.setValue(Boolean.TRUE);
        this.B.j(fc5Var);
        Float f8 = new Float(-f);
        this.w = f;
        this.x = (byte) 3;
        if (yzVar.f(this, f8) == jc3Var) {
            return jc3Var;
        }
        f2 = new Float(0.0f);
        tjiVarO0 = ayc.o0(220, 0, ol4.a, 2);
        this.w = f;
        this.x = (byte) 4;
        if (yz.a(yzVar, f2, tjiVarO0, null, null, this, 12) == jc3Var) {
            return jc3Var;
        }
        f4bVar.setValue(Boolean.FALSE);
        ad5Var.d = false;
        return woiVar;
    }
}
