package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mb1 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ nb1 y;
    public final /* synthetic */ float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mb1(nb1 nb1Var, float f, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = nb1Var;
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
        }
        return ((mb1) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        float f = this.z;
        nb1 nb1Var = this.y;
        switch (b) {
            case 0:
                return new mb1(nb1Var, f, ja3Var, (byte) 0);
            case 1:
                return new mb1(nb1Var, f, ja3Var, (byte) 1);
            default:
                return new mb1(nb1Var, f, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        float f = this.z;
        nb1 nb1Var = this.y;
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
                yz yzVar = nb1Var.f;
                Float f2 = new Float(f);
                this.x = true;
                return yzVar.f(this, f2) == jc3Var ? jc3Var : woiVar;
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
                yz yzVar2 = nb1Var.d.e;
                rma rmaVar = new rma(((long) Float.floatToRawIntBits(f)) & 4294967295L);
                this.x = true;
                return yzVar2.f(this, rmaVar) == jc3Var ? jc3Var : woiVar;
            default:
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
                yz yzVar3 = nb1Var.f;
                Float f3 = new Float(f);
                x3g x3gVarE0 = ayc.e0(0.9f, 380.0f, null, 4);
                this.x = true;
                return yz.a(yzVar3, f3, x3gVarE0, null, null, this, 12) == jc3Var ? jc3Var : woiVar;
        }
    }
}
