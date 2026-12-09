package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fa extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ yz y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa(yz yzVar, ja3 ja3Var, boolean z) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.y = yzVar;
        this.z = z;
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
        }
        return ((fa) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new fa(this.z, this.y, ja3Var, (byte) 0);
            case 1:
                return new fa(this.y, ja3Var, this.z);
            default:
                return new fa(this.z, this.y, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        boolean z = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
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
                if (!z) {
                    return woiVar;
                }
                Float f = new Float(180.0f);
                tji tjiVarO0 = ayc.o0(1000, 0, ol4.a, 2);
                this.x = true;
                return yz.a(this.y, f, tjiVarO0, null, null, this, 12) == jc3Var ? jc3Var : woiVar;
            case 1:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                Float f2 = new Float(z ? 1.0f : 0.0f);
                tji tjiVarO1 = ayc.o0(300, 0, null, 6);
                this.x = true;
                return yz.a(this.y, f2, tjiVarO1, null, null, this, 12) == jc3Var ? jc3Var : woiVar;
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
                if (!z) {
                    return woiVar;
                }
                float f3 = lri.e;
                Float f4 = new Float(f3);
                tji tjiVarO2 = ayc.o0((int) f3, 0, ol4.d, 2);
                this.x = true;
                return yz.a(this.y, f4, tjiVarO2, null, null, this, 12) == jc3Var ? jc3Var : woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fa(boolean z, yz yzVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = z;
        this.y = yzVar;
    }
}
