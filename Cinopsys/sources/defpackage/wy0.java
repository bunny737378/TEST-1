package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wy0 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ yz y;
    public final /* synthetic */ float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wy0(yz yzVar, float f, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = yzVar;
        this.z = f;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((wy0) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new wy0(this.y, this.z, ja3Var, (byte) 0);
            case 1:
                return new wy0(this.y, this.z, ja3Var, (byte) 1);
            case 2:
                return new wy0(this.y, this.z, ja3Var, (byte) 2);
            default:
                return new wy0(this.y, this.z, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        float f = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                Float f2 = new Float(f);
                tji tjiVarO0 = ayc.o0(400, 0, nl4.d, 2);
                this.x = true;
                return yz.a(this.y, f2, tjiVarO0, null, null, this, 12) == jc3Var ? jc3Var : woiVar;
            case 1:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                Float f3 = new Float(f);
                x3g x3gVarE0 = ayc.e0(0.8f, 400.0f, null, 4);
                this.x = true;
                return yz.a(this.y, f3, x3gVarE0, null, null, this, 12) == jc3Var ? jc3Var : woiVar;
            case 2:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    Float f4 = new Float(f);
                    this.x = true;
                    return this.y.f(this, f4) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                Float f5 = new Float(f);
                x3g x3gVarE1 = ayc.e0(1.0f, 1000.0f, null, 4);
                this.x = true;
                return yz.a(this.y, f5, x3gVarE1, null, null, this, 12) == jc3Var ? jc3Var : woiVar;
        }
    }
}
